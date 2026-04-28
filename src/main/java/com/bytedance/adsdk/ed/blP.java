package com.bytedance.adsdk.ed;

/* JADX INFO: loaded from: classes.dex */
public enum blP {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.blP$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[blP.values().length];
            ZAy = iArr;
            try {
                iArr[blP.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[blP.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[blP.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean ZAy(int i7, boolean z3, int i9) {
        int i10 = AnonymousClass1.ZAy[ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return (z3 && i7 < 28) || i9 > 4 || i7 <= 25;
        }
        return true;
    }
}
