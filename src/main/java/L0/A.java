package L0;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface A {
    void onDownstreamFormatChanged(int i7, C0549v c0549v, C0546s c0546s);

    void onLoadCanceled(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s);

    void onLoadCompleted(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s);

    void onLoadError(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s, IOException iOException, boolean z3);

    void onLoadStarted(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s);
}
