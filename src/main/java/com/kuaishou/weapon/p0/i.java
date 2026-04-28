package com.kuaishou.weapon.p0;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    public static byte a(byte b8, byte b10) {
        return (byte) (((char) Byte.decode("0x".concat(new String(new byte[]{b10}))).byteValue()) ^ ((char) (((char) Byte.decode("0x".concat(new String(new byte[]{b8}))).byteValue()) << 4)));
    }

    public static String b(String str) {
        String strM = "";
        for (int i7 = 0; i7 < str.length(); i7++) {
            String hexString = Integer.toHexString(str.charAt(i7) & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            strM = AbstractC3879d.m(strM, hexString);
        }
        return strM;
    }

    public static byte[] c(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        byte[] bytes = str.getBytes();
        for (int i7 = 0; i7 < length; i7++) {
            int i9 = i7 * 2;
            bArr[i7] = a(bytes[i9], bytes[i9 + 1]);
        }
        return bArr;
    }

    public static String a(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return new String(c(c(str), str2));
    }

    public static byte[] c(byte[] bArr, String str) {
        byte[] bArrA = a(str);
        byte[] bArr2 = new byte[bArr.length];
        int i7 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            i7 = (i7 + 1) & 255;
            byte b8 = bArrA[i7];
            i9 = ((b8 & 255) + i9) & 255;
            bArrA[i7] = bArrA[i9];
            bArrA[i9] = b8;
            bArr2[i10] = (byte) (bArrA[((bArrA[i7] & 255) + (b8 & 255)) & 255] ^ bArr[i10]);
        }
        return bArr2;
    }

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b8 : bArr) {
            stringBuffer.append((char) b8);
        }
        return stringBuffer.toString();
    }

    public static byte[] a(String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[256];
        for (int i7 = 0; i7 < 256; i7++) {
            bArr[i7] = (byte) i7;
        }
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        int length = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = bytes[length] & 255;
            byte b8 = bArr[i10];
            i9 = (i11 + (b8 & 255) + i9) & 255;
            bArr[i10] = bArr[i9];
            bArr[i9] = b8;
            length = (length + 1) % bytes.length;
        }
        return bArr;
    }

    public static byte[] a(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            return null;
        }
        return c(bArr, str);
    }

    public static byte[] b(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return c(str.getBytes(), str2);
    }

    public static byte[] b(byte[] bArr, String str) {
        if (bArr == null || str == null) {
            return null;
        }
        return c(bArr, str);
    }
}
