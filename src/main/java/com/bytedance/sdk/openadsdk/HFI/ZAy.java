package com.bytedance.sdk.openadsdk.HFI;

import com.bytedance.sdk.openadsdk.core.JXf;
import com.bytedance.sdk.openadsdk.core.bzE;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static volatile ZAy ZAy;
    private int[] CjQ;
    private int GEA;
    private int[] HFI;
    private int[] JEb;
    private boolean JXf;
    private boolean NJ;
    private int[] QgL;
    private boolean TH;
    private boolean bzE;
    private boolean cMH;
    private boolean ed;
    private boolean par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18303pc;
    private int[] qQ;
    private boolean uLe;
    private int[] ys;

    private ZAy() {
        ed();
    }

    public boolean GEA() {
        return this.par;
    }

    public int[] NJ() {
        return this.QgL;
    }

    public int[] QgL() {
        return this.CjQ;
    }

    public int[] TH() {
        return this.JEb;
    }

    public boolean YF() {
        return this.uLe;
    }

    public boolean bzE() {
        return this.cMH;
    }

    public int[] cMH() {
        return this.HFI;
    }

    public int[] par() {
        return this.qQ;
    }

    public boolean uLe() {
        return this.TH;
    }

    public boolean CjQ() {
        return this.f18303pc;
    }

    public int[] JEb() {
        return this.ys;
    }

    public boolean qQ() {
        return this.JXf;
    }

    public boolean HFI() {
        return this.ed;
    }

    public int pc() {
        return this.GEA;
    }

    public boolean ys() {
        return this.NJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] JXf(String[] strArr) {
        int length = strArr.length;
        int[] iArr = new int[length];
        int i7 = 0;
        for (String str : strArr) {
            try {
                int i9 = Integer.parseInt(str);
                iArr[i7] = i9;
                if (i9 > 0) {
                    i7++;
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (i7 == length) {
            return iArr;
        }
        int[] iArr2 = new int[i7];
        System.arraycopy(iArr, 0, iArr2, 0, i7);
        return iArr2;
    }

    public void ed() {
        bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.HFI.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                ZAy.this.bzE = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("feature_switch", false);
                if (ZAy.this.bzE) {
                    try {
                        ZAy.this.uLe = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("exclude_banner_native", false);
                        ZAy.this.GEA = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("feature_timer_interval", 10000);
                        ZAy.this.NJ = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("enable_feature_cids", true);
                        String[] strArrSplit = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("pag_ad_show_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit2 = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("pag_ad_click_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit3 = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("pag_video_play_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit4 = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("pag_dislike_cnt", "1,3,5session").split(",");
                        ZAy zAy = ZAy.this;
                        zAy.ed = zAy.ZAy(strArrSplit);
                        ZAy zAy2 = ZAy.this;
                        zAy2.JXf = zAy2.ZAy(strArrSplit2);
                        ZAy zAy3 = ZAy.this;
                        zAy3.f18303pc = zAy3.ZAy(strArrSplit3);
                        ZAy zAy4 = ZAy.this;
                        zAy4.ys = zAy4.ed(strArrSplit);
                        ZAy zAy5 = ZAy.this;
                        zAy5.HFI = zAy5.ed(strArrSplit2);
                        ZAy zAy6 = ZAy.this;
                        zAy6.qQ = zAy6.ed(strArrSplit3);
                        ZAy zAy7 = ZAy.this;
                        zAy7.QgL = zAy7.JXf(strArrSplit4);
                        String[] strArrSplit5 = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("pag_landingPage_stay_time", "1,3,5&session").split("&");
                        String[] strArrSplit6 = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("pag_video_stay_time", "1,3,5&session").split("&");
                        ZAy zAy8 = ZAy.this;
                        zAy8.cMH = zAy8.ZAy(strArrSplit5);
                        ZAy zAy9 = ZAy.this;
                        zAy9.par = zAy9.ZAy(strArrSplit6);
                        ZAy zAy10 = ZAy.this;
                        zAy10.CjQ = zAy10.ed(strArrSplit5);
                        ZAy zAy11 = ZAy.this;
                        zAy11.JEb = zAy11.ed(strArrSplit6);
                        ZAy.this.TH = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("pag_video_30p_session", true);
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] ed(String[] strArr) {
        if (strArr.length > 0) {
            return JXf(strArr[0].split(","));
        }
        return new int[0];
    }

    public static ZAy ZAy() {
        if (ZAy == null) {
            synchronized (JXf.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ZAy();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public boolean JXf() {
        return this.bzE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZAy(String[] strArr) {
        if (strArr.length == 2) {
            return "session".equals(strArr[1]);
        }
        if (strArr.length == 1) {
            return "session".equals(strArr[0]);
        }
        return false;
    }
}
