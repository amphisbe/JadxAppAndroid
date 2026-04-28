package com.apm.insight.j;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f13057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f13058b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f13059c;

    public a(Handler handler, long j) {
        this.f13057a = handler;
        this.f13059c = j;
    }

    public final void a() {
        this.f13057a.post(this);
    }

    public final long b() {
        return this.f13059c;
    }

    public final void a(long j) {
        if (j > 0) {
            this.f13057a.postDelayed(this, j);
        } else {
            this.f13057a.post(this);
        }
    }
}
