package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.c0;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public final class t8 extends c0.a<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f23293b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(Class cls, s5 s5Var, List list, CountDownLatch countDownLatch) {
        super(cls);
        this.f23293b = countDownLatch;
    }

    @Override // com.kwai.network.a.c0.b
    public void a(c0.c cVar, Exception exc, @NonNull c0.b.a aVar) {
        StringBuilder sb2 = new StringBuilder("e = ");
        sb2.append(exc == null ? "" : exc.toString());
        gc.a("AdExceptionCollector", sb2.toString());
        CountDownLatch countDownLatch = this.f23293b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // com.kwai.network.a.c0.b
    public void a(c0.c cVar, Object obj, @NonNull c0.b.a aVar) {
        CountDownLatch countDownLatch = this.f23293b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }
}
