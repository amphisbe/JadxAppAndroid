package okhttp3.internal.publicsuffix;

import K9.t;
import K9.w;
import Rb.c;
import U8.b;
import Yb.l;
import Yb.n;
import com.unity3d.services.core.network.core.OkHttp3Client;
import dc.D;
import dc.s;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import lb.k;
import mb.u;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "Rb/c", OkHttp3Client.NETWORK_CLIENT_OKHTTP}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f35670e = {42};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f35671f = l.X("*");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PublicSuffixDatabase f35672g = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f35673a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f35674b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f35675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f35676d;

    public static List c(String str) {
        List listE0 = u.e0(str, new char[]{'.'});
        return Intrinsics.areEqual(t.L0(listE0), "") ? t.y0(listE0) : listE0;
    }

    public final String a(String domain) {
        String strN;
        String strN2;
        String strN3;
        List listE0;
        List listE02;
        List listE03;
        Intrinsics.checkNotNullParameter(domain, "domain");
        String unicodeDomain = IDN.toUnicode(domain);
        Intrinsics.checkNotNullExpressionValue(unicodeDomain, "unicodeDomain");
        List listC = c(unicodeDomain);
        if (this.f35673a.get() || !this.f35673a.compareAndSet(false, true)) {
            try {
                this.f35674b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z3 = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z3 = true;
                    } catch (IOException e2) {
                        n nVar = n.f8716a;
                        n.f8716a.getClass();
                        n.i(5, "Failed to read public suffix list", e2);
                        if (z3) {
                        }
                    }
                } finally {
                    if (z3) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        if (this.f35675c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = listC.size();
        byte[][] bArr = new byte[size][];
        for (int i7 = 0; i7 < size; i7++) {
            String str = (String) listC.get(i7);
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = str.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i7] = bytes;
        }
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                strN = null;
                break;
            }
            byte[] bArr2 = this.f35675c;
            if (bArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                bArr2 = null;
            }
            strN = c.n(bArr2, bArr, i9);
            if (strN != null) {
                break;
            }
            i9++;
        }
        if (size > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i10 = 0; i10 < length; i10++) {
                bArr3[i10] = f35670e;
                byte[] bArr4 = this.f35675c;
                if (bArr4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                    bArr4 = null;
                }
                strN2 = c.n(bArr4, bArr3, i10);
                if (strN2 != null) {
                    break;
                }
            }
            strN2 = null;
        } else {
            strN2 = null;
        }
        if (strN2 != null) {
            int i11 = size - 1;
            for (int i12 = 0; i12 < i11; i12++) {
                byte[] bArr5 = this.f35676d;
                if (bArr5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("publicSuffixExceptionListBytes");
                    bArr5 = null;
                }
                strN3 = c.n(bArr5, bArr, i12);
                if (strN3 != null) {
                    break;
                }
            }
            strN3 = null;
        } else {
            strN3 = null;
        }
        if (strN3 != null) {
            listE02 = u.e0("!".concat(strN3), new char[]{'.'});
        } else if (strN == null && strN2 == null) {
            listE02 = f35671f;
        } else {
            List list = w.f4882a;
            if (strN == null || (listE0 = u.e0(strN, new char[]{'.'})) == null) {
                listE0 = list;
            }
            if (strN2 != null && (listE03 = u.e0(strN2, new char[]{'.'})) != null) {
                list = listE03;
            }
            listE02 = listE0.size() > list.size() ? listE0 : list;
        }
        if (listC.size() != listE02.size() || ((String) listE02.get(0)).charAt(0) == '!') {
            return k.U(k.M(t.u0(c(domain)), ((String) listE02.get(0)).charAt(0) == '!' ? listC.size() - listE02.size() : listC.size() - (listE02.size() + 1)), ".");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, byte[]] */
    public final void b() {
        try {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                return;
            }
            D d9 = b.d(new s(b.P(resourceAsStream)));
            try {
                long j = d9.readInt();
                d9.v(j);
                objectRef.element = d9.f31185b.s(j);
                long j9 = d9.readInt();
                d9.v(j9);
                objectRef2.element = d9.f31185b.s(j9);
                u0.e(d9, null);
                synchronized (this) {
                    T t10 = objectRef.element;
                    Intrinsics.checkNotNull(t10);
                    this.f35675c = (byte[]) t10;
                    T t11 = objectRef2.element;
                    Intrinsics.checkNotNull(t11);
                    this.f35676d = (byte[]) t11;
                }
            } finally {
            }
        } finally {
            this.f35674b.countDown();
        }
    }
}
