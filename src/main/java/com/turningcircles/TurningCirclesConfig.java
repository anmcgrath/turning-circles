package com.turningcircles;

import net.runelite.client.config.*;
import net.runelite.client.util.ColorUtil;

import java.awt.*;

@ConfigGroup("turningcircles")
public interface TurningCirclesConfig extends Config {
    @ConfigSection(
            name = "General",
            description = "Shared lookahead and boat statistics",
            position = 0
    )
    String SECTION_GENERAL = "general";

    @ConfigSection(
            name = "Preview path",
            description = "Where the boat would go if you steered toward the cursor",
            position = 10
    )
    String SECTION_PREVIEW = "preview";

    @ConfigSection(
            name = "Current path",
            description = "Where the boat will go without another steering click",
            position = 20
    )
    String SECTION_CURRENT = "current";

    @ConfigItem(
            keyName = "nSteps",
            name = "Number of steps",
            description = "How many ticks ahead to show for both paths",
            position = 0,
            section = SECTION_GENERAL
    )
    @Range(max = 20, min = 1)
    default int nSteps() {
        return 10;
    }

    @ConfigItem(
            keyName = "showBoatSpeed",
            name = "Show boat speed/acceleration",
            description = "Show speed and acceleration independently of either path",
            position = 10,
            section = SECTION_GENERAL
    )
    default boolean showBoatSpeed() {
        return false;
    }

    @ConfigItem(
            keyName = "showMousePreview",
            name = "Enabled",
            description = "Show where the boat would go if you clicked at the cursor",
            position = 0,
            section = SECTION_PREVIEW
    )
    default boolean showMousePreview() {
        return true;
    }

    @ConfigItem(
            keyName = "showWhenStopped",
            name = "Show when stopped",
            description = "Preview a turn even when the boat is stationary",
            position = 10,
            section = SECTION_PREVIEW
    )
    default boolean showWhenStopped() {
        return true;
    }

    @Alpha
    @ConfigItem(
            keyName = "renderColor",
            name = "Outline color",
            description = "Color and opacity of the outline at the first step",
            position = 20,
            section = SECTION_PREVIEW
    )
    default Color renderColor() {
        return ColorUtil.colorWithAlpha(Color.WHITE, 140);
    }

    @ConfigItem(
            keyName = "fadeOutlineAlpha",
            name = "Fade outline",
            description = "Gradually change outline opacity along the path",
            position = 30,
            section = SECTION_PREVIEW
    )
    default boolean fadeOutlineAlpha() {
        return true;
    }

    @ConfigItem(
            keyName = "finalOutlineAlpha",
            name = "Final outline alpha",
            description = "Target outline opacity when fading is enabled (0 transparent, 255 opaque)",
            position = 40,
            section = SECTION_PREVIEW
    )
    @Range(max = 255)
    default int finalOutlineAlpha() {
        return 90;
    }

    @Alpha
    @ConfigItem(
            keyName = "fillColor",
            name = "Fill color",
            description = "Color and opacity of the fill at the first step",
            position = 50,
            section = SECTION_PREVIEW
    )
    default Color fillColor() {
        return ColorUtil.colorWithAlpha(Color.WHITE, 0);
    }

    @ConfigItem(
            keyName = "fadeBackgroundAlpha",
            name = "Fade fill",
            description = "Gradually change fill opacity along the path",
            position = 60,
            section = SECTION_PREVIEW
    )
    default boolean fadeBackgroundAlpha() {
        return false;
    }

    @ConfigItem(
            keyName = "finalBackgroundAlpha",
            name = "Final fill alpha",
            description = "Target fill opacity when fading is enabled (0 transparent, 255 opaque)",
            position = 70,
            section = SECTION_PREVIEW
    )
    @Range(max = 255)
    default int finalBackgroundAlpha() {
        return 0;
    }

    @ConfigItem(
            keyName = "showCurrentCourse",
            name = "Enabled",
            description = "Show where the moving boat will go without another steering click",
            position = 0,
            section = SECTION_CURRENT
    )
    default boolean showCurrentCourse() {
        return false;
    }

    @Alpha
    @ConfigItem(
            keyName = "courseColor",
            name = "Outline color",
            description = "Color and opacity of the outline at the first step",
            position = 10,
            section = SECTION_CURRENT
    )
    default Color courseColor() {
        return ColorUtil.colorWithAlpha(Color.CYAN, 200);
    }

    @ConfigItem(
            keyName = "currentFadeOutlineAlpha",
            name = "Fade outline",
            description = "Gradually change outline opacity along the path",
            position = 20,
            section = SECTION_CURRENT
    )
    default boolean currentFadeOutlineAlpha() {
        return true;
    }

    @ConfigItem(
            keyName = "currentFinalOutlineAlpha",
            name = "Final outline alpha",
            description = "Target outline opacity when fading is enabled (0 transparent, 255 opaque)",
            position = 30,
            section = SECTION_CURRENT
    )
    @Range(max = 255)
    default int currentFinalOutlineAlpha() {
        return 90;
    }

    @Alpha
    @ConfigItem(
            keyName = "currentFillColor",
            name = "Fill color",
            description = "Color and opacity of the fill at the first step",
            position = 40,
            section = SECTION_CURRENT
    )
    default Color currentFillColor() {
        return ColorUtil.colorWithAlpha(Color.CYAN, 0);
    }

    @ConfigItem(
            keyName = "currentFadeBackgroundAlpha",
            name = "Fade fill",
            description = "Gradually change fill opacity along the path",
            position = 50,
            section = SECTION_CURRENT
    )
    default boolean currentFadeBackgroundAlpha() {
        return false;
    }

    @ConfigItem(
            keyName = "currentFinalBackgroundAlpha",
            name = "Final fill alpha",
            description = "Target fill opacity when fading is enabled (0 transparent, 255 opaque)",
            position = 60,
            section = SECTION_CURRENT
    )
    @Range(max = 255)
    default int currentFinalBackgroundAlpha() {
        return 0;
    }
}
