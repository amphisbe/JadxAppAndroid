package com.bytedance.bdtracker;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes.dex */
public class c3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long[][] f17429h = {new long[]{60000, 0, 10}, new long[]{UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, 5, 1}, new long[]{240000, 5, 1}, new long[]{480000, 4, 1}, new long[]{960000, 2, 1}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q1 f17431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17436g;

    public c3(String str, q1 q1Var) {
        this.f17431b = q1Var;
        this.f17430a = str;
        this.f17432c = 0;
        if (System.currentTimeMillis() - q1Var.f17884f.getLong(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f17430a, "downgrade_time"), 0L) < 10800000) {
            this.f17432c = this.f17431b.f17884f.getInt(this.f17430a + "downgrade_index", 0);
            return;
        }
        this.f17431b.f17884f.edit().remove(this.f17430a + "downgrade_time").remove(this.f17430a + "downgrade_index").apply();
    }

    public final boolean a() {
        return this.f17431b.f17881c.isCongestionControlEnable();
    }

    public void b() {
        if (a()) {
            if (this.f17432c >= f17429h.length - 1) {
                this.f17434e = 0;
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f17432c++;
            this.f17433d = 1;
            this.f17434e = 0;
            this.f17435f = jCurrentTimeMillis;
            this.f17436g = jCurrentTimeMillis;
            this.f17431b.f17884f.edit().putLong(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f17430a, "downgrade_time"), jCurrentTimeMillis).putInt(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f17430a, "downgrade_index"), this.f17432c).apply();
        }
    }

    public void c() {
        if (a()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i7 = this.f17434e;
            long j = i7;
            long[][] jArr = f17429h;
            int i9 = this.f17432c;
            if (j < jArr[i9][1] && jCurrentTimeMillis - this.f17436g <= 1800000) {
                this.f17434e = i7 + 1;
                return;
            }
            if (i9 > 0) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.f17432c--;
                this.f17433d = 1;
                this.f17434e = 1;
                this.f17435f = jCurrentTimeMillis2;
                this.f17436g = jCurrentTimeMillis2;
                this.f17431b.f17884f.edit().putLong(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f17430a, "downgrade_time"), jCurrentTimeMillis2).putInt(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f17430a, "downgrade_index"), this.f17432c).apply();
            }
        }
    }
}
