package com.kwai.network.a;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class za implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ db f23909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ab f23910b;

    public za(ab abVar, db dbVar) {
        this.f23910b = abVar;
        this.f23909a = dbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        File fileA = this.f23910b.f21732a.f23764p.a(this.f23909a.f21933i);
        boolean z3 = fileA != null && fileA.exists();
        this.f23910b.a();
        (z3 ? this.f23910b.f21734c : this.f23910b.f21733b).execute(this.f23909a);
    }
}
