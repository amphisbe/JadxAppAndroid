package com.mbridge.msdk.util.timer;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.util.timer.a f29073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f29074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f29075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f29076d = 0;

    public static class a extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.util.timer.a f29077a;

        public a(long j, long j9) {
            super(j, j9);
        }

        public void a(com.mbridge.msdk.util.timer.a aVar) {
            this.f29077a = aVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            com.mbridge.msdk.util.timer.a aVar = this.f29077a;
            if (aVar != null) {
                aVar.onFinish();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            com.mbridge.msdk.util.timer.a aVar = this.f29077a;
            if (aVar != null) {
                aVar.onTick(j);
            }
        }
    }

    public void a() {
        a aVar = this.f29075c;
        if (aVar != null) {
            aVar.cancel();
            this.f29075c = null;
        }
    }

    public b b(long j) {
        this.f29076d = j;
        return this;
    }

    public void c() {
        if (this.f29075c == null) {
            b();
        }
        this.f29075c.start();
    }

    public void b() {
        a aVar = this.f29075c;
        if (aVar != null) {
            aVar.cancel();
            this.f29075c = null;
        }
        if (this.f29074b <= 0) {
            this.f29074b = this.f29076d + 1000;
        }
        a aVar2 = new a(this.f29076d, this.f29074b);
        this.f29075c = aVar2;
        aVar2.a(this.f29073a);
    }

    public b a(long j) {
        if (j < 0) {
            j = 1000;
        }
        this.f29074b = j;
        return this;
    }

    public b a(com.mbridge.msdk.util.timer.a aVar) {
        this.f29073a = aVar;
        return this;
    }
}
