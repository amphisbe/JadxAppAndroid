package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c2 f13419b;

    public /* synthetic */ K(c2 c2Var, int i7) {
        this.f13418a = i7;
        this.f13419b = c2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13418a) {
            case 0:
                this.f13419b.c();
                break;
            default:
                this.f13419b.d();
                break;
        }
    }
}
