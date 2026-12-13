// SPDX-License-Identifier: Apache-2.0
package com.shymoose.ksnavbar;

/** Sizing rules shared by native layouts and their boundary tests. */
final class NavLayout {
    static final int MIN_TOUCH_DP = 48;

    private NavLayout() {}

    static int columns(int count, int availablePx, int cellPx) {
        int preferred = count <= 9 ? 3 : 4;
        return Math.max(1, Math.min(preferred, availablePx / Math.max(1, cellPx)));
    }

    static int tileWidth(int availablePx, int columns, int preferredPx, int marginPx) {
        return Math.max(1, Math.min(preferredPx, availablePx / columns - marginPx));
    }

    /**
     * The length each of {@code count} bar items gets so they all fit in {@code availablePx}, or -1 when the items
     * fit at their natural length {@code naturalPx} (all items together, without {@code fixedPx}: the bar's padding
     * and a Close button). Items never get shorter than {@code minPx}; a bar that does not fit even then scrolls.
     */
    static int itemLength(int count, int availablePx, int naturalPx, int fixedPx, int minPx) {
        if (count <= 0 || availablePx <= 0 || naturalPx + fixedPx <= availablePx) return -1;
        return Math.max(minPx, (availablePx - fixedPx) / count);
    }
}
