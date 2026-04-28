package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f9859a;

    static {
        f9859a = (q0.f9850e && q0.f9849d && !AbstractC0726c.a()) ? new r0(1) : new r0(0);
    }

    public static int a(byte[] bArr, int i7, int i9) {
        byte b8 = bArr[i7 - 1];
        int i10 = i9 - i7;
        if (i10 == 0) {
            if (b8 > -12) {
                b8 = -1;
            }
            return b8;
        }
        if (i10 == 1) {
            return c(b8, bArr[i7]);
        }
        if (i10 == 2) {
            return d(b8, bArr[i7], bArr[i7 + 1]);
        }
        throw new AssertionError();
    }

    public static int b(String str) {
        int length = str.length();
        int i7 = 0;
        int i9 = 0;
        while (i9 < length && str.charAt(i9) < 128) {
            i9++;
        }
        int i10 = length;
        while (true) {
            if (i9 >= length) {
                break;
            }
            char cCharAt = str.charAt(i9);
            if (cCharAt < 2048) {
                i10 += (127 - cCharAt) >>> 31;
                i9++;
            } else {
                int length2 = str.length();
                while (i9 < length2) {
                    char cCharAt2 = str.charAt(i9);
                    if (cCharAt2 < 2048) {
                        i7 += (127 - cCharAt2) >>> 31;
                    } else {
                        i7 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i9) < 65536) {
                                throw new s0(i9, length2);
                            }
                            i9++;
                        }
                    }
                    i9++;
                }
                i10 += i7;
            }
        }
        if (i10 >= length) {
            return i10;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i10) + 4294967296L));
    }

    public static int c(int i7, int i9) {
        if (i7 > -12 || i9 > -65) {
            return -1;
        }
        return i7 ^ (i9 << 8);
    }

    public static int d(int i7, int i9, int i10) {
        if (i7 > -12 || i9 > -65 || i10 > -65) {
            return -1;
        }
        return (i7 ^ (i9 << 8)) ^ (i10 << 16);
    }
}
