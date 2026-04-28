package Qb;

import K9.p;
import K9.t;
import M4.l;
import Pb.D;
import Pb.F;
import Pb.X;
import Pb.Z;
import Wb.C0636c;
import com.mbridge.msdk.video.bt.component.e;
import dc.C3337h;
import dc.InterfaceC3339j;
import dc.J;
import dc.y;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mb.AbstractC3930a;
import mb.j;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f6778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D f6779b = l.u(new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Z f6780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f6781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeZone f6782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f6783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f6784g;
    public static final String userAgent = "okhttp/4.12.0";

    /* JADX WARN: Code restructure failed: missing block: B:65:0x015e, code lost:
    
        continue;
     */
    static {
        /*
            Method dump skipped, instruction units count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Qb.c.<clinit>():void");
    }

    public static final boolean a(F f5, F other) {
        Intrinsics.checkNotNullParameter(f5, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.areEqual(f5.f6416d, other.f6416d) && f5.f6417e == other.f6417e && Intrinsics.areEqual(f5.f6413a, other.f6413a);
    }

    public static final int b(long j, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter("timeout", "name");
        if (j < 0) {
            throw new IllegalStateException("timeout < 0".toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout too large.".toString());
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout too small.".toString());
    }

    public static final void c(Closeable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void d(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e10) {
            if (!Intrinsics.areEqual(e10.getMessage(), "bio == null")) {
                throw e10;
            }
        } catch (Exception unused) {
        }
    }

    public static final int e(int i7, int i9, String str, String delimiters) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        while (i7 < i9) {
            if (u.G(delimiters, str.charAt(i7))) {
                return i7;
            }
            i7++;
        }
        return i9;
    }

    public static final int f(String str, int i7, int i9, char c5) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        while (i7 < i9) {
            if (str.charAt(i7) == c5) {
                return i7;
            }
            i7++;
        }
        return i9;
    }

    public static final boolean g(J j, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(j, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        try {
            return t(j, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String h(String format, Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    public static final boolean i(Comparator comparator, String[] strArr, String[] strArr2) {
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator it = ArrayIteratorKt.iterator(strArr2);
                while (it.hasNext()) {
                    if (comparator.compare(str, (String) it.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long j(X x3) {
        Intrinsics.checkNotNullParameter(x3, "<this>");
        String strB = x3.f6533f.b("Content-Length");
        if (strB == null) {
            return -1L;
        }
        Intrinsics.checkNotNullParameter(strB, "<this>");
        try {
            return Long.parseLong(strB);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List listUnmodifiableList = Collections.unmodifiableList(p.f0(Arrays.copyOf(objArr, objArr.length)));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int l(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (Intrinsics.compare((int) cCharAt, 31) <= 0 || Intrinsics.compare((int) cCharAt, 127) >= 0) {
                return i7;
            }
        }
        return -1;
    }

    public static final int m(int i7, int i9, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        while (i7 < i9) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i7;
            }
            i7++;
        }
        return i9;
    }

    public static final int n(int i7, int i9, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i10 = i9 - 1;
        if (i7 <= i10) {
            while (true) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i10 + 1;
                }
                if (i10 == i7) {
                    break;
                }
                i10--;
            }
        }
        return i7;
    }

    public static final String[] o(Comparator comparator, String[] strArr, String[] other) {
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = other.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                if (comparator.compare(str, other[i7]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i7++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean p(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return u.J(name, "Authorization") || u.J(name, "Cookie") || u.J(name, "Proxy-Authorization") || u.J(name, "Set-Cookie");
    }

    public static final int q(char c5) {
        if ('0' <= c5 && c5 < ':') {
            return c5 - '0';
        }
        if ('a' <= c5 && c5 < 'g') {
            return c5 - 'W';
        }
        if ('A' > c5 || c5 >= 'G') {
            return -1;
        }
        return c5 - '7';
    }

    public static final Charset r(InterfaceC3339j interfaceC3339j, Charset charset) {
        Charset charsetForName;
        Intrinsics.checkNotNullParameter(interfaceC3339j, "<this>");
        Intrinsics.checkNotNullParameter(charset, "default");
        int iL = interfaceC3339j.L(f6781d);
        if (iL == -1) {
            return charset;
        }
        if (iL == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iL == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            Intrinsics.checkNotNullExpressionValue(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iL == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            Intrinsics.checkNotNullExpressionValue(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iL == 3) {
            Charset charset2 = AbstractC3930a.f34522a;
            charsetForName = AbstractC3930a.f34526e;
            if (charsetForName == null) {
                charsetForName = Charset.forName("UTF-32BE");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                AbstractC3930a.f34526e = charsetForName;
            }
        } else {
            if (iL != 4) {
                throw new AssertionError();
            }
            Charset charset3 = AbstractC3930a.f34522a;
            charsetForName = AbstractC3930a.f34525d;
            if (charsetForName == null) {
                charsetForName = Charset.forName("UTF-32LE");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                AbstractC3930a.f34525d = charsetForName;
            }
        }
        return charsetForName;
    }

    public static final int s(InterfaceC3339j interfaceC3339j) {
        Intrinsics.checkNotNullParameter(interfaceC3339j, "<this>");
        return (interfaceC3339j.readByte() & 255) | ((interfaceC3339j.readByte() & 255) << 16) | ((interfaceC3339j.readByte() & 255) << 8);
    }

    public static final boolean t(J j, int i7, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(j, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = j.timeout().e() ? j.timeout().c() - jNanoTime : Long.MAX_VALUE;
        j.timeout().d(Math.min(jC, timeUnit.toNanos(i7)) + jNanoTime);
        try {
            C3337h c3337h = new C3337h();
            while (j.read(c3337h, 8192L) != -1) {
                c3337h.k();
            }
            if (jC == Long.MAX_VALUE) {
                j.timeout().a();
            } else {
                j.timeout().d(jNanoTime + jC);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                j.timeout().a();
            } else {
                j.timeout().d(jNanoTime + jC);
            }
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                j.timeout().a();
            } else {
                j.timeout().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final D u(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0636c c0636c = (C0636c) it.next();
            String name = c0636c.f8157a.r();
            String value = c0636c.f8158b.r();
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            arrayList.add(name);
            arrayList.add(u.s0(value).toString());
        }
        return new D((String[]) arrayList.toArray(new String[0]));
    }

    public static final String v(F f5, boolean z3) {
        Intrinsics.checkNotNullParameter(f5, "<this>");
        boolean zF = u.F(f5.f6416d, ":", false);
        String strF = f5.f6416d;
        if (zF) {
            strF = e.f(']', "[", strF);
        }
        int i7 = f5.f6417e;
        if (!z3) {
            String scheme = f5.f6413a;
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            if (i7 == (Intrinsics.areEqual(scheme, "http") ? 80 : Intrinsics.areEqual(scheme, "https") ? 443 : -1)) {
                return strF;
            }
        }
        return strF + ':' + i7;
    }

    public static final List w(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(t.d1(list));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final int x(int i7, String str) {
        if (str == null) {
            return i7;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i7;
        }
    }

    public static final String y(int i7, int i9, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iM = m(i7, i9, str);
        String strSubstring = str.substring(iM, n(iM, i9, str));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
