package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes.dex */
public enum ys {
    COLUMN(0),
    COLUMN_REVERSE(1),
    ROW(2),
    ROW_REVERSE(3);

    private final int ys;

    ys(int i7) {
        this.ys = i7;
    }

    public int ZAy() {
        return this.ys;
    }

    public static ys ZAy(int i7) {
        if (i7 == 0) {
            return COLUMN;
        }
        if (i7 == 1) {
            return COLUMN_REVERSE;
        }
        if (i7 == 2) {
            return ROW;
        }
        if (i7 == 3) {
            return ROW_REVERSE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i7)));
    }

    public static ys ZAy(String str) {
        str.getClass();
        switch (str) {
            case "column_reverse":
                return COLUMN_REVERSE;
            case "column":
                return COLUMN;
            case "row_reverse":
                return ROW_REVERSE;
            case "row":
                return ROW;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }
}
