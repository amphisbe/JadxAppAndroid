package I;

import Pb.C0606n;
import Pb.C0608p;
import Pb.d0;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.fragment.app.RunnableC0773m;
import androidx.transition.x;
import com.applovin.impl.N;
import com.facebook.A;
import com.facebook.B;
import com.facebook.C;
import com.facebook.internal.E;
import com.facebook.internal.L;
import com.facebook.v;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mb.AbstractC3930a;

/* JADX INFO: loaded from: classes.dex */
public final class e implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3869a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3872d;

    @Override // com.facebook.A
    public void a(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        i(key, null, null);
        l("%s", value);
        n();
        E e2 = (E) this.f3872d;
        if (e2 == null) {
            return;
        }
        e2.a(value, Intrinsics.stringPlus("    ", key));
    }

    public C0608p b() {
        return new C0608p(this.f3869a, this.f3870b, (String[]) this.f3871c, (String[]) this.f3872d);
    }

    public void c() {
        synchronized (this) {
            try {
                if (this.f3869a) {
                    return;
                }
                this.f3869a = true;
                this.f3870b = true;
                G0.m mVar = (G0.m) this.f3871c;
                CancellationSignal cancellationSignal = (CancellationSignal) this.f3872d;
                if (mVar != null) {
                    try {
                        RunnableC0773m runnableC0773m = (RunnableC0773m) mVar.f3178b;
                        if (runnableC0773m == null) {
                            ((x) mVar.f3179c).cancel();
                            ((Runnable) mVar.f3180d).run();
                        } else {
                            runnableC0773m.run();
                        }
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f3870b = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.cancel();
                }
                synchronized (this) {
                    this.f3870b = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public void d(C0606n... cipherSuites) {
        Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
        if (!this.f3869a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(cipherSuites.length);
        for (C0606n c0606n : cipherSuites) {
            arrayList.add(c0606n.f6621a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        e((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void e(String... cipherSuites) {
        Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
        if (!this.f3869a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        if (cipherSuites.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.f3871c = (String[]) cipherSuites.clone();
    }

    public void f(d0... tlsVersions) {
        Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
        if (!this.f3869a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(tlsVersions.length);
        for (d0 d0Var : tlsVersions) {
            arrayList.add(d0Var.f6573a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        g((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void g(String... tlsVersions) {
        Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
        if (!this.f3869a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        if (tlsVersions.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.f3872d = (String[]) tlsVersions.clone();
    }

    public void h(String format, Object... args) throws IOException {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f3871c;
        if (this.f3870b) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.US;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            String strEncode = URLEncoder.encode(str, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(String.format(Locale.US, format, *args), \"UTF-8\")");
            byte[] bytes = strEncode.getBytes(AbstractC3930a.f34522a);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes);
            return;
        }
        if (this.f3869a) {
            Charset charset = AbstractC3930a.f34522a;
            byte[] bytes2 = "--".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "(this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes2);
            String str2 = C.j;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes3 = str2.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes3, "(this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes3);
            byte[] bytes4 = "\r\n".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes4, "(this as java.lang.String).getBytes(charset)");
            filterOutputStream.write(bytes4);
            this.f3869a = false;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        Object[] objArrCopyOf2 = Arrays.copyOf(args, args.length);
        byte[] bytes5 = N.m(format, "java.lang.String.format(format, *args)", objArrCopyOf2.length, objArrCopyOf2).getBytes(AbstractC3930a.f34522a);
        Intrinsics.checkNotNullExpressionValue(bytes5, "(this as java.lang.String).getBytes(charset)");
        filterOutputStream.write(bytes5);
    }

    public void i(String str, String str2, String str3) throws IOException {
        if (this.f3870b) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            byte[] bytes = N.m("%s=", "java.lang.String.format(format, *args)", 1, new Object[]{str}).getBytes(AbstractC3930a.f34522a);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            ((FilterOutputStream) this.f3871c).write(bytes);
            return;
        }
        h("Content-Disposition: form-data; name=\"%s\"", str);
        if (str2 != null) {
            h("; filename=\"%s\"", str2);
        }
        l("", new Object[0]);
        if (str3 != null) {
            l("%s: %s", CommonGatewayClient.HEADER_CONTENT_TYPE, str3);
        }
        l("", new Object[0]);
    }

    public void j(Uri contentUri, String key, String str) throws IOException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        if (str == null) {
            str = "content/unknown";
        }
        i(key, key, str);
        int iK = L.k(v.a().getContentResolver().openInputStream(contentUri), (FilterOutputStream) this.f3871c);
        l("", new Object[0]);
        n();
        E e2 = (E) this.f3872d;
        String strStringPlus = Intrinsics.stringPlus("    ", key);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iK)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
        e2.a(str2, strStringPlus);
    }

    public void k(String key, ParcelFileDescriptor descriptor, String str) throws IOException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (str == null) {
            str = "content/unknown";
        }
        i(key, key, str);
        int iK = L.k(new ParcelFileDescriptor.AutoCloseInputStream(descriptor), (FilterOutputStream) this.f3871c);
        l("", new Object[0]);
        n();
        E e2 = (E) this.f3872d;
        String strStringPlus = Intrinsics.stringPlus("    ", key);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iK)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
        e2.a(str2, strStringPlus);
    }

    public void l(String format, Object... args) throws IOException {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        h(format, Arrays.copyOf(args, args.length));
        if (this.f3870b) {
            return;
        }
        h("\r\n", new Object[0]);
    }

    public void m(String key, Object obj, C c5) {
        Intrinsics.checkNotNullParameter(key, "key");
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.f3871c;
        String str = C.j;
        if (Rb.c.J(obj)) {
            a(key, Rb.c.u(obj));
            return;
        }
        boolean z3 = obj instanceof Bitmap;
        E e2 = (E) this.f3872d;
        if (z3) {
            Bitmap bitmap = (Bitmap) obj;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            i(key, key, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, filterOutputStream);
            l("", new Object[0]);
            n();
            e2.a("<Image>", Intrinsics.stringPlus("    ", key));
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bytes = (byte[]) obj;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            i(key, key, "content/unknown");
            filterOutputStream.write(bytes);
            l("", new Object[0]);
            n();
            String strStringPlus = Intrinsics.stringPlus("    ", key);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bytes.length)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
            e2.a(str2, strStringPlus);
            return;
        }
        if (obj instanceof Uri) {
            j((Uri) obj, key, null);
            return;
        }
        if (obj instanceof ParcelFileDescriptor) {
            k(key, (ParcelFileDescriptor) obj, null);
            return;
        }
        if (!(obj instanceof B)) {
            throw new IllegalArgumentException("value is not a supported type.");
        }
        B b8 = (B) obj;
        Parcelable parcelable = b8.f19384b;
        boolean z7 = parcelable instanceof ParcelFileDescriptor;
        String str3 = b8.f19383a;
        if (z7) {
            k(key, (ParcelFileDescriptor) parcelable, str3);
        } else {
            if (!(parcelable instanceof Uri)) {
                throw new IllegalArgumentException("value is not a supported type.");
            }
            j((Uri) parcelable, key, str3);
        }
    }

    public void n() throws IOException {
        if (!this.f3870b) {
            l("--%s", C.j);
            return;
        }
        byte[] bytes = "&".getBytes(AbstractC3930a.f34522a);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        ((FilterOutputStream) this.f3871c).write(bytes);
    }
}
