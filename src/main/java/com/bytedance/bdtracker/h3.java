package com.bytedance.bdtracker;

import com.bytedance.applog.oneid.IDBindCallback;

/* JADX INFO: loaded from: classes.dex */
public final class h3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IDBindCallback f17597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17599c;

    public h3(IDBindCallback iDBindCallback, int i7, String str) {
        this.f17597a = iDBindCallback;
        this.f17598b = i7;
        this.f17599c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17597a.onFail(this.f17598b, this.f17599c);
    }
}
