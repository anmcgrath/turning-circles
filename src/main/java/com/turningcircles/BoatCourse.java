package com.turningcircles;

// The server supplies the next tick's angle. Keep the requested heading
// separately until the boat finishes turning or stops responding.
final class BoatCourse {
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

        unchangedTicks = orientation == previous ? unchangedTicks + 1 : 0;
        previous = orientation;
        // Allow one tick for the command to reach the server.
        if (orientation == target || unchangedTicks >= 2)
            clear();
    }

    int heading(int orientation) {
        return target == -1 ? orientation : target;
    }

    void clear() {
        target = -1;
    }
}
