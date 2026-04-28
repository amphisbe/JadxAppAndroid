package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.WindowManager;
import com.applovin.impl.sdk.ad.b;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f13521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f13524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f13525e;

    public a4(Activity activity) {
        this.f13521a = activity;
        int iC = a7.c(activity);
        this.f13523c = iC;
        boolean zIsTablet = AppLovinSdkUtils.isTablet(activity);
        this.f13524d = zIsTablet;
        this.f13522b = a(iC, zIsTablet);
        this.f13525e = zIsTablet && 2 == a(activity);
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        int i7;
        if (!bVar.L0() || (i7 = this.f13522b) == -1) {
            a(bVar.g0());
        } else {
            a(i7);
        }
    }

    private int a(int i7, boolean z3) {
        if (z3 && this.f13525e) {
            if (i7 == 0) {
                return 0;
            }
            if (i7 == 1) {
                return 9;
            }
            if (i7 == 2) {
                return 8;
            }
            return i7 == 3 ? 1 : -1;
        }
        if (i7 == 0) {
            return 1;
        }
        if (i7 == 1) {
            return 0;
        }
        if (i7 == 2) {
            return 9;
        }
        return i7 == 3 ? 8 : -1;
    }

    private void a(b.c cVar) {
        if (cVar == b.c.ACTIVITY_PORTRAIT) {
            if (this.f13524d && this.f13525e) {
                int i7 = this.f13523c;
                if (i7 != 1 && i7 != 3) {
                    a(1);
                    return;
                } else if (i7 == 1) {
                    a(9);
                    return;
                } else {
                    a(1);
                    return;
                }
            }
            int i9 = this.f13523c;
            if (i9 != 0 && i9 != 2) {
                a(1);
                return;
            } else {
                a(i9 != 0 ? 9 : 1);
                return;
            }
        }
        if (cVar == b.c.ACTIVITY_LANDSCAPE) {
            if (this.f13524d && this.f13525e) {
                int i10 = this.f13523c;
                if (i10 != 0 && i10 != 2) {
                    a(0);
                    return;
                } else {
                    a(i10 != 2 ? 0 : 8);
                    return;
                }
            }
            int i11 = this.f13523c;
            if (i11 != 1 && i11 != 3) {
                a(0);
            } else {
                a(i11 == 1 ? 0 : 8);
            }
        }
    }

    private static int a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    private void a(int i7) {
        try {
            this.f13521a.setRequestedOrientation(i7);
        } catch (Throwable unused) {
        }
    }
}
