package C0;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class r implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f720a = new r();

    @Override // C0.j
    public final long a(m mVar) throws IOException {
        throw new IOException("DummyDataSource cannot be opened");
    }

    @Override // C0.j
    public final void b(E e2) {
    }

    @Override // C0.j
    public final void close() {
    }

    @Override // C0.j
    public final Uri getUri() {
        return null;
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) {
        throw new UnsupportedOperationException();
    }
}
