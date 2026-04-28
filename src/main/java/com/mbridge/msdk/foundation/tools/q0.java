package com.mbridge.msdk.foundation.tools;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f25958a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f25959b = new byte[128];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<Character, Character> f25960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static char[] f25961d;

    static {
        HashMap map = new HashMap();
        f25960c = map;
        map.put('A', 'v');
        f25960c.put('B', 'S');
        f25960c.put('C', 'o');
        f25960c.put('D', 'a');
        f25960c.put('E', 'j');
        f25960c.put('F', 'c');
        f25960c.put('G', '7');
        f25960c.put('H', 'd');
        f25960c.put('I', 'R');
        f25960c.put('J', 'z');
        f25960c.put('K', 'p');
        f25960c.put('L', 'W');
        f25960c.put('M', 'i');
        f25960c.put('N', 'f');
        f25960c.put('O', 'G');
        f25960c.put('P', 'y');
        f25960c.put('Q', 'N');
        f25960c.put('R', 'x');
        f25960c.put('S', 'Z');
        f25960c.put('T', 'n');
        f25960c.put('U', 'V');
        f25960c.put('V', '5');
        f25960c.put('W', 'k');
        f25960c.put('X', '+');
        f25960c.put('Y', 'D');
        f25960c.put('Z', 'H');
        f25960c.put('a', 'L');
        f25960c.put('b', 'Y');
        f25960c.put('c', 'h');
        f25960c.put('d', 'J');
        f25960c.put('e', '4');
        f25960c.put('f', '6');
        f25960c.put('g', 'l');
        f25960c.put('h', 't');
        f25960c.put('i', '0');
        f25960c.put('j', 'U');
        f25960c.put('k', '3');
        f25960c.put('l', 'Q');
        f25960c.put('m', 'r');
        f25960c.put('n', 'g');
        f25960c.put('o', 'E');
        f25960c.put('p', 'u');
        f25960c.put('q', 'q');
        f25960c.put('r', '8');
        f25960c.put('s', 's');
        f25960c.put('t', 'w');
        f25960c.put('u', '/');
        f25960c.put('v', 'X');
        f25960c.put('w', 'M');
        f25960c.put('x', 'e');
        f25960c.put('y', 'B');
        f25960c.put('z', 'A');
        f25960c.put('0', 'T');
        f25960c.put('1', '2');
        f25960c.put('2', 'F');
        f25960c.put('3', 'b');
        f25960c.put('4', '9');
        f25960c.put('5', 'P');
        f25960c.put('6', '1');
        f25960c.put('7', 'O');
        f25960c.put('8', 'I');
        f25960c.put('9', 'K');
        f25960c.put('+', 'm');
        f25960c.put('/', 'C');
        f25961d = new char[64];
        int i7 = 0;
        int i9 = 0;
        while (true) {
            char[] cArr = f25958a;
            if (i9 >= cArr.length) {
                break;
            }
            f25961d[i9] = f25960c.get(Character.valueOf(cArr[i9])).charValue();
            i9++;
        }
        int i10 = 0;
        while (true) {
            byte[] bArr = f25959b;
            if (i10 >= bArr.length) {
                break;
            }
            bArr[i10] = ByteCompanionObject.MAX_VALUE;
            i10++;
        }
        while (true) {
            char[] cArr2 = f25961d;
            if (i7 >= cArr2.length) {
                return;
            }
            f25959b[cArr2[i7]] = (byte) i7;
            i7++;
        }
    }

    private static int a(char[] cArr, byte[] bArr, int i7) {
        try {
            char c5 = cArr[3];
            char c8 = c5 == '=' ? (char) 2 : (char) 3;
            char c10 = cArr[2];
            if (c10 == '=') {
                c8 = 1;
            }
            byte[] bArr2 = f25959b;
            byte b8 = bArr2[cArr[0]];
            byte b10 = bArr2[cArr[1]];
            byte b11 = bArr2[c10];
            byte b12 = bArr2[c5];
            if (c8 == 1) {
                bArr[i7] = (byte) (((b10 >> 4) & 3) | ((b8 << 2) & 252));
                return 1;
            }
            if (c8 == 2) {
                bArr[i7] = (byte) ((3 & (b10 >> 4)) | ((b8 << 2) & 252));
                bArr[i7 + 1] = (byte) (((b10 << 4) & 240) | ((b11 >> 2) & 15));
                return 2;
            }
            if (c8 != 3) {
                throw new RuntimeException("Internal Error");
            }
            bArr[i7] = (byte) (((b8 << 2) & 252) | ((b10 >> 4) & 3));
            bArr[i7 + 1] = (byte) (((b10 << 4) & 240) | ((b11 >> 2) & 15));
            bArr[i7 + 2] = (byte) (((b11 << 6) & 192) | (b12 & 63));
            return 3;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String b(String str) {
        byte[] bArrA = a(str);
        if (bArrA == null || bArrA.length <= 0) {
            return null;
        }
        return new String(bArrA);
    }

    public static String c(String str) {
        return a(str.getBytes());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:2:0x0000, B:5:0x0009, B:7:0x0019, B:9:0x001d, B:13:0x002c, B:15:0x0032, B:17:0x0037, B:23:0x004c, B:19:0x003d, B:21:0x0044, B:10:0x0023, B:27:0x0055), top: B:31:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(java.lang.String r13) {
        /*
            int r0 = r13.length()     // Catch: java.lang.Exception -> L5b
            r1 = 259(0x103, float:3.63E-43)
            if (r0 >= r1) goto L9
            r1 = r0
        L9:
            char[] r1 = new char[r1]     // Catch: java.lang.Exception -> L5b
            int r2 = r0 >> 2
            int r2 = r2 * 3
            int r2 = r2 + 3
            byte[] r3 = new byte[r2]     // Catch: java.lang.Exception -> L5b
            r4 = 0
            r5 = r4
            r6 = r5
            r7 = r6
        L17:
            if (r5 >= r0) goto L52
            int r8 = r5 + 256
            if (r8 > r0) goto L23
            r13.getChars(r5, r8, r1, r7)     // Catch: java.lang.Exception -> L5b
            int r5 = r7 + 256
            goto L29
        L23:
            r13.getChars(r5, r0, r1, r7)     // Catch: java.lang.Exception -> L5b
            int r5 = r0 - r5
            int r5 = r5 + r7
        L29:
            r9 = r7
        L2a:
            if (r7 >= r5) goto L4f
            char r10 = r1[r7]     // Catch: java.lang.Exception -> L5b
            r11 = 61
            if (r10 == r11) goto L3d
            byte[] r11 = com.mbridge.msdk.foundation.tools.q0.f25959b     // Catch: java.lang.Exception -> L5b
            int r12 = r11.length     // Catch: java.lang.Exception -> L5b
            if (r10 >= r12) goto L4c
            r11 = r11[r10]     // Catch: java.lang.Exception -> L5b
            r12 = 127(0x7f, float:1.78E-43)
            if (r11 == r12) goto L4c
        L3d:
            int r11 = r9 + 1
            r1[r9] = r10     // Catch: java.lang.Exception -> L5b
            r9 = 4
            if (r11 != r9) goto L4b
            int r9 = a(r1, r3, r6)     // Catch: java.lang.Exception -> L5b
            int r6 = r6 + r9
            r9 = r4
            goto L4c
        L4b:
            r9 = r11
        L4c:
            int r7 = r7 + 1
            goto L2a
        L4f:
            r5 = r8
            r7 = r9
            goto L17
        L52:
            if (r6 != r2) goto L55
            return r3
        L55:
            byte[] r13 = new byte[r6]     // Catch: java.lang.Exception -> L5b
            java.lang.System.arraycopy(r3, r4, r13, r4, r6)     // Catch: java.lang.Exception -> L5b
            return r13
        L5b:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.q0.a(java.lang.String):byte[]");
    }

    public static String a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static String a(byte[] bArr, int i7, int i9) {
        if (i9 <= 0) {
            return "";
        }
        try {
            char[] cArr = new char[((i9 / 3) << 2) + 4];
            int i10 = 0;
            while (i9 >= 3) {
                int i11 = ((bArr[i7] & 255) << 16) + ((bArr[i7 + 1] & 255) << 8) + (bArr[i7 + 2] & 255);
                char[] cArr2 = f25961d;
                cArr[i10] = cArr2[i11 >> 18];
                cArr[i10 + 1] = cArr2[(i11 >> 12) & 63];
                int i12 = i10 + 3;
                cArr[i10 + 2] = cArr2[(i11 >> 6) & 63];
                i10 += 4;
                cArr[i12] = cArr2[i11 & 63];
                i7 += 3;
                i9 -= 3;
            }
            if (i9 == 1) {
                int i13 = bArr[i7] & 255;
                char[] cArr3 = f25961d;
                cArr[i10] = cArr3[i13 >> 2];
                cArr[i10 + 1] = cArr3[(i13 << 4) & 63];
                int i14 = i10 + 3;
                cArr[i10 + 2] = '=';
                i10 += 4;
                cArr[i14] = '=';
            } else if (i9 == 2) {
                int i15 = ((bArr[i7] & 255) << 8) + (bArr[i7 + 1] & 255);
                char[] cArr4 = f25961d;
                cArr[i10] = cArr4[i15 >> 10];
                cArr[i10 + 1] = cArr4[(i15 >> 4) & 63];
                int i16 = i10 + 3;
                cArr[i10 + 2] = cArr4[(i15 << 2) & 63];
                i10 += 4;
                cArr[i16] = '=';
            }
            return new String(cArr, 0, i10);
        } catch (Exception unused) {
            return null;
        }
    }
}
