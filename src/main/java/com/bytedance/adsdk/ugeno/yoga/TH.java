package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes.dex */
public enum TH {
    STATIC(0),
    RELATIVE(1),
    ABSOLUTE(2);


    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final int f17244pc;

    TH(int i7) {
        this.f17244pc = i7;
    }

    public int ZAy() {
        return this.f17244pc;
    }

    public static TH ZAy(int i7) {
        if (i7 == 0) {
            return STATIC;
        }
        if (i7 == 1) {
            return RELATIVE;
        }
        if (i7 == 2) {
            return ABSOLUTE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i7)));
    }

    public static TH ZAy(String str) {
        str.getClass();
        switch (str) {
            case "static":
                return STATIC;
            case "relative":
                return RELATIVE;
            case "absolute":
                return ABSOLUTE;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }
}
