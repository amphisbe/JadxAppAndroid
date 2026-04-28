package Pb;

import dc.InterfaceC3339j;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class Y extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3339j f6540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f6541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InputStreamReader f6543d;

    public Y(InterfaceC3339j source, Charset charset) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.f6540a = source;
        this.f6541b = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        J9.A a3;
        this.f6542c = true;
        InputStreamReader inputStreamReader = this.f6543d;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            a3 = J9.A.f4453a;
        } else {
            a3 = null;
        }
        if (a3 == null) {
            this.f6540a.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cbuf, int i7, int i9) throws IOException {
        Intrinsics.checkNotNullParameter(cbuf, "cbuf");
        if (this.f6542c) {
            throw new IOException("Stream closed");
        }
        InputStreamReader inputStreamReader = this.f6543d;
        if (inputStreamReader == null) {
            InterfaceC3339j interfaceC3339j = this.f6540a;
            inputStreamReader = new InputStreamReader(interfaceC3339j.V(), Qb.c.r(interfaceC3339j, this.f6541b));
            this.f6543d = inputStreamReader;
        }
        return inputStreamReader.read(cbuf, i7, i9);
    }
}
