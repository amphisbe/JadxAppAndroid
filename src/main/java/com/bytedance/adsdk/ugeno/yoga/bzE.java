package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes.dex */
public enum bzE {
    NO_WRAP(0),
    WRAP(1),
    WRAP_REVERSE(2);


    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final int f17248pc;

    bzE(int i7) {
        this.f17248pc = i7;
    }

    public int ZAy() {
        return this.f17248pc;
    }

    public static bzE ZAy(int i7) {
        if (i7 == 0) {
            return NO_WRAP;
        }
        if (i7 == 1) {
            return WRAP;
        }
        if (i7 == 2) {
            return WRAP_REVERSE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i7)));
    }

    public static bzE ZAy(String str) {
        str.getClass();
        switch (str) {
            case "nowrap":
                return NO_WRAP;
            case "wrap":
                return WRAP;
            case "wrap_reverse":
                return WRAP_REVERSE;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }
}
