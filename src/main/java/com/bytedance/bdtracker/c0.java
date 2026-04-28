package com.bytedance.bdtracker;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f17424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f17426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f17427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f17428f;

    public c0(e0 e0Var) {
        this.f17427e = e0Var;
        this.f17428f = e0Var.f17524d;
    }

    public final long a() {
        String str;
        str = "failed";
        long jB = b();
        if (jB > System.currentTimeMillis()) {
            return jB;
        }
        this.f17427e.f17524d.f17455D.debug("The worker:{} start to work...", d());
        try {
            boolean zC = c();
            this.f17425c = System.currentTimeMillis();
            this.f17423a = zC ? 0 : this.f17423a + 1;
            this.f17427e.f17524d.f17455D.debug("The worker:{} worked:{}.", d(), zC ? "success" : "failed");
        } catch (Throwable th) {
            try {
                this.f17427e.f17524d.f17455D.error("Work do failed.", th, new Object[0]);
            } finally {
                this.f17425c = System.currentTimeMillis();
                this.f17423a++;
                this.f17427e.f17524d.f17455D.debug("The worker:{} worked:{}.", d(), "failed");
            }
        }
        return b();
    }

    public final long b() {
        long jG;
        long jCurrentTimeMillis;
        if (!f() || s4.b(this.f17427e.b(), this.f17427e.f17532n.c()).a()) {
            if (this.f17424b) {
                jG = 0;
                this.f17425c = 0L;
                this.f17424b = false;
            } else {
                int i7 = this.f17423a;
                if (i7 > 0) {
                    long[] jArrE = e();
                    jG = jArrE[(i7 - 1) % jArrE.length];
                } else {
                    jG = g();
                }
            }
            jCurrentTimeMillis = this.f17425c;
        } else {
            this.f17427e.f17524d.f17455D.debug("Check work time is not net available.", new Object[0]);
            jCurrentTimeMillis = System.currentTimeMillis();
            jG = 5000;
        }
        return jCurrentTimeMillis + jG;
    }

    public abstract boolean c();

    public abstract String d();

    public abstract long[] e();

    public abstract boolean f();

    public abstract long g();

    public c0(e0 e0Var, long j) {
        this.f17427e = e0Var;
        this.f17428f = e0Var.f17524d;
        this.f17425c = j;
    }
}
