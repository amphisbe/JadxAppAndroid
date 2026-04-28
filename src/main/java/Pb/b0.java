package Pb;

import dc.C3337h;
import dc.C3340k;
import dc.InterfaceC3339j;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b0 implements Closeable {
    public static final a0 Companion = new a0();
    private Reader reader;

    public static final b0 create(J j, long j9, InterfaceC3339j content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return a0.a(j, j9, content);
    }

    public final InputStream byteStream() {
        return source().V();
    }

    public final C3340k byteString() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(Z1.a.f(jContentLength, "Cannot buffer entire body for content length: "));
        }
        InterfaceC3339j interfaceC3339jSource = source();
        try {
            C3340k c3340kM = interfaceC3339jSource.M();
            u0.e(interfaceC3339jSource, null);
            int iD = c3340kM.d();
            if (jContentLength == -1 || jContentLength == iD) {
                return c3340kM;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + iD + ") disagree");
        } finally {
        }
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(Z1.a.f(jContentLength, "Cannot buffer entire body for content length: "));
        }
        InterfaceC3339j interfaceC3339jSource = source();
        try {
            byte[] bArrD = interfaceC3339jSource.D();
            u0.e(interfaceC3339jSource, null);
            int length = bArrD.length;
            if (jContentLength == -1 || jContentLength == length) {
                return bArrD;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public final Reader charStream() {
        Charset charsetA;
        Reader y10 = this.reader;
        if (y10 == null) {
            InterfaceC3339j interfaceC3339jSource = source();
            J jContentType = contentType();
            if (jContentType == null || (charsetA = jContentType.a(AbstractC3930a.f34522a)) == null) {
                charsetA = AbstractC3930a.f34522a;
            }
            y10 = new Y(interfaceC3339jSource, charsetA);
            this.reader = y10;
        }
        return y10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Qb.c.c(source());
    }

    public abstract long contentLength();

    public abstract J contentType();

    public abstract InterfaceC3339j source();

    public final String string() throws IOException {
        Charset charsetA;
        InterfaceC3339j interfaceC3339jSource = source();
        try {
            J jContentType = contentType();
            if (jContentType == null || (charsetA = jContentType.a(AbstractC3930a.f34522a)) == null) {
                charsetA = AbstractC3930a.f34522a;
            }
            String strJ = interfaceC3339jSource.J(Qb.c.r(interfaceC3339jSource, charsetA));
            u0.e(interfaceC3339jSource, null);
            return strJ;
        } finally {
        }
    }

    public static final b0 create(J j, C3340k content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(content, "<this>");
        C3337h c3337h = new C3337h();
        c3337h.P(content);
        return a0.a(j, content.d(), c3337h);
    }

    public static final b0 create(J j, String content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return a0.b(content, j);
    }

    public static final b0 create(J j, byte[] content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return a0.c(content, j);
    }

    public static final b0 create(InterfaceC3339j interfaceC3339j, J j, long j9) {
        Companion.getClass();
        return a0.a(j, j9, interfaceC3339j);
    }

    public static final b0 create(String str, J j) {
        Companion.getClass();
        return a0.b(str, j);
    }

    public static final b0 create(byte[] bArr, J j) {
        Companion.getClass();
        return a0.c(bArr, j);
    }

    public static final b0 create(C3340k c3340k, J j) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(c3340k, "<this>");
        C3337h c3337h = new C3337h();
        c3337h.P(c3340k);
        return a0.a(j, c3340k.d(), c3337h);
    }
}
