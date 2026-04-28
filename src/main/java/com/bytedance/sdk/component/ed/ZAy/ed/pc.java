package com.bytedance.sdk.component.ed.ZAy.ed;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class pc implements Serializable, Comparable<pc> {
    transient String HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    final byte[] f18242pc;
    transient int ys;
    static final char[] ZAy = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset ed = Charset.forName("UTF-8");
    public static final pc JXf = ZAy(new byte[0]);

    public pc(byte[] bArr) {
        this.f18242pc = bArr;
    }

    public static pc ZAy(byte... bArr) {
        if (bArr != null) {
            return new pc((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public int JXf() {
        return this.f18242pc.length;
    }

    public String ed() {
        byte[] bArr = this.f18242pc;
        char[] cArr = new char[bArr.length * 2];
        int i7 = 0;
        for (byte b8 : bArr) {
            int i9 = i7 + 1;
            char[] cArr2 = ZAy;
            cArr[i7] = cArr2[(b8 >> 4) & 15];
            i7 += 2;
            cArr[i9] = cArr2[b8 & 15];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pc) {
            pc pcVar = (pc) obj;
            int iJXf = pcVar.JXf();
            byte[] bArr = this.f18242pc;
            if (iJXf == bArr.length && pcVar.ZAy(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i7 = this.ys;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = Arrays.hashCode(this.f18242pc);
        this.ys = iHashCode;
        return iHashCode;
    }

    public byte[] pc() {
        return (byte[]) this.f18242pc.clone();
    }

    public String toString() {
        if (this.f18242pc.length == 0) {
            return "[size=0]";
        }
        String strZAy = ZAy();
        int iZAy = ZAy(strZAy, 64);
        if (iZAy != -1) {
            String strReplace = strZAy.substring(0, iZAy).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (iZAy >= strZAy.length()) {
                return AbstractC4549a.g("[text=", strReplace, "]");
            }
            return "[size=" + this.f18242pc.length + " text=" + strReplace + "…]";
        }
        if (this.f18242pc.length <= 64) {
            return "[hex=" + ed() + "]";
        }
        return "[size=" + this.f18242pc.length + " hex=" + ZAy(0, 64).ed() + "…]";
    }

    public String ZAy() {
        String str = this.HFI;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f18242pc, ed);
        this.HFI = str2;
        return str2;
    }

    public pc ZAy(int i7, int i9) {
        if (i7 >= 0) {
            byte[] bArr = this.f18242pc;
            if (i9 > bArr.length) {
                throw new IllegalArgumentException(AbstractC3879d.p(new StringBuilder("endIndex > length("), this.f18242pc.length, ")"));
            }
            int i10 = i9 - i7;
            if (i10 >= 0) {
                if (i7 == 0 && i9 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, i7, bArr2, 0, i10);
                return new pc(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte ZAy(int i7) {
        return this.f18242pc[i7];
    }

    public boolean ZAy(int i7, pc pcVar, int i9, int i10) {
        return pcVar.ZAy(i9, this.f18242pc, i7, i10);
    }

    public boolean ZAy(int i7, byte[] bArr, int i9, int i10) {
        if (i7 < 0) {
            return false;
        }
        byte[] bArr2 = this.f18242pc;
        return i7 <= bArr2.length - i10 && i9 >= 0 && i9 <= bArr.length - i10 && JEb.ZAy(bArr2, i7, bArr, i9, i10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public int compareTo(pc pcVar) {
        int iJXf = JXf();
        int iJXf2 = pcVar.JXf();
        int iMin = Math.min(iJXf, iJXf2);
        for (int i7 = 0; i7 < iMin; i7++) {
            int iZAy = ZAy(i7) & 255;
            int iZAy2 = pcVar.ZAy(i7) & 255;
            if (iZAy != iZAy2) {
                return iZAy < iZAy2 ? -1 : 1;
            }
        }
        if (iJXf == iJXf2) {
            return 0;
        }
        return iJXf < iJXf2 ? -1 : 1;
    }

    public static int ZAy(String str, int i7) {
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
