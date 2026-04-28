package com.kwai.network.a;

import android.opengl.GLES10;

/* JADX INFO: loaded from: classes3.dex */
public final class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ib f21810a;

    static {
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        int iMax = Math.max(iArr[0], 2048);
        f21810a = new ib(iMax, iMax);
    }

    public static int a(ib ibVar, ib ibVar2, lb lbVar, boolean z3) {
        int iMax;
        int i7 = ibVar.f22343a;
        int i9 = ibVar.f22344b;
        int i10 = ibVar2.f22343a;
        int i11 = ibVar2.f22344b;
        int iOrdinal = lbVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                iMax = 1;
            } else if (z3) {
                int i12 = i7 / 2;
                int i13 = i9 / 2;
                iMax = 1;
                while (i12 / iMax > i10 && i13 / iMax > i11) {
                    iMax *= 2;
                }
            } else {
                iMax = Math.min(i7 / i10, i9 / i11);
            }
        } else if (z3) {
            int i14 = i7 / 2;
            int i15 = i9 / 2;
            iMax = 1;
            while (true) {
                if (i14 / iMax <= i10 && i15 / iMax <= i11) {
                    break;
                }
                iMax *= 2;
            }
        } else {
            iMax = Math.max(i7 / i10, i9 / i11);
        }
        int i16 = iMax >= 1 ? iMax : 1;
        ib ibVar3 = f21810a;
        int i17 = ibVar3.f22343a;
        int i18 = ibVar3.f22344b;
        while (true) {
            if (i7 / i16 <= i17 && i9 / i16 <= i18) {
                return i16;
            }
            i16 = z3 ? i16 * 2 : i16 + 1;
        }
    }

    public static float b(ib ibVar, ib ibVar2, lb lbVar, boolean z3) {
        int i7 = ibVar.f22343a;
        int i9 = ibVar.f22344b;
        int i10 = ibVar2.f22343a;
        int i11 = ibVar2.f22344b;
        float f5 = i7;
        float f10 = f5 / i10;
        float f11 = i9;
        float f12 = f11 / i11;
        if ((lbVar != lb.FIT_INSIDE || f10 < f12) && (lbVar != lb.CROP || f10 >= f12)) {
            i10 = (int) (f5 / f12);
        } else {
            i11 = (int) (f11 / f10);
        }
        if ((z3 || i10 >= i7 || i11 >= i9) && (!z3 || i10 == i7 || i11 == i9)) {
            return 1.0f;
        }
        return i10 / f5;
    }

    public static int a(ib ibVar) {
        int i7 = ibVar.f22343a;
        int i9 = ibVar.f22344b;
        ib ibVar2 = f21810a;
        return Math.max((int) Math.ceil(i7 / ibVar2.f22343a), (int) Math.ceil(i9 / ibVar2.f22344b));
    }

    public static ib a(vb vbVar, ib ibVar) {
        int iE = vbVar.e();
        if (iE <= 0) {
            iE = ibVar.f22343a;
        }
        int iF = vbVar.f();
        if (iF <= 0) {
            iF = ibVar.f22344b;
        }
        return new ib(iE, iF);
    }
}
