package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.w6;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class v6 implements w6.a {
    @Override // com.kwai.network.a.w6.a
    @NonNull
    public ExecutorService a() {
        return new y6(w6.a("async", w6.e.CORE, 3), w6.a("async", w6.e.MAX, 3), w6.a("async", w6.e.KEEP_ALIVE, 60), TimeUnit.SECONDS, new LinkedBlockingQueue(), new w6.c(5, "async"));
    }
}
