package g7;

import com.google.gson.j;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: g7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3519c implements Closeable, Flushable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f32371l = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f32372m = new String[128];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f32373n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Writer f32374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f32375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f32377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f32378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f32379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f32382i;
    public String j;
    public boolean k;

    static {
        for (int i7 = 0; i7 <= 31; i7++) {
            f32372m[i7] = String.format("\\u%04x", Integer.valueOf(i7));
        }
        String[] strArr = f32372m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f32373n = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C3519c(Writer writer) {
        int[] iArr = new int[32];
        this.f32375b = iArr;
        this.f32376c = 0;
        if (iArr.length == 0) {
            this.f32375b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f32375b;
        int i7 = this.f32376c;
        this.f32376c = i7 + 1;
        iArr2[i7] = 6;
        this.f32381h = 2;
        this.k = true;
        Objects.requireNonNull(writer, "out == null");
        this.f32374a = writer;
        u(j.f20644d);
    }

    public void G(double d9) throws IOException {
        U();
        if (this.f32381h == 1 || !(Double.isNaN(d9) || Double.isInfinite(d9))) {
            d();
            this.f32374a.append((CharSequence) Double.toString(d9));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d9);
        }
    }

    public void I(long j) throws IOException {
        U();
        d();
        this.f32374a.write(Long.toString(j));
    }

    public void K(Boolean bool) throws IOException {
        if (bool == null) {
            q();
            return;
        }
        U();
        d();
        this.f32374a.write(bool.booleanValue() ? "true" : "false");
    }

    public void P(Number number) throws IOException {
        if (number == null) {
            q();
            return;
        }
        U();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !f32371l.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (this.f32381h != 1) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
        }
        d();
        this.f32374a.append((CharSequence) string);
    }

    public void Q(String str) throws IOException {
        if (str == null) {
            q();
            return;
        }
        U();
        d();
        y(str);
    }

    public void R(boolean z3) throws IOException {
        U();
        d();
        this.f32374a.write(z3 ? "true" : "false");
    }

    public final void U() throws IOException {
        if (this.j != null) {
            int iS = s();
            if (iS == 5) {
                this.f32374a.write(this.f32379f);
            } else if (iS != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            p();
            this.f32375b[this.f32376c - 1] = 4;
            y(this.j);
            this.j = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f32374a.close();
        int i7 = this.f32376c;
        if (i7 > 1 || (i7 == 1 && this.f32375b[i7 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f32376c = 0;
    }

    public final void d() throws IOException {
        int iS = s();
        if (iS == 1) {
            this.f32375b[this.f32376c - 1] = 2;
            p();
            return;
        }
        Writer writer = this.f32374a;
        if (iS == 2) {
            writer.append((CharSequence) this.f32379f);
            p();
        } else {
            if (iS == 4) {
                writer.append((CharSequence) this.f32378e);
                this.f32375b[this.f32376c - 1] = 5;
                return;
            }
            if (iS != 6) {
                if (iS != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f32381h != 1) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f32375b[this.f32376c - 1] = 7;
        }
    }

    public void flush() throws IOException {
        if (this.f32376c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f32374a.flush();
    }

    public void h() throws IOException {
        U();
        d();
        int i7 = this.f32376c;
        int[] iArr = this.f32375b;
        if (i7 == iArr.length) {
            this.f32375b = Arrays.copyOf(iArr, i7 * 2);
        }
        int[] iArr2 = this.f32375b;
        int i9 = this.f32376c;
        this.f32376c = i9 + 1;
        iArr2[i9] = 1;
        this.f32374a.write(91);
    }

    public void k() throws IOException {
        U();
        d();
        int i7 = this.f32376c;
        int[] iArr = this.f32375b;
        if (i7 == iArr.length) {
            this.f32375b = Arrays.copyOf(iArr, i7 * 2);
        }
        int[] iArr2 = this.f32375b;
        int i9 = this.f32376c;
        this.f32376c = i9 + 1;
        iArr2[i9] = 3;
        this.f32374a.write(123);
    }

    public final void l(int i7, int i9, char c5) throws IOException {
        int iS = s();
        if (iS != i9 && iS != i7) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.j != null) {
            throw new IllegalStateException("Dangling name: " + this.j);
        }
        this.f32376c--;
        if (iS == i9) {
            p();
        }
        this.f32374a.write(c5);
    }

    public void m() throws IOException {
        l(1, 2, ']');
    }

    public void n() throws IOException {
        l(3, 5, '}');
    }

    public void o(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.j != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iS = s();
        if (iS != 3 && iS != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.j = str;
    }

    public final void p() throws IOException {
        if (this.f32380g) {
            return;
        }
        String str = this.f32377d.f20646a;
        Writer writer = this.f32374a;
        writer.write(str);
        int i7 = this.f32376c;
        for (int i9 = 1; i9 < i7; i9++) {
            writer.write(this.f32377d.f20647b);
        }
    }

    public C3519c q() throws IOException {
        if (this.j != null) {
            if (!this.k) {
                this.j = null;
                return this;
            }
            U();
        }
        d();
        this.f32374a.write("null");
        return this;
    }

    public final int s() {
        int i7 = this.f32376c;
        if (i7 != 0) {
            return this.f32375b[i7 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void u(j jVar) {
        Objects.requireNonNull(jVar);
        this.f32377d = jVar;
        this.f32379f = ",";
        if (jVar.f20648c) {
            this.f32378e = ": ";
            if (jVar.f20646a.isEmpty()) {
                this.f32379f = ", ";
            }
        } else {
            this.f32378e = ":";
        }
        this.f32380g = this.f32377d.f20646a.isEmpty() && this.f32377d.f20647b.isEmpty();
    }

    public final void w(int i7) {
        if (i7 == 0) {
            throw null;
        }
        this.f32381h = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f32382i
            if (r0 == 0) goto L7
            java.lang.String[] r0 = g7.C3519c.f32373n
            goto L9
        L7:
            java.lang.String[] r0 = g7.C3519c.f32372m
        L9:
            java.io.Writer r1 = r8.f32374a
            r2 = 34
            r1.write(r2)
            int r3 = r9.length()
            r4 = 0
            r5 = r4
        L16:
            if (r4 >= r3) goto L41
            char r6 = r9.charAt(r4)
            r7 = 128(0x80, float:1.794E-43)
            if (r6 >= r7) goto L25
            r6 = r0[r6]
            if (r6 != 0) goto L32
            goto L3e
        L25:
            r7 = 8232(0x2028, float:1.1535E-41)
            if (r6 != r7) goto L2c
            java.lang.String r6 = "\\u2028"
            goto L32
        L2c:
            r7 = 8233(0x2029, float:1.1537E-41)
            if (r6 != r7) goto L3e
            java.lang.String r6 = "\\u2029"
        L32:
            if (r5 >= r4) goto L39
            int r7 = r4 - r5
            r1.write(r9, r5, r7)
        L39:
            r1.write(r6)
            int r5 = r4 + 1
        L3e:
            int r4 = r4 + 1
            goto L16
        L41:
            if (r5 >= r3) goto L47
            int r3 = r3 - r5
            r1.write(r9, r5, r3)
        L47:
            r1.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.C3519c.y(java.lang.String):void");
    }
}
