package g7;

import com.mbridge.msdk.video.bt.component.e;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import m.AbstractC3879d;
import t.AbstractC4428f;

/* JADX INFO: renamed from: g7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3517a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Reader f32349a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f32356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32357i;
    public String j;
    public int[] k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String[] f32359m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f32360n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f32361o = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f32350b = new char[1024];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32351c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32352d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32353e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32354f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32355g = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32358l = 1;

    static {
        Rb.c.f7083b = new Rb.c(25);
    }

    public C3517a(Reader reader) {
        int[] iArr = new int[32];
        this.k = iArr;
        iArr[0] = 6;
        this.f32359m = new String[32];
        this.f32360n = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f32349a = reader;
    }

    public boolean G() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 5) {
            this.f32355g = 0;
            int[] iArr = this.f32360n;
            int i7 = this.f32358l - 1;
            iArr[i7] = iArr[i7] + 1;
            return true;
        }
        if (iL != 6) {
            throw i0("a boolean");
        }
        this.f32355g = 0;
        int[] iArr2 = this.f32360n;
        int i9 = this.f32358l - 1;
        iArr2[i9] = iArr2[i9] + 1;
        return false;
    }

    public double I() throws C3520d {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 15) {
            this.f32355g = 0;
            int[] iArr = this.f32360n;
            int i7 = this.f32358l - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f32356h;
        }
        if (iL == 16) {
            this.j = new String(this.f32350b, this.f32351c, this.f32357i);
            this.f32351c += this.f32357i;
        } else if (iL == 8 || iL == 9) {
            this.j = W(iL == 8 ? '\'' : '\"');
        } else if (iL == 10) {
            this.j = Y();
        } else if (iL != 11) {
            throw i0("a double");
        }
        this.f32355g = 11;
        double d9 = Double.parseDouble(this.j);
        if (this.f32361o != 1 && (Double.isNaN(d9) || Double.isInfinite(d9))) {
            h0("JSON forbids NaN and infinities: " + d9);
            throw null;
        }
        this.j = null;
        this.f32355g = 0;
        int[] iArr2 = this.f32360n;
        int i9 = this.f32358l - 1;
        iArr2[i9] = iArr2[i9] + 1;
        return d9;
    }

    public int K() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 15) {
            long j = this.f32356h;
            int i7 = (int) j;
            if (j != i7) {
                throw new NumberFormatException("Expected an int but was " + this.f32356h + y());
            }
            this.f32355g = 0;
            int[] iArr = this.f32360n;
            int i9 = this.f32358l - 1;
            iArr[i9] = iArr[i9] + 1;
            return i7;
        }
        if (iL == 16) {
            this.j = new String(this.f32350b, this.f32351c, this.f32357i);
            this.f32351c += this.f32357i;
        } else {
            if (iL != 8 && iL != 9 && iL != 10) {
                throw i0("an int");
            }
            if (iL == 10) {
                this.j = Y();
            } else {
                this.j = W(iL == 8 ? '\'' : '\"');
            }
            try {
                int i10 = Integer.parseInt(this.j);
                this.f32355g = 0;
                int[] iArr2 = this.f32360n;
                int i11 = this.f32358l - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return i10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f32355g = 11;
        double d9 = Double.parseDouble(this.j);
        int i12 = (int) d9;
        if (i12 != d9) {
            throw new NumberFormatException("Expected an int but was " + this.j + y());
        }
        this.j = null;
        this.f32355g = 0;
        int[] iArr3 = this.f32360n;
        int i13 = this.f32358l - 1;
        iArr3[i13] = iArr3[i13] + 1;
        return i12;
    }

    public long P() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 15) {
            this.f32355g = 0;
            int[] iArr = this.f32360n;
            int i7 = this.f32358l - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f32356h;
        }
        if (iL == 16) {
            this.j = new String(this.f32350b, this.f32351c, this.f32357i);
            this.f32351c += this.f32357i;
        } else {
            if (iL != 8 && iL != 9 && iL != 10) {
                throw i0("a long");
            }
            if (iL == 10) {
                this.j = Y();
            } else {
                this.j = W(iL == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.j);
                this.f32355g = 0;
                int[] iArr2 = this.f32360n;
                int i9 = this.f32358l - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.f32355g = 11;
        double d9 = Double.parseDouble(this.j);
        long j9 = (long) d9;
        if (j9 != d9) {
            throw new NumberFormatException("Expected a long but was " + this.j + y());
        }
        this.j = null;
        this.f32355g = 0;
        int[] iArr3 = this.f32360n;
        int i10 = this.f32358l - 1;
        iArr3[i10] = iArr3[i10] + 1;
        return j9;
    }

    public String Q() throws C3520d {
        String strW;
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 14) {
            strW = Y();
        } else if (iL == 12) {
            strW = W('\'');
        } else {
            if (iL != 13) {
                throw i0("a name");
            }
            strW = W('\"');
        }
        this.f32355g = 0;
        this.f32359m[this.f32358l - 1] = strW;
        return strW;
    }

    public final int R(boolean z3) throws IOException {
        int i7 = this.f32351c;
        int i9 = this.f32352d;
        while (true) {
            if (i7 == i9) {
                this.f32351c = i7;
                if (!o(1)) {
                    if (!z3) {
                        return -1;
                    }
                    throw new EOFException("End of input" + y());
                }
                i7 = this.f32351c;
                i9 = this.f32352d;
            }
            int i10 = i7 + 1;
            char[] cArr = this.f32350b;
            char c5 = cArr[i7];
            if (c5 == '\n') {
                this.f32353e++;
                this.f32354f = i10;
            } else if (c5 != ' ' && c5 != '\r' && c5 != '\t') {
                if (c5 == '/') {
                    this.f32351c = i10;
                    if (i10 == i9) {
                        this.f32351c = i7;
                        boolean zO = o(2);
                        this.f32351c++;
                        if (!zO) {
                            return c5;
                        }
                    }
                    k();
                    int i11 = this.f32351c;
                    char c8 = cArr[i11];
                    if (c8 == '*') {
                        this.f32351c = i11 + 1;
                        while (true) {
                            if (this.f32351c + 2 > this.f32352d && !o(2)) {
                                h0("Unterminated comment");
                                throw null;
                            }
                            int i12 = this.f32351c;
                            if (cArr[i12] != '\n') {
                                for (int i13 = 0; i13 < 2; i13++) {
                                    if (cArr[this.f32351c + i13] != "*/".charAt(i13)) {
                                        break;
                                    }
                                }
                                i7 = this.f32351c + 2;
                                i9 = this.f32352d;
                                break;
                            }
                            this.f32353e++;
                            this.f32354f = i12 + 1;
                            this.f32351c++;
                        }
                    } else {
                        if (c8 != '/') {
                            return c5;
                        }
                        this.f32351c = i11 + 1;
                        e0();
                        i7 = this.f32351c;
                        i9 = this.f32352d;
                    }
                } else {
                    if (c5 != '#') {
                        this.f32351c = i10;
                        return c5;
                    }
                    this.f32351c = i10;
                    k();
                    e0();
                    i7 = this.f32351c;
                    i9 = this.f32352d;
                }
            }
            i7 = i10;
        }
    }

    public void U() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL != 7) {
            throw i0("null");
        }
        this.f32355g = 0;
        int[] iArr = this.f32360n;
        int i7 = this.f32358l - 1;
        iArr[i7] = iArr[i7] + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
    
        r11.f32351c = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        if (r1 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        if (r1 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007b, code lost:
    
        r1.append(r5, r3, r2 - r3);
        r11.f32351c = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String W(char r12) throws g7.C3520d {
        /*
            r11 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r11.f32351c
            int r3 = r11.f32352d
        L6:
            r4 = r3
            r3 = r2
        L8:
            char[] r5 = r11.f32350b
            r6 = 1
            r7 = 16
            if (r2 >= r4) goto L6b
            int r8 = r2 + 1
            char r2 = r5[r2]
            int r9 = r11.f32361o
            r10 = 3
            if (r9 != r10) goto L23
            r9 = 32
            if (r2 < r9) goto L1d
            goto L23
        L1d:
            java.lang.String r12 = "Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode"
            r11.h0(r12)
            throw r0
        L23:
            if (r2 != r12) goto L39
            r11.f32351c = r8
            int r8 = r8 - r3
            int r8 = r8 - r6
            if (r1 != 0) goto L31
            java.lang.String r12 = new java.lang.String
            r12.<init>(r5, r3, r8)
            return r12
        L31:
            r1.append(r5, r3, r8)
            java.lang.String r12 = r1.toString()
            return r12
        L39:
            r9 = 92
            if (r2 != r9) goto L5e
            r11.f32351c = r8
            int r8 = r8 - r3
            int r2 = r8 + (-1)
            if (r1 != 0) goto L4f
            int r8 = r8 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r8, r7)
            r1.<init>(r4)
        L4f:
            r1.append(r5, r3, r2)
            char r2 = r11.b0()
            r1.append(r2)
            int r2 = r11.f32351c
            int r3 = r11.f32352d
            goto L6
        L5e:
            r5 = 10
            if (r2 != r5) goto L69
            int r2 = r11.f32353e
            int r2 = r2 + r6
            r11.f32353e = r2
            r11.f32354f = r8
        L69:
            r2 = r8
            goto L8
        L6b:
            if (r1 != 0) goto L7b
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r7)
            r4.<init>(r1)
            r1 = r4
        L7b:
            int r4 = r2 - r3
            r1.append(r5, r3, r4)
            r11.f32351c = r2
            boolean r2 = r11.o(r6)
            if (r2 == 0) goto L8a
            goto L2
        L8a:
            java.lang.String r12 = "Unterminated string"
            r11.h0(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.C3517a.W(char):java.lang.String");
    }

    public String X() {
        String str;
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL == 10) {
            str = Y();
        } else if (iL == 8) {
            str = W('\'');
        } else if (iL == 9) {
            str = W('\"');
        } else if (iL == 11) {
            str = this.j;
            this.j = null;
        } else if (iL == 15) {
            str = Long.toString(this.f32356h);
        } else {
            if (iL != 16) {
                throw i0("a string");
            }
            str = new String(this.f32350b, this.f32351c, this.f32357i);
            this.f32351c += this.f32357i;
        }
        this.f32355g = 0;
        int[] iArr = this.f32360n;
        int i7 = this.f32358l - 1;
        iArr[i7] = iArr[i7] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        k();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String Y() throws g7.C3520d {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r7.f32351c
            int r4 = r3 + r2
            int r5 = r7.f32352d
            char[] r6 = r7.f32350b
            if (r4 >= r5) goto L4e
            int r3 = r3 + r2
            char r3 = r6[r3]
            r4 = 9
            if (r3 == r4) goto L5a
            r4 = 10
            if (r3 == r4) goto L5a
            r4 = 12
            if (r3 == r4) goto L5a
            r4 = 13
            if (r3 == r4) goto L5a
            r4 = 32
            if (r3 == r4) goto L5a
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5a
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5a
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5a
            r4 = 58
            if (r3 == r4) goto L5a
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5a;
                case 92: goto L4a;
                case 93: goto L5a;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r7.k()
            goto L5a
        L4e:
            int r3 = r6.length
            if (r2 >= r3) goto L5c
            int r3 = r2 + 1
            boolean r3 = r7.o(r3)
            if (r3 == 0) goto L5a
            goto L3
        L5a:
            r1 = r2
            goto L7a
        L5c:
            if (r0 != 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L69:
            int r3 = r7.f32351c
            r0.append(r6, r3, r2)
            int r3 = r7.f32351c
            int r3 = r3 + r2
            r7.f32351c = r3
            r2 = 1
            boolean r2 = r7.o(r2)
            if (r2 != 0) goto L2
        L7a:
            if (r0 != 0) goto L84
            java.lang.String r0 = new java.lang.String
            int r2 = r7.f32351c
            r0.<init>(r6, r2, r1)
            goto L8d
        L84:
            int r2 = r7.f32351c
            r0.append(r6, r2, r1)
            java.lang.String r0 = r0.toString()
        L8d:
            int r2 = r7.f32351c
            int r2 = r2 + r1
            r7.f32351c = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.C3517a.Y():java.lang.String");
    }

    public EnumC3518b Z() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        switch (iL) {
            case 1:
                return EnumC3518b.f32364c;
            case 2:
                return EnumC3518b.f32365d;
            case 3:
                return EnumC3518b.f32362a;
            case 4:
                return EnumC3518b.f32363b;
            case 5:
            case 6:
                return EnumC3518b.f32369h;
            case 7:
                return EnumC3518b.f32370i;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC3518b.f32367f;
            case 12:
            case 13:
            case 14:
                return EnumC3518b.f32366e;
            case 15:
            case 16:
                return EnumC3518b.f32368g;
            case 17:
                return EnumC3518b.j;
            default:
                throw new AssertionError();
        }
    }

    public final void a0(int i7) {
        int i9 = this.f32358l;
        int[] iArr = this.k;
        if (i9 == iArr.length) {
            int i10 = i9 * 2;
            this.k = Arrays.copyOf(iArr, i10);
            this.f32360n = Arrays.copyOf(this.f32360n, i10);
            this.f32359m = (String[]) Arrays.copyOf(this.f32359m, i10);
        }
        int[] iArr2 = this.k;
        int i11 = this.f32358l;
        this.f32358l = i11 + 1;
        iArr2[i11] = i7;
    }

    public final char b0() throws C3520d {
        int i7;
        if (this.f32351c == this.f32352d && !o(1)) {
            h0("Unterminated escape sequence");
            throw null;
        }
        int i9 = this.f32351c;
        int i10 = i9 + 1;
        this.f32351c = i10;
        char[] cArr = this.f32350b;
        char c5 = cArr[i9];
        if (c5 != '\n') {
            if (c5 != '\"') {
                if (c5 != '\'') {
                    if (c5 != '/' && c5 != '\\') {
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
                            h0("Invalid escape sequence");
                            throw null;
                        }
                        if (i9 + 5 > this.f32352d && !o(4)) {
                            h0("Unterminated escape sequence");
                            throw null;
                        }
                        int i11 = this.f32351c;
                        int i12 = i11 + 4;
                        int i13 = 0;
                        while (i11 < i12) {
                            char c8 = cArr[i11];
                            int i14 = i13 << 4;
                            if (c8 >= '0' && c8 <= '9') {
                                i7 = c8 - '0';
                            } else if (c8 >= 'a' && c8 <= 'f') {
                                i7 = c8 - 'W';
                            } else {
                                if (c8 < 'A' || c8 > 'F') {
                                    h0("Malformed Unicode escape \\u".concat(new String(cArr, this.f32351c, 4)));
                                    throw null;
                                }
                                i7 = c8 - '7';
                            }
                            i13 = i7 + i14;
                            i11++;
                        }
                        this.f32351c += 4;
                        return (char) i13;
                    }
                }
            }
            return c5;
        }
        if (this.f32361o == 3) {
            h0("Cannot escape a newline character in strict mode");
            throw null;
        }
        this.f32353e++;
        this.f32354f = i10;
        if (this.f32361o == 3) {
            h0("Invalid escaped character \"'\" in strict mode");
            throw null;
        }
        return c5;
    }

    public final void c0(int i7) {
        if (i7 == 0) {
            throw null;
        }
        this.f32361o = i7;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f32355g = 0;
        this.k[0] = 8;
        this.f32358l = 1;
        this.f32349a.close();
    }

    public void d() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL != 3) {
            throw i0("BEGIN_ARRAY");
        }
        a0(1);
        this.f32360n[this.f32358l - 1] = 0;
        this.f32355g = 0;
    }

    public final void d0(char c5) throws C3520d {
        do {
            int i7 = this.f32351c;
            int i9 = this.f32352d;
            while (i7 < i9) {
                int i10 = i7 + 1;
                char c8 = this.f32350b[i7];
                if (c8 == c5) {
                    this.f32351c = i10;
                    return;
                }
                if (c8 == '\\') {
                    this.f32351c = i10;
                    b0();
                    i7 = this.f32351c;
                    i9 = this.f32352d;
                } else {
                    if (c8 == '\n') {
                        this.f32353e++;
                        this.f32354f = i10;
                    }
                    i7 = i10;
                }
            }
            this.f32351c = i7;
        } while (o(1));
        h0("Unterminated string");
        throw null;
    }

    public final void e0() {
        char c5;
        do {
            if (this.f32351c >= this.f32352d && !o(1)) {
                return;
            }
            int i7 = this.f32351c;
            int i9 = i7 + 1;
            this.f32351c = i9;
            c5 = this.f32350b[i7];
            if (c5 == '\n') {
                this.f32353e++;
                this.f32354f = i9;
                return;
            }
        } while (c5 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        k();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f0() throws g7.C3520d {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f32351c
            int r2 = r1 + r0
            int r3 = r4.f32352d
            if (r2 >= r3) goto L51
            char[] r2 = r4.f32350b
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.k()
        L4b:
            int r1 = r4.f32351c
            int r1 = r1 + r0
            r4.f32351c = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f32351c = r1
            r0 = 1
            boolean r0 = r4.o(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.C3517a.f0():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void g0() throws C3520d {
        int i7 = 0;
        do {
            int iL = this.f32355g;
            if (iL == 0) {
                iL = l();
            }
            switch (iL) {
                case 1:
                    a0(3);
                    i7++;
                    this.f32355g = 0;
                    break;
                case 2:
                    if (i7 == 0) {
                        this.f32359m[this.f32358l - 1] = null;
                    }
                    this.f32358l--;
                    i7--;
                    this.f32355g = 0;
                    break;
                case 3:
                    a0(1);
                    i7++;
                    this.f32355g = 0;
                    break;
                case 4:
                    this.f32358l--;
                    i7--;
                    this.f32355g = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f32355g = 0;
                    break;
                case 8:
                    d0('\'');
                    this.f32355g = 0;
                    break;
                case 9:
                    d0('\"');
                    this.f32355g = 0;
                    break;
                case 10:
                    f0();
                    this.f32355g = 0;
                    break;
                case 12:
                    d0('\'');
                    if (i7 == 0) {
                        this.f32359m[this.f32358l - 1] = "<skipped>";
                    }
                    this.f32355g = 0;
                    break;
                case 13:
                    d0('\"');
                    if (i7 == 0) {
                        this.f32359m[this.f32358l - 1] = "<skipped>";
                    }
                    this.f32355g = 0;
                    break;
                case 14:
                    f0();
                    if (i7 == 0) {
                        this.f32359m[this.f32358l - 1] = "<skipped>";
                    }
                    this.f32355g = 0;
                    break;
                case 16:
                    this.f32351c += this.f32357i;
                    this.f32355g = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i7 > 0);
        int[] iArr = this.f32360n;
        int i9 = this.f32358l - 1;
        iArr[i9] = iArr[i9] + 1;
    }

    public void h() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL != 1) {
            throw i0("BEGIN_OBJECT");
        }
        a0(3);
        this.f32355g = 0;
    }

    public final void h0(String str) throws C3520d {
        StringBuilder sbB = AbstractC4428f.b(str);
        sbB.append(y());
        sbB.append("\nSee ");
        sbB.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("malformed-json"));
        throw new C3520d(sbB.toString());
    }

    public final IllegalStateException i0(String str) {
        String str2 = Z() == EnumC3518b.f32370i ? "adapter-not-null-safe" : "unexpected-json-structure";
        StringBuilder sbK = e.k("Expected ", str, " but was ");
        sbK.append(Z());
        sbK.append(y());
        sbK.append("\nSee ");
        sbK.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(str2));
        return new IllegalStateException(sbK.toString());
    }

    public final void k() throws C3520d {
        if (this.f32361o == 1) {
            return;
        }
        h0("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0219, code lost:
    
        if (w(r1) != false) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0184 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x027f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int l() {
        /*
            Method dump skipped, instruction units count: 823
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.C3517a.l():int");
    }

    public void m() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL != 4) {
            throw i0("END_ARRAY");
        }
        int i7 = this.f32358l;
        this.f32358l = i7 - 1;
        int[] iArr = this.f32360n;
        int i9 = i7 - 2;
        iArr[i9] = iArr[i9] + 1;
        this.f32355g = 0;
    }

    public void n() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        if (iL != 2) {
            throw i0("END_OBJECT");
        }
        int i7 = this.f32358l;
        int i9 = i7 - 1;
        this.f32358l = i9;
        this.f32359m[i9] = null;
        int[] iArr = this.f32360n;
        int i10 = i7 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f32355g = 0;
    }

    public final boolean o(int i7) throws IOException {
        int i9;
        int i10;
        int i11 = this.f32354f;
        int i12 = this.f32351c;
        this.f32354f = i11 - i12;
        int i13 = this.f32352d;
        char[] cArr = this.f32350b;
        if (i13 != i12) {
            int i14 = i13 - i12;
            this.f32352d = i14;
            System.arraycopy(cArr, i12, cArr, 0, i14);
        } else {
            this.f32352d = 0;
        }
        this.f32351c = 0;
        do {
            int i15 = this.f32352d;
            int i16 = this.f32349a.read(cArr, i15, cArr.length - i15);
            if (i16 == -1) {
                return false;
            }
            i9 = this.f32352d + i16;
            this.f32352d = i9;
            if (this.f32353e == 0 && (i10 = this.f32354f) == 0 && i9 > 0 && cArr[0] == 65279) {
                this.f32351c++;
                this.f32354f = i10 + 1;
                i7++;
            }
        } while (i9 < i7);
        return true;
    }

    public String p() {
        return q(false);
    }

    public final String q(boolean z3) {
        StringBuilder sb2 = new StringBuilder("$");
        int i7 = 0;
        while (true) {
            int i9 = this.f32358l;
            if (i7 >= i9) {
                return sb2.toString();
            }
            int i10 = this.k[i7];
            switch (i10) {
                case 1:
                case 2:
                    int i11 = this.f32360n[i7];
                    if (z3 && i11 > 0 && i7 == i9 - 1) {
                        i11--;
                    }
                    sb2.append('[');
                    sb2.append(i11);
                    sb2.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb2.append('.');
                    String str = this.f32359m[i7];
                    if (str != null) {
                        sb2.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(AbstractC3879d.k(i10, "Unknown scope value: "));
            }
            i7++;
        }
    }

    public String s() {
        return q(true);
    }

    public String toString() {
        return getClass().getSimpleName() + y();
    }

    public boolean u() {
        int iL = this.f32355g;
        if (iL == 0) {
            iL = l();
        }
        return (iL == 2 || iL == 4 || iL == 17) ? false : true;
    }

    public final boolean w(char c5) throws C3520d {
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
        k();
        return false;
    }

    final String y() {
        StringBuilder sbS = AbstractC3879d.s(" at line ", this.f32353e + 1, " column ", (this.f32351c - this.f32354f) + 1, " path ");
        sbS.append(p());
        return sbS.toString();
    }
}
