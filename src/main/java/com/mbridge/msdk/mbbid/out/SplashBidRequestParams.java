package com.mbridge.msdk.mbbid.out;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.l0;

/* JADX INFO: loaded from: classes3.dex */
public class SplashBidRequestParams extends BannerBidRequestParams {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f26381g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f26382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f26383i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26384f;

    public SplashBidRequestParams(String str, String str2) {
        this(str, str2, "");
    }

    public boolean a() {
        return this.f26384f;
    }

    public int getOrientation() {
        return f26381g;
    }

    public SplashBidRequestParams(String str, String str2, String str3) {
        this(str, str2, str3, false, f26381g, f26383i, f26382h);
    }

    private void a(int i7, int i9) {
        int iN = l0.n(c.m().d());
        int iM = l0.m(c.m().d());
        int i10 = f26381g;
        if (i10 == 1) {
            if (iM > i9 * 4) {
                setHeight(iM - i9);
                setWidth(iN);
                return;
            } else {
                setHeight(0);
                setWidth(0);
                return;
            }
        }
        if (i10 == 2) {
            if (iN > i7 * 4) {
                setWidth(iN - i7);
                setHeight(iM);
            } else {
                setHeight(0);
                setWidth(0);
            }
        }
    }

    public SplashBidRequestParams(String str, String str2, boolean z3, int i7, int i9, int i10) {
        this(str, str2, "", z3, i7, i10, i9);
    }

    public SplashBidRequestParams(String str, String str2, String str3, boolean z3, int i7, int i9, int i10) {
        super(str, str2, str3, 0, 0);
        this.f26384f = false;
        f26381g = i7;
        a(i9, i10);
        this.f26384f = z3;
    }
}
