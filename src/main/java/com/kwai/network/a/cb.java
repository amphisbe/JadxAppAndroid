package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public class cb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ db f21871c;

    public cb(db dbVar, int i7, int i9) {
        this.f21871c = dbVar;
        this.f21869a = i7;
        this.f21870b = i9;
    }

    @Override // java.lang.Runnable
    public void run() {
        db dbVar = this.f21871c;
        dbVar.f21937o.a(dbVar.f21933i, dbVar.k.d(), this.f21869a, this.f21870b);
    }
}
