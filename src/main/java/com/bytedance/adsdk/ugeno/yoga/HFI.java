package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes.dex */
public enum HFI {
    FLEX_START(0),
    CENTER(1),
    FLEX_END(2),
    SPACE_BETWEEN(3),
    SPACE_AROUND(4),
    SPACE_EVENLY(5);

    private final int qQ;

    HFI(int i7) {
        this.qQ = i7;
    }

    public int ZAy() {
        return this.qQ;
    }

    public static HFI ZAy(int i7) {
        if (i7 == 0) {
            return FLEX_START;
        }
        if (i7 == 1) {
            return CENTER;
        }
        if (i7 == 2) {
            return FLEX_END;
        }
        if (i7 == 3) {
            return SPACE_BETWEEN;
        }
        if (i7 == 4) {
            return SPACE_AROUND;
        }
        if (i7 == 5) {
            return SPACE_EVENLY;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i7)));
    }

    public static HFI ZAy(String str) {
        str.getClass();
        switch (str) {
            case "center":
                return CENTER;
            case "space_around":
                return SPACE_AROUND;
            case "space_evenly":
                return SPACE_EVENLY;
            case "flex_start":
                return FLEX_START;
            case "space_between":
                return SPACE_BETWEEN;
            case "flex_end":
                return FLEX_END;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }
}
