package lc;

import Rb.h;
import dc.D;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f34280a = new a(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f34281b;

    public d(File file) {
        this.f34281b = android.support.v4.media.session.a.J(file, 201105, 2, 10485760L);
    }

    public static int a(D d9) throws IOException {
        try {
            long jH = d9.h();
            String strP = d9.p(Long.MAX_VALUE);
            if (jH >= 0 && jH <= 2147483647L && strP.isEmpty()) {
                return (int) jH;
            }
            throw new IOException("expected an int but was \"" + jH + strP + "\"");
        } catch (NumberFormatException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f34281b.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.f34281b.flush();
    }
}
