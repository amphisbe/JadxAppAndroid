package E9;

import androidx.exifinterface.media.ExifInterface;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f2411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2412b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f2413c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f2414d = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f2416f = new l(this, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2415e = 3;

    public n(a aVar) {
        this.f2411a = aVar;
    }

    public static int m(long j) {
        if (j <= 255) {
            return 0;
        }
        if (j <= ExifInterface.COLOR_SPACE_UNCALIBRATED) {
            return 1;
        }
        return j <= (((long) (-1)) & 4294967295L) ? 2 : 3;
    }

    public final int a(int i7) {
        int i9 = 1 << i7;
        a aVar = this.f2411a;
        int i10 = (i9 - 1) & ((~aVar.f2376b) + 1);
        while (true) {
            int i11 = i10 - 1;
            if (i10 == 0) {
                return i9;
            }
            aVar.d((byte) 0);
            i10 = i11;
        }
    }

    public final m b(int i7, int i9, int i10, m mVar) {
        int i11;
        ArrayList arrayList;
        long j = i10;
        int iMax = Math.max(0, m(j));
        a aVar = this.f2411a;
        if (mVar != null) {
            iMax = Math.max(iMax, m.a(mVar.f2406a, mVar.f2407b, aVar.f2376b, mVar.f2409d, 0));
            i11 = 3;
        } else {
            i11 = 1;
        }
        int iMax2 = iMax;
        int i12 = i9;
        while (true) {
            arrayList = this.f2412b;
            if (i12 >= arrayList.size()) {
                break;
            }
            m mVar2 = (m) arrayList.get(i12);
            iMax2 = Math.max(iMax2, m.a(mVar2.f2406a, mVar2.f2407b, aVar.f2376b, mVar2.f2409d, i12 + i11));
            i12++;
            i11 = i11;
        }
        int iA = a(iMax2);
        if (mVar != null) {
            p(iA, (int) (((long) aVar.f2376b) - mVar.f2409d));
            p(iA, 1 << mVar.f2407b);
        }
        p(iA, j);
        int i13 = aVar.f2376b;
        for (int i14 = i9; i14 < arrayList.size(); i14++) {
            n((m) arrayList.get(i14), iA);
        }
        for (int i15 = i9; i15 < arrayList.size(); i15++) {
            m mVar3 = (m) arrayList.get(i15);
            int i16 = mVar3.f2406a;
            boolean z3 = i16 <= 3 || i16 == 26;
            int iMax3 = mVar3.f2407b;
            if (z3) {
                iMax3 = Math.max(iMax3, iMax2);
            }
            aVar.d((byte) (iMax3 | (i16 << 2)));
        }
        return new m(i7, mVar != null ? 9 : 10, iMax2, i13);
    }

    public final void c(int i7, String str) {
        a aVar;
        int iK = k(str);
        ArrayList arrayList = this.f2412b;
        Collections.sort(arrayList.subList(i7, arrayList.size()), this.f2416f);
        long size = arrayList.size() - i7;
        int iMax = Math.max(0, m(size));
        int i9 = i7;
        while (true) {
            int size2 = arrayList.size();
            aVar = this.f2411a;
            if (i9 >= size2) {
                break;
            }
            long j = ((m) arrayList.get(i9)).f2410e;
            i9++;
            iMax = Math.max(iMax, m.a(4, 0, aVar.f2376b, j, i9));
        }
        int iA = a(iMax);
        p(iA, size);
        int i10 = aVar.f2376b;
        for (int i11 = i7; i11 < arrayList.size(); i11++) {
            int i12 = ((m) arrayList.get(i11)).f2410e;
            p(iA, (int) (((long) aVar.f2376b) - ((long) ((m) arrayList.get(i11)).f2410e)));
        }
        m mVarB = b(iK, i7, arrayList.size() - i7, new m(-1, 4 - (-10), iMax, i10));
        while (arrayList.size() > i7) {
            arrayList.remove(arrayList.size() - 1);
        }
        arrayList.add(mVarB);
    }

    public final ByteBuffer d() {
        ArrayList arrayList = this.f2412b;
        m mVar = (m) arrayList.get(0);
        a aVar = this.f2411a;
        int iA = a(m.a(mVar.f2406a, mVar.f2407b, aVar.f2376b, mVar.f2409d, 0));
        n((m) arrayList.get(0), iA);
        m mVar2 = (m) arrayList.get(0);
        int i7 = mVar2.f2406a;
        boolean z3 = i7 <= 3 || i7 == 26;
        int iMax = mVar2.f2407b;
        if (z3) {
            iMax = Math.max(iMax, 0);
        }
        aVar.d((byte) (iMax | (i7 << 2)));
        aVar.d((byte) iA);
        return ByteBuffer.wrap(aVar.f2375a, 0, aVar.f2376b);
    }

    public final int e(String str, byte[] bArr) {
        m mVarO = o(bArr, k(str), 25, false);
        this.f2412b.add(mVarO);
        return (int) mVarO.f2409d;
    }

    public final void f(String str, boolean z3) {
        this.f2412b.add(new m(k(str), 26, 0, z3 ? 1L : 0L));
    }

    public final void g(String str, double d9) {
        this.f2412b.add(new m(k(str), 3, d9));
    }

    public final void h(String str, float f5) {
        this.f2412b.add(new m(k(str), 2, f5));
    }

    public final void i(int i7) {
        j(i7, null);
    }

    public final void j(long j, String str) {
        int iK = k(str);
        ArrayList arrayList = this.f2412b;
        if (-128 <= j && j <= 127) {
            arrayList.add(new m(iK, 1, 0, (int) j));
            return;
        }
        if (-32768 <= j && j <= 32767) {
            arrayList.add(new m(iK, 1, 1, (int) j));
        } else if (-2147483648L > j || j > 2147483647L) {
            arrayList.add(new m(iK, 1, 3, j));
        } else {
            arrayList.add(new m(iK, 1, 2, (int) j));
        }
    }

    public final int k(String str) {
        if (str == null) {
            return -1;
        }
        a aVar = this.f2411a;
        int i7 = aVar.f2376b;
        int i9 = this.f2415e & 1;
        HashMap map = this.f2413c;
        if (i9 == 0) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            aVar.e(bytes.length, bytes);
            aVar.d((byte) 0);
            map.put(str, Integer.valueOf(i7));
            return i7;
        }
        Integer num = (Integer) map.get(str);
        if (num != null) {
            return num.intValue();
        }
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        aVar.e(bytes2.length, bytes2);
        aVar.d((byte) 0);
        map.put(str, Integer.valueOf(i7));
        return i7;
    }

    public final int l(String str, String str2) {
        int iK = k(str);
        int i7 = this.f2415e & 2;
        ArrayList arrayList = this.f2412b;
        if (i7 == 0) {
            m mVarO = o(str2.getBytes(StandardCharsets.UTF_8), iK, 5, true);
            arrayList.add(mVarO);
            return (int) mVarO.f2409d;
        }
        HashMap map = this.f2414d;
        Integer num = (Integer) map.get(str2);
        if (num != null) {
            arrayList.add(new m(iK, 5, m(str2.length()), num.intValue()));
            return num.intValue();
        }
        m mVarO2 = o(str2.getBytes(StandardCharsets.UTF_8), iK, 5, true);
        int i9 = (int) mVarO2.f2409d;
        map.put(str2, Integer.valueOf(i9));
        arrayList.add(mVarO2);
        return i9;
    }

    public final void n(m mVar, int i7) {
        int i9 = mVar.f2406a;
        long j = mVar.f2409d;
        if (i9 != 0 && i9 != 1 && i9 != 2) {
            a aVar = this.f2411a;
            if (i9 == 3) {
                double d9 = mVar.f2408c;
                if (i7 == 4) {
                    int i10 = aVar.f2376b;
                    aVar.f(i10 + 4);
                    int iFloatToRawIntBits = Float.floatToRawIntBits((float) d9);
                    byte[] bArr = aVar.f2375a;
                    bArr[i10] = (byte) (iFloatToRawIntBits & 255);
                    bArr[i10 + 1] = (byte) ((iFloatToRawIntBits >> 8) & 255);
                    bArr[i10 + 2] = (byte) ((iFloatToRawIntBits >> 16) & 255);
                    bArr[i10 + 3] = (byte) ((iFloatToRawIntBits >> 24) & 255);
                    aVar.f2376b += 4;
                    return;
                }
                if (i7 == 8) {
                    int i11 = aVar.f2376b;
                    aVar.f(i11 + 8);
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(d9);
                    int i12 = (int) jDoubleToRawLongBits;
                    byte[] bArr2 = aVar.f2375a;
                    bArr2[i11] = (byte) (i12 & 255);
                    bArr2[i11 + 1] = (byte) ((i12 >> 8) & 255);
                    bArr2[i11 + 2] = (byte) ((i12 >> 16) & 255);
                    bArr2[i11 + 3] = (byte) ((i12 >> 24) & 255);
                    int i13 = (int) (jDoubleToRawLongBits >> 32);
                    bArr2[i11 + 4] = (byte) (i13 & 255);
                    bArr2[i11 + 5] = (byte) ((i13 >> 8) & 255);
                    bArr2[i11 + 6] = (byte) ((i13 >> 16) & 255);
                    bArr2[i11 + 7] = (byte) ((i13 >> 24) & 255);
                    aVar.f2376b += 8;
                    return;
                }
                return;
            }
            if (i9 != 26) {
                p(i7, (int) (((long) aVar.f2376b) - j));
                return;
            }
        }
        p(i7, j);
    }

    public final m o(byte[] bArr, int i7, int i9, boolean z3) {
        int iM = m(bArr.length);
        p(a(iM), bArr.length);
        a aVar = this.f2411a;
        int i10 = aVar.f2376b;
        aVar.e(bArr.length, bArr);
        if (z3) {
            aVar.d((byte) 0);
        }
        return new m(i7, i9, iM, i10);
    }

    public final void p(int i7, long j) {
        a aVar = this.f2411a;
        if (i7 == 1) {
            aVar.d((byte) j);
            return;
        }
        if (i7 == 2) {
            short s3 = (short) j;
            int i9 = aVar.f2376b;
            aVar.f(i9 + 2);
            byte[] bArr = aVar.f2375a;
            bArr[i9] = (byte) (s3 & 255);
            bArr[i9 + 1] = (byte) ((s3 >> 8) & 255);
            aVar.f2376b += 2;
            return;
        }
        if (i7 == 4) {
            int i10 = (int) j;
            int i11 = aVar.f2376b;
            aVar.f(i11 + 4);
            byte[] bArr2 = aVar.f2375a;
            bArr2[i11] = (byte) (i10 & 255);
            bArr2[i11 + 1] = (byte) ((i10 >> 8) & 255);
            bArr2[i11 + 2] = (byte) ((i10 >> 16) & 255);
            bArr2[i11 + 3] = (byte) ((i10 >> 24) & 255);
            aVar.f2376b += 4;
            return;
        }
        if (i7 != 8) {
            return;
        }
        int i12 = aVar.f2376b;
        aVar.f(i12 + 8);
        int i13 = (int) j;
        byte[] bArr3 = aVar.f2375a;
        bArr3[i12] = (byte) (i13 & 255);
        bArr3[i12 + 1] = (byte) ((i13 >> 8) & 255);
        bArr3[i12 + 2] = (byte) ((i13 >> 16) & 255);
        bArr3[i12 + 3] = (byte) ((i13 >> 24) & 255);
        int i14 = (int) (j >> 32);
        bArr3[i12 + 4] = (byte) (i14 & 255);
        bArr3[i12 + 5] = (byte) ((i14 >> 8) & 255);
        bArr3[i12 + 6] = (byte) ((i14 >> 16) & 255);
        bArr3[i12 + 7] = (byte) ((i14 >> 24) & 255);
        aVar.f2376b += 8;
    }
}
