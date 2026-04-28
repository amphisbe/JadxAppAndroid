package Ja;

/* JADX INFO: loaded from: classes4.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f4503a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C f4504b = new C();

    public static int a(int i7, int i9) {
        if (i7 > -12 || i9 > -65) {
            return -1;
        }
        return i7 ^ (i9 << 8);
    }

    public static int b(byte[] bArr, int i7, int i9) {
        byte b8 = bArr[i7 - 1];
        int i10 = i9 - i7;
        if (i10 == 0) {
            if (b8 > -12) {
                return -1;
            }
            return b8;
        }
        if (i10 == 1) {
            return a(b8, bArr[i7]);
        }
        if (i10 != 2) {
            throw new AssertionError();
        }
        byte b10 = bArr[i7];
        byte b11 = bArr[i7 + 1];
        if (b8 > -12 || b10 > -65 || b11 > -65) {
            return -1;
        }
        return ((b10 << 8) ^ b8) ^ (b11 << 16);
    }

    public static int c(byte[] bArr, int i7, int i9) {
        while (i7 < i9 && bArr[i7] >= 0) {
            i7++;
        }
        if (i7 >= i9) {
            return 0;
        }
        while (i7 < i9) {
            int i10 = i7 + 1;
            byte b8 = bArr[i7];
            if (b8 < 0) {
                if (b8 < -32) {
                    if (i10 >= i9) {
                        return b8;
                    }
                    if (b8 >= -62) {
                        i7 += 2;
                        if (bArr[i10] > -65) {
                        }
                    }
                    return -1;
                }
                if (b8 < -16) {
                    if (i10 >= i9 - 1) {
                        return b(bArr, i10, i9);
                    }
                    int i11 = i7 + 2;
                    byte b10 = bArr[i10];
                    if (b10 <= -65 && ((b8 != -32 || b10 >= -96) && (b8 != -19 || b10 < -96))) {
                        i7 += 3;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (i10 >= i9 - 2) {
                    return b(bArr, i10, i9);
                }
                int i12 = i7 + 2;
                byte b11 = bArr[i10];
                if (b11 <= -65) {
                    if ((((b11 + 112) + (b8 << 28)) >> 30) == 0) {
                        int i13 = i7 + 3;
                        if (bArr[i12] <= -65) {
                            i7 += 4;
                            if (bArr[i13] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i7 = i10;
        }
        return 0;
    }
}
