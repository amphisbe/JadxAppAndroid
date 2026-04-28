package j6;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public interface c extends Future {
    void addListener(Runnable runnable, Executor executor);
}
