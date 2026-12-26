package com.turningcircles;

// The server supplies the next tick's angle. Keep the requested heading
// separately until the boat finishes turning. A turn that stalls is ignored,
// but resumes if the boat later starts turning toward the requested heading.
final class BoatCourse {
    // Allow one tick for the command to reach the server.
    private static final int STALLED_TICKS = 2;

    private int target = -1;
    private int previous;
    private int unchangedTicks;

    void select(int sector, int orientation) {
        if (sector < 0 || sector >= 16)
            return;

        target = sector * 128;
        previous = orientation;
        unchangedTicks = 0;
    }

    void tick(int orientation) {
        if (target == -1)
            return;

        if (orientation == target) {
            clear();
            return;
        }

        if (orientation == previous) {
            // Saturate so that a long stall can't overflow
            unchangedTicks = Math.min(unchangedTicks + 1, STALLED_TICKS);
            return;
        }

        // Turning away after a stall means the boat is following another command.
        if (isStalled() && distanceToTarget(orientation) >= distanceToTarget(previous))
            clear();

        unchangedTicks = 0;
        previous = orientation;
    }

    int heading(int orientation) {
        return target == -1 || isStalled() ? orientation : target;
    }

    private boolean isStalled() {
        return unchangedTicks >= STALLED_TICKS;
    }

    private int distanceToTarget(int orientation) {
        int distance = Math.abs(orientation - target);
        return Math.min(distance, 2048 - distance);
    }

    void clear() {
        target = -1;
    }
}
