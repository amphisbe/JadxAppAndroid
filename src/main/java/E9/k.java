package E9;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2403a = new a(new byte[]{0}, 1);

    public static int a(int i7, int i9, a aVar) {
        return (int) (((long) i7) - f(i7, i9, aVar));
    }

    public static double b(int i7, int i9, a aVar) {
        if (i9 == 4) {
            return Float.intBitsToFloat(aVar.a(i7));
        }
        if (i9 != 8) {
            return -1.0d;
        }
        return Double.longBitsToDouble(aVar.b(i7));
    }

    public static g c(a aVar) {
        int i7 = aVar.f2376b;
        byte[] bArr = aVar.f2375a;
        byte b8 = bArr[i7 - 1];
        int i9 = i7 - 2;
        return new g(aVar, i9 - b8, b8, bArr[i9] & 255);
    }

    public static boolean d(byte b8) {
        return b8 > -65;
    }

    public static long e(int i7, int i9, a aVar) {
        if (i9 == 1) {
            return aVar.f2375a[i7];
        }
        if (i9 == 2) {
            byte[] bArr = aVar.f2375a;
            return (short) ((bArr[i7] & 255) | (bArr[i7 + 1] << 8));
        }
        if (i9 == 4) {
            return aVar.a(i7);
        }
        if (i9 != 8) {
            return -1L;
        }
        return aVar.b(i7);
    }

    public static long f(int i7, int i9, a aVar) {
        if (i9 == 1) {
            return aVar.f2375a[i7] & 255;
        }
        if (i9 == 2) {
            byte[] bArr = aVar.f2375a;
            return ((short) ((bArr[i7] & 255) | (bArr[i7 + 1] << 8))) & 65535;
        }
        if (i9 == 4) {
            return ((long) aVar.a(i7)) & 4294967295L;
        }
        if (i9 != 8) {
            return -1L;
        }
        return aVar.b(i7);
    }
}
