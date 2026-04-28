package com.kwai.network.a;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public class rp implements y {
    @Override // com.kwai.network.a.y
    public void a(Throwable th) {
        qp.a(th);
    }

    @Override // com.kwai.network.a.y
    public void a() {
        try {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(C3139f.b());
            C3139f.a(arrayList, (CountDownLatch) null);
        } catch (Throwable th) {
            gc.c("KwaiSdkLaunch", "" + th);
        }
    }
}
