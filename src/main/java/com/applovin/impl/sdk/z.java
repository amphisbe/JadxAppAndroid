package com.applovin.impl.sdk;

import com.applovin.impl.v1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f15969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15970d;

    public /* synthetic */ z(Object obj, boolean z3, long j, int i7) {
        this.f15967a = i7;
        this.f15970d = obj;
        this.f15968b = z3;
        this.f15969c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15967a) {
            case 0:
                ((r) this.f15970d).a(this.f15968b, this.f15969c);
                break;
            default:
                ((v1) this.f15970d).b(this.f15968b, this.f15969c);
                break;
        }
    }
}
