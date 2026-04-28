package com.mbridge.msdk.thrid.okio;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class f implements Serializable, Comparable<f> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final char[] f28734d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f28735e = a(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f28736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int f28737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient String f28738c;

    public f(byte[] bArr) {
        this.f28736a = bArr;
    }

    public static f a(byte... bArr) {
        if (bArr != null) {
            return new f((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    private f b(String str) {
        try {
            return a(MessageDigest.getInstance(str).digest(this.f28736a));
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public static f c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        f fVar = new f(str.getBytes(u.f28778a));
        fVar.f28738c = str;
        return fVar;
    }

    public f d() {
        return b("SHA-256");
    }

    public int e() {
        return this.f28736a.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            int iE = fVar.e();
            byte[] bArr = this.f28736a;
            if (iE == bArr.length && fVar.a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public f f() {
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f28736a;
            if (i7 >= bArr.length) {
                return this;
            }
            byte b8 = bArr[i7];
            if (b8 >= 65 && b8 <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i7] = (byte) (b8 + 32);
                for (int i9 = i7 + 1; i9 < bArr2.length; i9++) {
                    byte b10 = bArr2[i9];
                    if (b10 >= 65 && b10 <= 90) {
                        bArr2[i9] = (byte) (b10 + 32);
                    }
                }
                return new f(bArr2);
            }
            i7++;
        }
    }

    public byte[] g() {
        return (byte[]) this.f28736a.clone();
    }

    public String h() {
        String str = this.f28738c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f28736a, u.f28778a);
        this.f28738c = str2;
        return str2;
    }

    public int hashCode() {
        int i7 = this.f28737b;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = Arrays.hashCode(this.f28736a);
        this.f28737b = iHashCode;
        return iHashCode;
    }

    public String toString() {
        if (this.f28736a.length == 0) {
            return "[size=0]";
        }
        String strH = h();
        int iA = a(strH, 64);
        if (iA != -1) {
            String strReplace = strH.substring(0, iA).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (iA >= strH.length()) {
                return AbstractC4549a.g("[text=", strReplace, "]");
            }
            return "[size=" + this.f28736a.length + " text=" + strReplace + "…]";
        }
        if (this.f28736a.length <= 64) {
            return "[hex=" + b() + "]";
        }
        return "[size=" + this.f28736a.length + " hex=" + a(0, 64).b() + "…]";
    }

    public String a() {
        return b.a(this.f28736a);
    }

    public String b() {
        byte[] bArr = this.f28736a;
        char[] cArr = new char[bArr.length * 2];
        int i7 = 0;
        for (byte b8 : bArr) {
            int i9 = i7 + 1;
            char[] cArr2 = f28734d;
            cArr[i7] = cArr2[(b8 >> 4) & 15];
            i7 += 2;
            cArr[i9] = cArr2[b8 & 15];
        }
        return new String(cArr);
    }

    public static f a(String str) {
        if (str != null) {
            if (str.length() % 2 == 0) {
                int length = str.length() / 2;
                byte[] bArr = new byte[length];
                for (int i7 = 0; i7 < length; i7++) {
                    int i9 = i7 * 2;
                    bArr[i7] = (byte) ((a(str.charAt(i9)) << 4) + a(str.charAt(i9 + 1)));
                }
                return a(bArr);
            }
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
        throw new IllegalArgumentException("hex == null");
    }

    public f c() {
        return b(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    public final boolean b(f fVar) {
        return a(0, fVar, 0, fVar.e());
    }

    private static int a(char c5) {
        if (c5 >= '0' && c5 <= '9') {
            return c5 - '0';
        }
        if (c5 >= 'a' && c5 <= 'f') {
            return c5 - 'W';
        }
        if (c5 >= 'A' && c5 <= 'F') {
            return c5 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c5);
    }

    public f a(int i7, int i9) {
        if (i7 >= 0) {
            byte[] bArr = this.f28736a;
            if (i9 > bArr.length) {
                throw new IllegalArgumentException(AbstractC3879d.p(new StringBuilder("endIndex > length("), this.f28736a.length, ")"));
            }
            int i10 = i9 - i7;
            if (i10 >= 0) {
                if (i7 == 0 && i9 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, i7, bArr2, 0, i10);
                return new f(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte a(int i7) {
        return this.f28736a[i7];
    }

    public void a(c cVar) {
        byte[] bArr = this.f28736a;
        cVar.write(bArr, 0, bArr.length);
    }

    public boolean a(int i7, f fVar, int i9, int i10) {
        return fVar.a(i9, this.f28736a, i7, i10);
    }

    public boolean a(int i7, byte[] bArr, int i9, int i10) {
        if (i7 >= 0) {
            byte[] bArr2 = this.f28736a;
            if (i7 <= bArr2.length - i10 && i9 >= 0 && i9 <= bArr.length - i10 && u.a(bArr2, i7, bArr, i9, i10)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        int iE = e();
        int iE2 = fVar.e();
        int iMin = Math.min(iE, iE2);
        for (int i7 = 0; i7 < iMin; i7++) {
            int iA = a(i7) & 255;
            int iA2 = fVar.a(i7) & 255;
            if (iA != iA2) {
                return iA < iA2 ? -1 : 1;
            }
        }
        if (iE == iE2) {
            return 0;
        }
        return iE < iE2 ? -1 : 1;
    }

    public static int a(String str, int i7) {
        int length = str.length();
        int iCharCount = 0;
        int i9 = 0;
        while (iCharCount < length) {
            if (i9 == i7) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i9++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }
}
