package com.kwai.network.a;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class eb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ab f21994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bb f21995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f21996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ga f21997d;

    public eb(ab abVar, ga gaVar, bb bbVar, Handler handler) {
        this.f21994a = abVar;
        this.f21995b = bbVar;
        this.f21996c = handler;
        this.f21997d = gaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        cc.a("PostProcess image before displaying [%s]", this.f21995b.f21803b);
        ac acVar = this.f21995b.f21806e.f23607p;
        ga gaVar = this.f21997d;
        gaVar.f22155a = acVar.a(gaVar.f22155a);
        db.a(new va(this.f21997d, this.f21995b, this.f21994a, jb.MEMORY_CACHE), this.f21995b.f21806e.f23610s, this.f21996c, this.f21994a);
    }
}
