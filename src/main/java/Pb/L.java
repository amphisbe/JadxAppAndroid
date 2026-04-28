package Pb;

import dc.C3337h;
import dc.C3340k;
import dc.InterfaceC3338i;
import java.io.EOFException;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class L extends V {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final J f6429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f6430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f6431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f6432h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3340k f6433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f6435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6436d;

    static {
        Pattern pattern = J.f6422d;
        I.a("multipart/mixed");
        I.a("multipart/alternative");
        I.a("multipart/digest");
        I.a("multipart/parallel");
        f6429e = I.a("multipart/form-data");
        f6430f = new byte[]{58, 32};
        f6431g = new byte[]{13, 10};
        f6432h = new byte[]{45, 45};
    }

    public L(C3340k boundaryByteString, J type, List parts) {
        Intrinsics.checkNotNullParameter(boundaryByteString, "boundaryByteString");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.f6433a = boundaryByteString;
        this.f6434b = parts;
        Pattern pattern = J.f6422d;
        this.f6435c = I.a(type + "; boundary=" + boundaryByteString.r());
        this.f6436d = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long a(InterfaceC3338i interfaceC3338i, boolean z3) throws EOFException {
        C3337h c3337h;
        InterfaceC3338i c3337h2;
        if (z3) {
            c3337h2 = new C3337h();
            c3337h = c3337h2;
        } else {
            c3337h = 0;
            c3337h2 = interfaceC3338i;
        }
        List list = this.f6434b;
        int size = list.size();
        long j = 0;
        int i7 = 0;
        while (true) {
            C3340k c3340k = this.f6433a;
            byte[] bArr = f6432h;
            byte[] bArr2 = f6431g;
            if (i7 >= size) {
                Intrinsics.checkNotNull(c3337h2);
                c3337h2.write(bArr);
                c3337h2.F(c3340k);
                c3337h2.write(bArr);
                c3337h2.write(bArr2);
                if (!z3) {
                    return j;
                }
                Intrinsics.checkNotNull(c3337h);
                long j9 = j + c3337h.f31223b;
                c3337h.k();
                return j9;
            }
            K k = (K) list.get(i7);
            D d9 = k.f6427a;
            Intrinsics.checkNotNull(c3337h2);
            c3337h2.write(bArr);
            c3337h2.F(c3340k);
            c3337h2.write(bArr2);
            int size2 = d9.size();
            for (int i9 = 0; i9 < size2; i9++) {
                c3337h2.A(d9.g(i9)).write(f6430f).A(d9.j(i9)).write(bArr2);
            }
            V v10 = k.f6428b;
            J jContentType = v10.contentType();
            if (jContentType != null) {
                c3337h2.A("Content-Type: ").A(jContentType.f6424a).write(bArr2);
            }
            long jContentLength = v10.contentLength();
            if (jContentLength != -1) {
                c3337h2.A("Content-Length: ").C(jContentLength).write(bArr2);
            } else if (z3) {
                Intrinsics.checkNotNull(c3337h);
                c3337h.k();
                return -1L;
            }
            c3337h2.write(bArr2);
            if (z3) {
                j += jContentLength;
            } else {
                v10.writeTo(c3337h2);
            }
            c3337h2.write(bArr2);
            i7++;
        }
    }

    @Override // Pb.V
    public final long contentLength() throws EOFException {
        long j = this.f6436d;
        if (j != -1) {
            return j;
        }
        long jA = a(null, true);
        this.f6436d = jA;
        return jA;
    }

    @Override // Pb.V
    public final J contentType() {
        return this.f6435c;
    }

    @Override // Pb.V
    public final void writeTo(InterfaceC3338i sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        a(sink, false);
    }
}
