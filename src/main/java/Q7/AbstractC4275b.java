package q7;

import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: renamed from: q7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4275b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f36390c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f36388a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f36389b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f36391d = new byte[128];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f36392e = StandardCharsets.ISO_8859_1;

    static {
        int i7 = 0;
        byte[] bArr = new byte[128];
        f36390c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i9 = 0;
        while (true) {
            byte[] bArr2 = f36388a;
            if (i9 >= bArr2.length) {
                break;
            }
            byte b8 = bArr2[i9];
            if (b8 > 0) {
                f36390c[b8] = (byte) i9;
            }
            i9++;
        }
        Arrays.fill(f36391d, (byte) -1);
        while (true) {
            byte[] bArr3 = f36389b;
            if (i7 >= bArr3.length) {
                return;
            }
            byte b10 = bArr3[i7];
            if (b10 > 0) {
                f36391d[b10] = (byte) i7;
            }
            i7++;
        }
    }

    public static void a(byte[] bArr, int i7, int i9, StringBuilder sb2) {
        if (i7 == 1 && i9 == 0) {
            sb2.append((char) 913);
        } else if (i7 % 6 == 0) {
            sb2.append((char) 924);
        } else {
            sb2.append((char) 901);
        }
        int i10 = 0;
        if (i7 >= 6) {
            char[] cArr = new char[5];
            int i11 = 0;
            while (i7 - i11 >= 6) {
                long j = 0;
                for (int i12 = 0; i12 < 6; i12++) {
                    j = (j << 8) + ((long) (bArr[i11 + i12] & 255));
                }
                for (int i13 = 0; i13 < 5; i13++) {
                    cArr[i13] = (char) (j % 900);
                    j /= 900;
                }
                for (int i14 = 4; i14 >= 0; i14--) {
                    sb2.append(cArr[i14]);
                }
                i11 += 6;
            }
            i10 = i11;
        }
        while (i10 < i7) {
            sb2.append((char) (bArr[i10] & 255));
            i10++;
        }
    }

    public static void b(int i7, int i9, String str, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder((i9 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i10 = 0;
        while (i10 < i9) {
            sb3.setLength(0);
            int iMin = Math.min(44, i9 - i10);
            StringBuilder sb4 = new StringBuilder("1");
            int i11 = i7 + i10;
            sb4.append(str.substring(i11, i11 + iMin));
            BigInteger bigInteger = new BigInteger(sb4.toString());
            do {
                sb3.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb3.length() - 1; length >= 0; length--) {
                sb2.append(sb3.charAt(length));
            }
            i10 += iMin;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4 A[EDGE_INSN: B:76:0x00e4->B:57:0x00e4 BREAK  A[LOOP:0: B:3:0x000e->B:93:0x000e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x000e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int c(java.lang.String r17, int r18, int r19, java.lang.StringBuilder r20, int r21) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q7.AbstractC4275b.c(java.lang.String, int, int, java.lang.StringBuilder, int):int");
    }

    public static boolean d(char c5) {
        if (c5 != ' ') {
            return c5 >= 'a' && c5 <= 'z';
        }
        return true;
    }

    public static boolean e(char c5) {
        if (c5 != ' ') {
            return c5 >= 'A' && c5 <= 'Z';
        }
        return true;
    }
}
