package com.kwai.network.a;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public class vr implements f0 {
    @Override // com.kwai.network.a.f0
    public void a(Runnable runnable, long j) {
        g7.a(runnable, j);
    }

    @Override // com.kwai.network.a.f0
    public ExecutorService d() {
        return g7.f22144a;
    }

    @Override // com.kwai.network.a.f0
    public void a(Runnable runnable) {
        g7.f22145b.post(runnable);
    }
}
