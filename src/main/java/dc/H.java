package dc;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes4.dex */
public interface H extends Closeable, Flushable {
    void S(C3337h c3337h, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    L timeout();
}
