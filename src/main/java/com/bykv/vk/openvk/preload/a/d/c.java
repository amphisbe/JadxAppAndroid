package com.bykv.vk.openvk.preload.a.d;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f16866a = new String[128];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f16867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Writer f16868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f16869d = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16870e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f16871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f16872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16874i;
    private String j;
    private boolean k;

    static {
        for (int i7 = 0; i7 <= 31; i7++) {
            f16866a[i7] = String.format("\\u%04x", Integer.valueOf(i7));
        }
        String[] strArr = f16866a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f16867b = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        a(6);
        this.f16872g = ":";
        this.k = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f16868c = writer;
    }

    private int i() {
        int i7 = this.f16870e;
        if (i7 != 0) {
            return this.f16869d[i7 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void j() throws IOException {
        if (this.j != null) {
            l();
            c(this.j);
            this.j = null;
        }
    }

    private void k() throws IOException {
        if (this.f16871f == null) {
            return;
        }
        this.f16868c.write(10);
        int i7 = this.f16870e;
        for (int i9 = 1; i9 < i7; i9++) {
            this.f16868c.write(this.f16871f);
        }
    }

    private void l() throws IOException {
        int i7 = i();
        if (i7 == 5) {
            this.f16868c.write(44);
        } else if (i7 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        k();
        b(4);
    }

    private void m() throws IOException {
        int i7 = i();
        if (i7 == 1) {
            b(2);
            k();
            return;
        }
        if (i7 == 2) {
            this.f16868c.append(',');
            k();
        } else {
            if (i7 == 4) {
                this.f16868c.append((CharSequence) this.f16872g);
                b(5);
                return;
            }
            if (i7 != 6) {
                if (i7 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f16873h) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            b(7);
        }
    }

    public final void a(boolean z3) {
        this.f16873h = z3;
    }

    public final void b(boolean z3) {
        this.f16874i = z3;
    }

    public final void c(boolean z3) {
        this.k = z3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f16868c.close();
        int i7 = this.f16870e;
        if (i7 > 1 || (i7 == 1 && this.f16869d[i7 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f16870e = 0;
    }

    public final c d() throws IOException {
        j();
        return a(1, '[');
    }

    public final c e() throws IOException {
        return a(1, 2, ']');
    }

    public final c f() throws IOException {
        j();
        return a(3, '{');
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.f16870e == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f16868c.flush();
    }

    public final c g() throws IOException {
        return a(3, 5, '}');
    }

    public final c h() throws IOException {
        if (this.j != null) {
            if (!this.k) {
                this.j = null;
                return this;
            }
            j();
        }
        m();
        this.f16868c.write("null");
        return this;
    }

    public final boolean a() {
        return this.f16873h;
    }

    public final boolean b() {
        return this.f16874i;
    }

    public final boolean c() {
        return this.k;
    }

    private c a(int i7, char c5) throws IOException {
        m();
        a(i7);
        this.f16868c.write(c5);
        return this;
    }

    private void b(int i7) {
        this.f16869d[this.f16870e - 1] = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f16874i
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.bykv.vk.openvk.preload.a.d.c.f16867b
            goto L9
        L7:
            java.lang.String[] r0 = com.bykv.vk.openvk.preload.a.d.c.f16866a
        L9:
            java.io.Writer r1 = r8.f16868c
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f16868c
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f16868c
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f16868c
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f16868c
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.d.c.c(java.lang.String):void");
    }

    public final c d(boolean z3) throws IOException {
        j();
        m();
        this.f16868c.write(z3 ? "true" : "false");
        return this;
    }

    public final c b(String str) throws IOException {
        if (str == null) {
            return h();
        }
        j();
        m();
        c(str);
        return this;
    }

    private c a(int i7, int i9, char c5) throws IOException {
        int i10 = i();
        if (i10 != i9 && i10 != i7) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.j == null) {
            this.f16870e--;
            if (i10 == i9) {
                k();
            }
            this.f16868c.write(c5);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.j);
    }

    private void a(int i7) {
        int i9 = this.f16870e;
        int[] iArr = this.f16869d;
        if (i9 == iArr.length) {
            this.f16869d = Arrays.copyOf(iArr, i9 << 1);
        }
        int[] iArr2 = this.f16869d;
        int i10 = this.f16870e;
        this.f16870e = i10 + 1;
        iArr2[i10] = i7;
    }

    public final c a(String str) throws IOException {
        if (str != null) {
            if (this.j == null) {
                if (this.f16870e != 0) {
                    this.j = str;
                    return this;
                }
                throw new IllegalStateException("JsonWriter is closed.");
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("name == null");
    }

    public final c a(Boolean bool) throws IOException {
        if (bool == null) {
            return h();
        }
        j();
        m();
        this.f16868c.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public final c a(long j) throws IOException {
        j();
        m();
        this.f16868c.write(Long.toString(j));
        return this;
    }

    public final c a(Number number) throws IOException {
        if (number == null) {
            return h();
        }
        j();
        String string = number.toString();
        if (!this.f16873h && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(number)));
        }
        m();
        this.f16868c.append((CharSequence) string);
        return this;
    }
}
