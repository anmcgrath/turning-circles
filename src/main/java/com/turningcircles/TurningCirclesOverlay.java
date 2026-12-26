package com.turningcircles;

import com.google.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.*;
import net.runelite.api.Point;
import net.runelite.api.coords.LocalPoint;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.util.ColorUtil;

import java.awt.*;

@Slf4j
public class TurningCirclesOverlay extends Overlay {

    private final Client client;
    private final TurningCirclePlugin plugin;
    private final TurningCirclesConfig config;
    private final BoatManager boatManager;

    @Inject
    public TurningCirclesOverlay(
            Client client,
            TurningCirclePlugin plugin,
            TurningCirclesConfig config,
            BoatManager boatManager) {
        this.client = client;
        this.plugin = plugin;
        this.config = config;
        this.boatManager = boatManager;
        setLayer(OverlayLayer.ABOVE_SCENE);
        setPosition(OverlayPosition.DYNAMIC);
    }

    @Override
    public Dimension render(Graphics2D g) {
        if (!boatManager.isNavigating())
            return null;

        boolean showPreview = config.showMousePreview() && (plugin.currentSpeed > 0 || config.showWhenStopped());
        boolean showCurrent = config.showCurrentCourse() && plugin.currentSpeed > 0;
        if (!showPreview && !showCurrent)
            return null;

        var boat = boatManager.getBoatEntity();
        if (boat == null) return null;

        var bc = boat.getConfig();
        var boatRect = new Rect(bc.getBoundsX(), bc.getBoundsY(), bc.getBoundsWidth(), bc.getBoundsHeight());

        int orientation = boat.getTargetOrientation();
        int course = plugin.course.heading(orientation);

        if (showPreview) {
            int mouseHeading = plugin.calculateMouseHeading(client, boat.getLocalLocation());
            if (!showCurrent || mouseHeading != course)
                drawPath(g, boat, boatRect, mouseHeading, config.renderColor(), config.fillColor(),
                        config.fadeOutlineAlpha() ? config.finalOutlineAlpha() : -1,
                        config.fadeBackgroundAlpha() ? config.finalBackgroundAlpha() : -1);
        }
        if (showCurrent)
            drawPath(g, boat, boatRect, course, config.courseColor(), config.currentFillColor(),
                    config.currentFadeOutlineAlpha() ? config.currentFinalOutlineAlpha() : -1,
                    config.currentFadeBackgroundAlpha() ? config.currentFinalBackgroundAlpha() : -1);

        return null;
    }

    private void drawPath(Graphics2D g, WorldEntity boat, Rect boatRect, int heading,
                          Color outline, Color bg, int outlineTarget, int fillTarget) {
        var paths = generateSteps(config.nSteps(), boat.getTargetOrientation(), heading);
        int outlineStart = outline.getAlpha();
        int fillStart = bg.getAlpha();

        for (int i = 0; i < paths.length; i++) {
            var path = paths[i];
            var newLoc = boat.getTargetLocation().plus(path.offset.getX(), path.offset.getY());

            var frac = 1 - (double) i / (double) paths.length;

            if (outlineTarget >= 0)
                outline = ColorUtil.colorWithAlpha(outline, (int) ((outlineStart - outlineTarget) * frac + outlineTarget));

            if (fillTarget >= 0)
                bg = ColorUtil.colorWithAlpha(bg, (int) ((fillStart - fillTarget) * frac + fillTarget));

            renderRotatedRect(client, g, newLoc, boatRect, path.orientation, outline, bg);
        }
    }

    private void renderRotatedRect(Client client, Graphics2D g, LocalPoint p, Rect r, int angle, Color outline, Color fill) {

        float[] coordsZ = new float[]{0, 0, 0, 0};
        int[] cx = new int[4];
        int[] cy = new int[4];

        Perspective.modelToCanvas(
                client,
                client.getTopLevelWorldView(),
                r.coordsX.length,
                p.getX(),
                p.getY(),
                0,
                angle,
                r.coordsX,
                r.coordsY,
                coordsZ,
                cx,
                cy
        );

        Polygon canvasPoly = new Polygon();
        for (int i = 0; i < cx.length; i++) {
            canvasPoly.addPoint(cx[i], cy[i]);
        }
        g.setColor(outline);
        g.draw(canvasPoly);
        g.setColor(fill);
        g.fill(canvasPoly);
    }


    public BoatStep[] generateSteps(int nSteps, int fromOrientation, int toOrientation) {
        // show boat movement preview
        var steps = new BoatStep[nSteps];
        var dA = 128;
        int orientation = fromOrientation;

        var acceleration = boatManager.boatAcceleration;
        var speed = plugin.currentSpeed;

        var direction = boatManager.isReversing() ? -1 : 1;
        // Keep any speed the max speed calculation doesn't account for (e.g. rapids),
        // while still slowing down when a boost it does account for runs out.
        var unexplainedSpeed = Math.max(0, speed - boatManager.getMaxSpeed());

        var dirA = SailingMath.calculateAngleDirectionBetweenOrientations(orientation, toOrientation, plugin.currentTurnDirection);
        var pos = new Point(0, 0);
        for (int i = 0; i < nSteps; i++) {

            if (orientation != toOrientation) {
                orientation += dA * dirA;
            }

            speed = SailingMath.nextSpeed(speed, boatManager.getMaxSpeed(i) + unexplainedSpeed, acceleration);

            orientation = SailingMath.cycleOrientation(orientation);

            var angleInDegrees = SailingMath.orientationToDegrees(orientation);
            var v = SailingMath.getVelocity(speed * direction, angleInDegrees);
            pos = new Point(pos.getX() + v.getX(), pos.getY() + v.getY());
            steps[i] = new BoatStep(pos, orientation);
        }

        return steps;
    }

}
