package com.bykv.vk.openvk.ZAy.ZAy.ed.pc;

import android.os.Build;
import android.view.View;
import com.kuaishou.weapon.p0.bg;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static final int ZAy = Build.VERSION.SDK_INT;

    public static int ZAy(long j, long j9) {
        return Math.min(Math.max(0, j9 > 0 ? (int) (((j * 1.0d) / j9) * 100.0d) : 0), 100);
    }

    public static String ZAy(long j) {
        StringBuilder sb2 = new StringBuilder();
        long j9 = j / 60000;
        long j10 = ((j % bg.f21111s) % 60000) / 1000;
        if (j9 >= 10) {
            sb2.append(j9);
        } else if (j9 > 0) {
            sb2.append(0);
            sb2.append(j9);
        } else {
            sb2.append("00");
        }
        sb2.append(":");
        if (j10 >= 10) {
            sb2.append(j10);
        } else if (j10 > 0) {
            sb2.append(0);
            sb2.append(j10);
        } else {
            sb2.append("00");
        }
        return sb2.toString();
    }

    public static void ZAy(View view, boolean z3) {
        if (view == null) {
            return;
        }
        if (z3) {
            view.setSystemUiVisibility(0);
            return;
        }
        int i7 = ZAy;
        if (i7 >= 19) {
            view.setSystemUiVisibility(3846);
        } else if (i7 >= 16) {
            view.setSystemUiVisibility(5);
        } else {
            view.setSystemUiVisibility(1);
        }
    }
}
