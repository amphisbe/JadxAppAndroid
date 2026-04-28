package G1;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface d extends Closeable {
    H1.c getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z3);
}
