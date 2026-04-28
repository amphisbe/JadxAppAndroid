package com.mbridge.msdk.video.dynview.util.time;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f29478a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f29479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.util.time.a f29480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f29481d;

    public static class a extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.video.dynview.util.time.a f29482a;

        public a(long j, long j9) {
            super(j, j9);
        }

        public void a(com.mbridge.msdk.video.dynview.util.time.a aVar) {
            this.f29482a = aVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            com.mbridge.msdk.video.dynview.util.time.a aVar = this.f29482a;
            if (aVar != null) {
                aVar.onFinish();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            com.mbridge.msdk.video.dynview.util.time.a aVar = this.f29482a;
            if (aVar != null) {
                aVar.onTick(j);
            }
        }
    }

    public b a(long j) {
        if (j < 0) {
            j = 1000;
        }
        this.f29479b = j;
        return this;
    }

    public b b(long j) {
        this.f29478a = j;
        return this;
    }

    public void c() {
        if (this.f29481d == null) {
            b();
        }
        this.f29481d.start();
    }

    public b a(com.mbridge.msdk.video.dynview.util.time.a aVar) {
        this.f29480c = aVar;
        return this;
    }

    public void b() {
        a aVar = this.f29481d;
        if (aVar != null) {
            aVar.cancel();
            this.f29481d = null;
        }
        if (this.f29479b <= 0) {
            this.f29479b = this.f29478a + 1000;
        }
        a aVar2 = new a(this.f29478a, this.f29479b);
        this.f29481d = aVar2;
        aVar2.a(this.f29480c);
    }

    public void a(long j, com.mbridge.msdk.video.dynview.util.time.a aVar) {
        this.f29478a = j;
        this.f29480c = aVar;
        b();
        a aVar2 = this.f29481d;
        if (aVar2 != null) {
            aVar2.start();
        }
    }

    public void a() {
        a aVar = this.f29481d;
        if (aVar != null) {
            aVar.cancel();
            this.f29481d = null;
        }
    }
}
