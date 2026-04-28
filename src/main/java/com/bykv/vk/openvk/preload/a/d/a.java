package com.bykv.vk.openvk.preload.a.d;

import com.bykv.vk.openvk.preload.a.b.e;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import m.AbstractC3879d;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public class a implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reader f16845b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f16852i;
    private int j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f16853l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String[] f16855n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int[] f16856o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16846c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final char[] f16847d = new char[1024];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16848e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16849f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16850g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16851h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f16844a = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f16854m = 1;

    static {
        e.f16801a = new e() { // from class: com.bykv.vk.openvk.preload.a.d.a.1
            @Override // com.bykv.vk.openvk.preload.a.b.e
            public final void a(a aVar) throws IOException {
                if (aVar instanceof com.bykv.vk.openvk.preload.a.b.a.e) {
                    throw null;
                }
                int iQ = aVar.f16844a;
                if (iQ == 0) {
                    iQ = aVar.q();
                }
                if (iQ == 13) {
                    aVar.f16844a = 9;
                    return;
                }
                if (iQ == 12) {
                    aVar.f16844a = 8;
                } else {
                    if (iQ == 14) {
                        aVar.f16844a = 10;
                        return;
                    }
                    throw new IllegalStateException("Expected a name but was " + aVar.f() + aVar.r());
                }
            }
        };
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f16853l = iArr;
        iArr[0] = 6;
        this.f16855n = new String[32];
        this.f16856o = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f16845b = reader;
    }

    private int s() throws IOException {
        String str;
        String str2;
        int i7;
        char c5 = this.f16847d[this.f16848e];
        if (c5 == 't' || c5 == 'T') {
            str = "true";
            str2 = "TRUE";
            i7 = 5;
        } else if (c5 == 'f' || c5 == 'F') {
            str = "false";
            str2 = "FALSE";
            i7 = 6;
        } else {
            if (c5 != 'n' && c5 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i7 = 7;
        }
        int length = str.length();
        for (int i9 = 1; i9 < length; i9++) {
            if (this.f16848e + i9 >= this.f16849f && !b(i9 + 1)) {
                return 0;
            }
            char c8 = this.f16847d[this.f16848e + i9];
            if (c8 != str.charAt(i9) && c8 != str2.charAt(i9)) {
                return 0;
            }
        }
        if ((this.f16848e + length < this.f16849f || b(length + 1)) && a(this.f16847d[this.f16848e + length])) {
            return 0;
        }
        this.f16848e += length;
        this.f16844a = i7;
        return i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x008f, code lost:
    
        if (a(r14) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0091, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0093, code lost:
    
        if (r9 != 2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0095, code lost:
    
        if (r10 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x009b, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x009d, code lost:
    
        if (r13 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a3, code lost:
    
        if (r11 != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a5, code lost:
    
        if (r13 != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00a7, code lost:
    
        if (r13 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00aa, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ab, code lost:
    
        r18.f16852i = r11;
        r18.f16848e += r8;
        r18.f16844a = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b6, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b7, code lost:
    
        if (r9 == 2) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ba, code lost:
    
        if (r9 == 4) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00bd, code lost:
    
        if (r9 != 7) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c0, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c2, code lost:
    
        r18.j = r8;
        r18.f16844a = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c8, code lost:
    
        return 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int t() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.d.a.t():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        v();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String u() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r6.f16848e
            int r4 = r3 + r2
            int r5 = r6.f16849f
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f16847d
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.v()
            goto L5c
        L4e:
            char[] r3 = r6.f16847d
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.b(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.f16847d
            int r4 = r6.f16848e
            r0.append(r3, r4, r2)
            int r3 = r6.f16848e
            int r3 = r3 + r2
            r6.f16848e = r3
            r2 = 1
            boolean r2 = r6.b(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f16847d
            int r3 = r6.f16848e
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.f16847d
            int r3 = r6.f16848e
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f16848e
            int r2 = r2 + r1
            r6.f16848e = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.d.a.u():java.lang.String");
    }

    private void v() throws IOException {
        if (!this.f16846c) {
            throw b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void w() throws IOException {
        char c5;
        do {
            if (this.f16848e >= this.f16849f && !b(1)) {
                return;
            }
            char[] cArr = this.f16847d;
            int i7 = this.f16848e;
            int i9 = i7 + 1;
            this.f16848e = i9;
            c5 = cArr[i7];
            if (c5 == '\n') {
                this.f16850g++;
                this.f16851h = i9;
                return;
            }
        } while (c5 != '\r');
    }

    private char x() throws IOException {
        int i7;
        if (this.f16848e == this.f16849f && !b(1)) {
            throw b("Unterminated escape sequence");
        }
        char[] cArr = this.f16847d;
        int i9 = this.f16848e;
        int i10 = i9 + 1;
        this.f16848e = i10;
        char c5 = cArr[i9];
        if (c5 == '\n') {
            this.f16850g++;
            this.f16851h = i10;
        } else if (c5 != '\"' && c5 != '\'' && c5 != '/' && c5 != '\\') {
            if (c5 == 'b') {
                return '\b';
            }
            if (c5 == 'f') {
                return '\f';
            }
            if (c5 == 'n') {
                return '\n';
            }
            if (c5 == 'r') {
                return '\r';
            }
            if (c5 == 't') {
                return '\t';
            }
            if (c5 != 'u') {
                throw b("Invalid escape sequence");
            }
            if (i9 + 5 > this.f16849f && !b(4)) {
                throw b("Unterminated escape sequence");
            }
            int i11 = this.f16848e;
            int i12 = i11 + 4;
            char c8 = 0;
            while (i11 < i12) {
                char c10 = this.f16847d[i11];
                char c11 = (char) (c8 << 4);
                if (c10 >= '0' && c10 <= '9') {
                    i7 = c10 - '0';
                } else if (c10 >= 'a' && c10 <= 'f') {
                    i7 = c10 - 'W';
                } else {
                    if (c10 < 'A' || c10 > 'F') {
                        throw new NumberFormatException("\\u".concat(new String(this.f16847d, this.f16848e, 4)));
                    }
                    i7 = c10 - '7';
                }
                c8 = (char) (i7 + c11);
                i11++;
            }
            this.f16848e += 4;
            return c8;
        }
        return c5;
    }

    private void y() throws IOException {
        b(true);
        int i7 = this.f16848e;
        int i9 = i7 - 1;
        this.f16848e = i9;
        if (i7 + 4 <= this.f16849f || b(5)) {
            char[] cArr = this.f16847d;
            if (cArr[i9] == ')' && cArr[i7] == ']' && cArr[i7 + 1] == '}' && cArr[i7 + 2] == '\'' && cArr[i7 + 3] == '\n') {
                this.f16848e += 5;
            }
        }
    }

    public final void a(boolean z3) {
        this.f16846c = z3;
    }

    public void b() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + f() + r());
        }
        int i7 = this.f16854m;
        this.f16854m = i7 - 1;
        int[] iArr = this.f16856o;
        int i9 = i7 - 2;
        iArr[i9] = iArr[i9] + 1;
        this.f16844a = 0;
    }

    public void c() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 1) {
            a(3);
            this.f16844a = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + f() + r());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f16844a = 0;
        this.f16853l[0] = 8;
        this.f16854m = 1;
        this.f16845b.close();
    }

    public void d() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + f() + r());
        }
        int i7 = this.f16854m;
        int i9 = i7 - 1;
        this.f16854m = i9;
        this.f16855n[i9] = null;
        int[] iArr = this.f16856o;
        int i10 = i7 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f16844a = 0;
    }

    public boolean e() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        return (iQ == 2 || iQ == 4) ? false : true;
    }

    public b f() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        switch (iQ) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public String g() throws IOException {
        String strB;
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 14) {
            strB = u();
        } else if (iQ == 12) {
            strB = b('\'');
        } else {
            if (iQ != 13) {
                throw new IllegalStateException("Expected a name but was " + f() + r());
            }
            strB = b('\"');
        }
        this.f16844a = 0;
        this.f16855n[this.f16854m - 1] = strB;
        return strB;
    }

    public String h() throws IOException {
        String str;
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 10) {
            str = u();
        } else if (iQ == 8) {
            str = b('\'');
        } else if (iQ == 9) {
            str = b('\"');
        } else if (iQ == 11) {
            str = this.k;
            this.k = null;
        } else if (iQ == 15) {
            str = Long.toString(this.f16852i);
        } else {
            if (iQ != 16) {
                throw new IllegalStateException("Expected a string but was " + f() + r());
            }
            str = new String(this.f16847d, this.f16848e, this.j);
            this.f16848e += this.j;
        }
        this.f16844a = 0;
        int[] iArr = this.f16856o;
        int i7 = this.f16854m - 1;
        iArr[i7] = iArr[i7] + 1;
        return str;
    }

    public boolean i() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 5) {
            this.f16844a = 0;
            int[] iArr = this.f16856o;
            int i7 = this.f16854m - 1;
            iArr[i7] = iArr[i7] + 1;
            return true;
        }
        if (iQ != 6) {
            throw new IllegalStateException("Expected a boolean but was " + f() + r());
        }
        this.f16844a = 0;
        int[] iArr2 = this.f16856o;
        int i9 = this.f16854m - 1;
        iArr2[i9] = iArr2[i9] + 1;
        return false;
    }

    public void j() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ != 7) {
            throw new IllegalStateException("Expected null but was " + f() + r());
        }
        this.f16844a = 0;
        int[] iArr = this.f16856o;
        int i7 = this.f16854m - 1;
        iArr[i7] = iArr[i7] + 1;
    }

    public double k() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 15) {
            this.f16844a = 0;
            int[] iArr = this.f16856o;
            int i7 = this.f16854m - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f16852i;
        }
        if (iQ == 16) {
            this.k = new String(this.f16847d, this.f16848e, this.j);
            this.f16848e += this.j;
        } else if (iQ == 8 || iQ == 9) {
            this.k = b(iQ == 8 ? '\'' : '\"');
        } else if (iQ == 10) {
            this.k = u();
        } else if (iQ != 11) {
            throw new IllegalStateException("Expected a double but was " + f() + r());
        }
        this.f16844a = 11;
        double d9 = Double.parseDouble(this.k);
        if (!this.f16846c && (Double.isNaN(d9) || Double.isInfinite(d9))) {
            throw new d("JSON forbids NaN and infinities: " + d9 + r());
        }
        this.k = null;
        this.f16844a = 0;
        int[] iArr2 = this.f16856o;
        int i9 = this.f16854m - 1;
        iArr2[i9] = iArr2[i9] + 1;
        return d9;
    }

    public long l() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 15) {
            this.f16844a = 0;
            int[] iArr = this.f16856o;
            int i7 = this.f16854m - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f16852i;
        }
        if (iQ == 16) {
            this.k = new String(this.f16847d, this.f16848e, this.j);
            this.f16848e += this.j;
        } else {
            if (iQ != 8 && iQ != 9 && iQ != 10) {
                throw new IllegalStateException("Expected a long but was " + f() + r());
            }
            if (iQ == 10) {
                this.k = u();
            } else {
                this.k = b(iQ == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.k);
                this.f16844a = 0;
                int[] iArr2 = this.f16856o;
                int i9 = this.f16854m - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.f16844a = 11;
        double d9 = Double.parseDouble(this.k);
        long j9 = (long) d9;
        if (j9 != d9) {
            throw new NumberFormatException("Expected a long but was " + this.k + r());
        }
        this.k = null;
        this.f16844a = 0;
        int[] iArr3 = this.f16856o;
        int i10 = this.f16854m - 1;
        iArr3[i10] = iArr3[i10] + 1;
        return j9;
    }

    public int m() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 15) {
            long j = this.f16852i;
            int i7 = (int) j;
            if (j != i7) {
                throw new NumberFormatException("Expected an int but was " + this.f16852i + r());
            }
            this.f16844a = 0;
            int[] iArr = this.f16856o;
            int i9 = this.f16854m - 1;
            iArr[i9] = iArr[i9] + 1;
            return i7;
        }
        if (iQ == 16) {
            this.k = new String(this.f16847d, this.f16848e, this.j);
            this.f16848e += this.j;
        } else {
            if (iQ != 8 && iQ != 9 && iQ != 10) {
                throw new IllegalStateException("Expected an int but was " + f() + r());
            }
            if (iQ == 10) {
                this.k = u();
            } else {
                this.k = b(iQ == 8 ? '\'' : '\"');
            }
            try {
                int i10 = Integer.parseInt(this.k);
                this.f16844a = 0;
                int[] iArr2 = this.f16856o;
                int i11 = this.f16854m - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return i10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f16844a = 11;
        double d9 = Double.parseDouble(this.k);
        int i12 = (int) d9;
        if (i12 != d9) {
            throw new NumberFormatException("Expected an int but was " + this.k + r());
        }
        this.k = null;
        this.f16844a = 0;
        int[] iArr3 = this.f16856o;
        int i13 = this.f16854m - 1;
        iArr3[i13] = iArr3[i13] + 1;
        return i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a3, code lost:
    
        v();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x009d. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.d.a.n():void");
    }

    public String o() {
        StringBuilder sb2 = new StringBuilder("$");
        int i7 = this.f16854m;
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = this.f16853l[i9];
            if (i10 == 1 || i10 == 2) {
                sb2.append('[');
                sb2.append(this.f16856o[i9]);
                sb2.append(']');
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                sb2.append('.');
                String str = this.f16855n[i9];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public final boolean p() {
        return this.f16846c;
    }

    public final int q() throws IOException {
        int iB;
        int[] iArr = this.f16853l;
        int i7 = this.f16854m;
        int i9 = iArr[i7 - 1];
        if (i9 == 1) {
            iArr[i7 - 1] = 2;
        } else if (i9 == 2) {
            int iB2 = b(true);
            if (iB2 != 44) {
                if (iB2 != 59) {
                    if (iB2 != 93) {
                        throw b("Unterminated array");
                    }
                    this.f16844a = 4;
                    return 4;
                }
                v();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i7 - 1] = 4;
                if (i9 == 5 && (iB = b(true)) != 44) {
                    if (iB != 59) {
                        if (iB != 125) {
                            throw b("Unterminated object");
                        }
                        this.f16844a = 2;
                        return 2;
                    }
                    v();
                }
                int iB3 = b(true);
                if (iB3 == 34) {
                    this.f16844a = 13;
                    return 13;
                }
                if (iB3 == 39) {
                    v();
                    this.f16844a = 12;
                    return 12;
                }
                if (iB3 == 125) {
                    if (i9 == 5) {
                        throw b("Expected name");
                    }
                    this.f16844a = 2;
                    return 2;
                }
                v();
                this.f16848e--;
                if (!a((char) iB3)) {
                    throw b("Expected name");
                }
                this.f16844a = 14;
                return 14;
            }
            if (i9 == 4) {
                iArr[i7 - 1] = 5;
                int iB4 = b(true);
                if (iB4 != 58) {
                    if (iB4 != 61) {
                        throw b("Expected ':'");
                    }
                    v();
                    if (this.f16848e < this.f16849f || b(1)) {
                        char[] cArr = this.f16847d;
                        int i10 = this.f16848e;
                        if (cArr[i10] == '>') {
                            this.f16848e = i10 + 1;
                        }
                    }
                }
            } else if (i9 == 6) {
                if (this.f16846c) {
                    y();
                }
                this.f16853l[this.f16854m - 1] = 7;
            } else if (i9 == 7) {
                if (b(false) == -1) {
                    this.f16844a = 17;
                    return 17;
                }
                v();
                this.f16848e--;
            } else if (i9 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iB5 = b(true);
        if (iB5 == 34) {
            this.f16844a = 9;
            return 9;
        }
        if (iB5 == 39) {
            v();
            this.f16844a = 8;
            return 8;
        }
        if (iB5 != 44 && iB5 != 59) {
            if (iB5 == 91) {
                this.f16844a = 3;
                return 3;
            }
            if (iB5 != 93) {
                if (iB5 == 123) {
                    this.f16844a = 1;
                    return 1;
                }
                this.f16848e--;
                int iS = s();
                if (iS != 0) {
                    return iS;
                }
                int iT = t();
                if (iT != 0) {
                    return iT;
                }
                if (!a(this.f16847d[this.f16848e])) {
                    throw b("Expected value");
                }
                v();
                this.f16844a = 10;
                return 10;
            }
            if (i9 == 1) {
                this.f16844a = 4;
                return 4;
            }
        }
        if (i9 != 1 && i9 != 2) {
            throw b("Unexpected value");
        }
        v();
        this.f16848e--;
        this.f16844a = 7;
        return 7;
    }

    public final String r() {
        StringBuilder sbS = AbstractC3879d.s(" at line ", this.f16850g + 1, " column ", (this.f16848e - this.f16851h) + 1, " path ");
        sbS.append(o());
        return sbS.toString();
    }

    public String toString() {
        return getClass().getSimpleName() + r();
    }

    public void a() throws IOException {
        int iQ = this.f16844a;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 3) {
            a(1);
            this.f16856o[this.f16854m - 1] = 0;
            this.f16844a = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + f() + r());
        }
    }

    private void c(char c5) throws IOException {
        char[] cArr = this.f16847d;
        while (true) {
            int i7 = this.f16848e;
            int i9 = this.f16849f;
            while (true) {
                if (i7 < i9) {
                    int i10 = i7 + 1;
                    char c8 = cArr[i7];
                    if (c8 == c5) {
                        this.f16848e = i10;
                        return;
                    }
                    if (c8 == '\\') {
                        this.f16848e = i10;
                        x();
                        break;
                    } else {
                        if (c8 == '\n') {
                            this.f16850g++;
                            this.f16851h = i10;
                        }
                        i7 = i10;
                    }
                } else {
                    this.f16848e = i7;
                    if (!b(1)) {
                        throw b("Unterminated string");
                    }
                }
            }
        }
    }

    private String b(char c5) throws IOException {
        char[] cArr = this.f16847d;
        StringBuilder sb2 = null;
        while (true) {
            int i7 = this.f16848e;
            int i9 = this.f16849f;
            int i10 = i7;
            while (true) {
                if (i10 < i9) {
                    int i11 = i10 + 1;
                    char c8 = cArr[i10];
                    if (c8 == c5) {
                        this.f16848e = i11;
                        int i12 = (i11 - i7) - 1;
                        if (sb2 == null) {
                            return new String(cArr, i7, i12);
                        }
                        sb2.append(cArr, i7, i12);
                        return sb2.toString();
                    }
                    if (c8 == '\\') {
                        this.f16848e = i11;
                        int i13 = i11 - i7;
                        int i14 = i13 - 1;
                        if (sb2 == null) {
                            sb2 = new StringBuilder(Math.max(i13 << 1, 16));
                        }
                        sb2.append(cArr, i7, i14);
                        sb2.append(x());
                    } else {
                        if (c8 == '\n') {
                            this.f16850g++;
                            this.f16851h = i11;
                        }
                        i10 = i11;
                    }
                } else {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max((i10 - i7) << 1, 16));
                    }
                    sb2.append(cArr, i7, i10 - i7);
                    this.f16848e = i10;
                    if (!b(1)) {
                        throw b("Unterminated string");
                    }
                }
            }
        }
    }

    private boolean a(char c5) throws IOException {
        if (c5 == '\t' || c5 == '\n' || c5 == '\f' || c5 == '\r' || c5 == ' ') {
            return false;
        }
        if (c5 != '#') {
            if (c5 == ',') {
                return false;
            }
            if (c5 != '/' && c5 != '=') {
                if (c5 == '{' || c5 == '}' || c5 == ':') {
                    return false;
                }
                if (c5 != ';') {
                    switch (c5) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        v();
        return false;
    }

    private void a(int i7) {
        int i9 = this.f16854m;
        int[] iArr = this.f16853l;
        if (i9 == iArr.length) {
            int i10 = i9 << 1;
            this.f16853l = Arrays.copyOf(iArr, i10);
            this.f16856o = Arrays.copyOf(this.f16856o, i10);
            this.f16855n = (String[]) Arrays.copyOf(this.f16855n, i10);
        }
        int[] iArr2 = this.f16853l;
        int i11 = this.f16854m;
        this.f16854m = i11 + 1;
        iArr2[i11] = i7;
    }

    private boolean a(String str) throws IOException {
        int i7;
        int length = str.length();
        while (true) {
            if (this.f16848e + length > this.f16849f && !b(length)) {
                return false;
            }
            char[] cArr = this.f16847d;
            int i9 = this.f16848e;
            if (cArr[i9] != '\n') {
                while (i7 < length) {
                    i7 = this.f16847d[this.f16848e + i7] == str.charAt(i7) ? i7 + 1 : 0;
                }
                return true;
            }
            this.f16850g++;
            this.f16851h = i9 + 1;
            this.f16848e++;
        }
    }

    private boolean b(int i7) throws IOException {
        int i9;
        int i10;
        char[] cArr = this.f16847d;
        int i11 = this.f16851h;
        int i12 = this.f16848e;
        this.f16851h = i11 - i12;
        int i13 = this.f16849f;
        if (i13 != i12) {
            int i14 = i13 - i12;
            this.f16849f = i14;
            System.arraycopy(cArr, i12, cArr, 0, i14);
        } else {
            this.f16849f = 0;
        }
        this.f16848e = 0;
        do {
            Reader reader = this.f16845b;
            int i15 = this.f16849f;
            int i16 = reader.read(cArr, i15, cArr.length - i15);
            if (i16 == -1) {
                return false;
            }
            i9 = this.f16849f + i16;
            this.f16849f = i9;
            if (this.f16850g == 0 && (i10 = this.f16851h) == 0 && i9 > 0 && cArr[0] == 65279) {
                this.f16848e++;
                this.f16851h = i10 + 1;
                i7++;
            }
        } while (i9 < i7);
        return true;
    }

    private int b(boolean z3) throws IOException {
        char[] cArr = this.f16847d;
        int i7 = this.f16848e;
        int i9 = this.f16849f;
        while (true) {
            if (i7 == i9) {
                this.f16848e = i7;
                if (!b(1)) {
                    if (!z3) {
                        return -1;
                    }
                    throw new EOFException("End of input" + r());
                }
                i7 = this.f16848e;
                i9 = this.f16849f;
            }
            int i10 = i7 + 1;
            char c5 = cArr[i7];
            if (c5 == '\n') {
                this.f16850g++;
                this.f16851h = i10;
            } else if (c5 != ' ' && c5 != '\r' && c5 != '\t') {
                if (c5 == '/') {
                    this.f16848e = i10;
                    if (i10 == i9) {
                        this.f16848e = i7;
                        boolean zB = b(2);
                        this.f16848e++;
                        if (!zB) {
                            return c5;
                        }
                    }
                    v();
                    int i11 = this.f16848e;
                    char c8 = cArr[i11];
                    if (c8 == '*') {
                        this.f16848e = i11 + 1;
                        if (a("*/")) {
                            i7 = this.f16848e + 2;
                            i9 = this.f16849f;
                        } else {
                            throw b("Unterminated comment");
                        }
                    } else {
                        if (c8 != '/') {
                            return c5;
                        }
                        this.f16848e = i11 + 1;
                        w();
                        i7 = this.f16848e;
                        i9 = this.f16849f;
                    }
                } else if (c5 == '#') {
                    this.f16848e = i10;
                    v();
                    w();
                    i7 = this.f16848e;
                    i9 = this.f16849f;
                } else {
                    this.f16848e = i10;
                    return c5;
                }
            }
            i7 = i10;
        }
    }

    private IOException b(String str) throws IOException {
        StringBuilder sbB = AbstractC4428f.b(str);
        sbB.append(r());
        throw new d(sbB.toString());
    }
}
