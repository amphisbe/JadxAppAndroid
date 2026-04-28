package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class om {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<qm<?>> f22955a = new CopyOnWriteArrayList();

    public void a(@Nullable qm<?> qmVar) {
        if (qmVar != null) {
            this.f22955a.remove(qmVar);
        }
    }

    public <T> boolean a(@NonNull Class<T> cls, @Nullable T t10) {
        if (t10 == null) {
            gc.c("ADBrowserLogger", "处理的ADBridgeHandlerWrap 为空");
            return false;
        }
        boolean zB = true;
        for (int i7 = 0; i7 < this.f22955a.size(); i7++) {
            if (this.f22955a.get(i7).f23135a == cls) {
                qm<?> qmVar = this.f22955a.get(i7);
                qmVar.f23136b.a(t10);
                zB &= qmVar.f23136b.b(t10);
            }
        }
        return zB;
    }
}
