package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.utils.StringUtils;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f14102a = {-83, -98, -53, -112, -29, -118, 55, 117, 59, 8, -12, -15, 73, 110, -67, 57, 117, 4, -26, 97, 66, -12, 125, 91, -119, -103, -30, 114, 123, 54, 51, -77};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f14103b;

    public enum a {
        NONE(-1),
        DEFAULT(0),
        V2(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14108a;

        a(int i7) {
            this.f14108a = i7;
        }

        public int b() {
            return this.f14108a;
        }

        public static a a(int i7) {
            return i7 == 0 ? DEFAULT : i7 == 1 ? V2 : DEFAULT;
        }
    }

    static {
        byte[] bArr = new byte[32];
        f14103b = bArr;
        System.arraycopy(new byte[]{18, 12, 28, 20, 17, 23, 26, 9, 21, 3, 14, 29, 4, 0, 2, 7, 10, 29, 6, 20, 1}, 0, bArr, 0, 21);
    }

    public static byte[] a(String str, long j, a aVar, String str2, com.applovin.impl.sdk.k kVar) {
        if (str2 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str2.length() >= 86) {
            return TextUtils.isEmpty(str) ? new byte[0] : a.NONE == aVar ? str.getBytes() : a.V2 == aVar ? a(str, j, false, str2, kVar) : a(str, j, str2, kVar);
        }
        throw new IllegalArgumentException("SDK key is too short");
    }

    public static String b(String str, long j, a aVar, String str2, com.applovin.impl.sdk.k kVar) {
        if (str2 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str2.length() < 86) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (TextUtils.isEmpty(str) || a.NONE == aVar) {
            return str;
        }
        byte[] bArrA = a.V2 == aVar ? a(str, j, true, str2, kVar) : a(str, j, str2, kVar);
        if (bArrA != null) {
            return new String(bArrA);
        }
        return null;
    }

    private static int c(byte[] bArr, String str, com.applovin.impl.sdk.k kVar) {
        int iA;
        int i7;
        if (bArr == null || bArr.length == 0 || TextUtils.isEmpty(str) || (iA = a(bArr, (byte) 58)) < 0) {
            return 0;
        }
        byte[] bytes = a(f14103b, kVar).getBytes();
        int i9 = iA + 1;
        int length = bytes.length + i9;
        if (bArr.length <= length || bArr[length] != 58 || bArr.length <= (i7 = length + 55) || bArr[i7] != 58 || !Arrays.equals(Arrays.copyOfRange(bArr, i9, bytes.length + i9), bytes)) {
            return 0;
        }
        int i10 = length + 56;
        if (length + 64 > bArr.length) {
            return 0;
        }
        return i10;
    }

    private static byte[] a(String str, long j, String str2, com.applovin.impl.sdk.k kVar) {
        char c5 = ' ';
        try {
            String strSubstring = str2.substring(32);
            String strSubstring2 = str2.substring(0, 32);
            byte[] bytes = str.getBytes("UTF-8");
            byte[] bArrA = a(strSubstring2, f14102a, kVar);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(((byte) (j & 255)) ^ bArrA[0]);
            byteArrayOutputStream.write(((byte) ((j >> 8) & 255)) ^ bArrA[1]);
            byteArrayOutputStream.write(((byte) ((j >> 16) & 255)) ^ bArrA[2]);
            byteArrayOutputStream.write(((byte) ((j >> 24) & 255)) ^ bArrA[3]);
            byteArrayOutputStream.write(((byte) ((j >> 32) & 255)) ^ bArrA[4]);
            byteArrayOutputStream.write(((byte) ((j >> 40) & 255)) ^ bArrA[5]);
            byteArrayOutputStream.write(((byte) ((j >> 48) & 255)) ^ bArrA[6]);
            byteArrayOutputStream.write(((byte) ((j >> 56) & 255)) ^ bArrA[7]);
            int i7 = 0;
            while (i7 < bytes.length) {
                long j9 = j + ((long) i7);
                long j10 = (j9 ^ (j9 >> 33)) * (-4417276706812531889L);
                long j11 = (j10 ^ (j10 >> 29)) * (-8796714831421723037L);
                long j12 = j11 ^ (j11 >> c5);
                String str3 = strSubstring;
                byteArrayOutputStream.write((byte) (((long) ((i7 >= bytes.length ? (byte) 0 : bytes[i7]) ^ bArrA[i7 % bArrA.length])) ^ (j12 & 255)));
                byteArrayOutputStream.write((byte) (((long) (bArrA[r4 % bArrA.length] ^ (i7 + 1 >= bytes.length ? (byte) 0 : bytes[r4]))) ^ ((j12 >> 8) & 255)));
                byteArrayOutputStream.write((byte) (((long) (bArrA[r4 % bArrA.length] ^ (i7 + 2 >= bytes.length ? (byte) 0 : bytes[r4]))) ^ ((j12 >> 16) & 255)));
                byteArrayOutputStream.write((byte) (((long) (bArrA[r4 % bArrA.length] ^ (i7 + 3 >= bytes.length ? (byte) 0 : bytes[r4]))) ^ ((j12 >> 24) & 255)));
                byteArrayOutputStream.write((byte) (((long) (bArrA[r4 % bArrA.length] ^ (i7 + 4 >= bytes.length ? (byte) 0 : bytes[r4]))) ^ ((j12 >> 32) & 255)));
                byteArrayOutputStream.write((byte) (((long) (bArrA[r4 % bArrA.length] ^ (i7 + 5 >= bytes.length ? (byte) 0 : bytes[r4]))) ^ ((j12 >> 40) & 255)));
                byteArrayOutputStream.write((byte) (((long) (bArrA[r4 % bArrA.length] ^ (i7 + 6 >= bytes.length ? (byte) 0 : bytes[r4]))) ^ ((j12 >> 48) & 255)));
                byteArrayOutputStream.write((byte) (((long) (bArrA[r4 % bArrA.length] ^ (i7 + 7 >= bytes.length ? (byte) 0 : bytes[r4]))) ^ ((j12 >> 56) & 255)));
                i7 += 8;
                strSubstring = str3;
                c5 = ' ';
            }
            String str4 = strSubstring;
            String strC = c(byteArrayOutputStream.toByteArray());
            return ("1:" + a(f14102a, kVar) + ":" + str4 + ":" + strC).getBytes("UTF-8");
        } catch (UnsupportedEncodingException e2) {
            kVar.E().a("AppLovinSdk", "encode", e2);
            return null;
        }
    }

    public static String b(byte[] bArr, String str, com.applovin.impl.sdk.k kVar) {
        if (str != null) {
            if (str.length() < 86) {
                throw new IllegalArgumentException("SDK key is too short");
            }
            if (bArr == null) {
                return null;
            }
            if (bArr.length == 0) {
                return "";
            }
            a aVarB = b(bArr);
            if (a.NONE == aVarB) {
                return new String(bArr);
            }
            if (aVarB == a.V2) {
                return a(bArr, str, kVar);
            }
            return a(new String(bArr), str, kVar);
        }
        throw new IllegalArgumentException("No SDK key specified");
    }

    private static String c(byte[] bArr) {
        return a(Base64.encode(bArr, 2));
    }

    public static a b(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            char c5 = (char) bArr[0];
            if (c5 == '2') {
                return a.V2;
            }
            if (c5 == '{') {
                return a.NONE;
            }
            return a.DEFAULT;
        }
        return a.NONE;
    }

    private static byte[] b(String str) {
        return Base64.decode(a(str), 0);
    }

    private static byte[] a(String str, long j, boolean z3, String str2, com.applovin.impl.sdk.k kVar) {
        ByteBuffer byteBufferAllocate;
        try {
            byte[] bytes = str.getBytes("UTF-8");
            int length = bytes.length;
            String strSubstring = str2.substring(32);
            String strSubstring2 = str2.substring(0, 32);
            byte[] bArr = f14103b;
            byte[] bArrA = a(strSubstring2, bArr, kVar);
            long jC = a7.c(bArrA) ^ j;
            byte[] bytes2 = ("2:" + a(bArr, kVar) + ":" + strSubstring + ":").getBytes();
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(16);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate2.putLong((long) length);
            byteBufferAllocate2.putLong(jC);
            byteBufferAllocate2.flip();
            byte[] bArrA2 = a(a7.a(bytes), j, bArrA);
            if (z3) {
                byte[] bytes3 = c(byteBufferAllocate2.array()).getBytes();
                byte[] bytes4 = c(bArrA2).getBytes();
                byteBufferAllocate = ByteBuffer.allocate(bytes2.length + bytes3.length + bytes4.length);
                byteBufferAllocate.put(bytes2);
                byteBufferAllocate.put(bytes3);
                byteBufferAllocate.put(bytes4);
            } else {
                byteBufferAllocate = ByteBuffer.allocate(bytes2.length + byteBufferAllocate2.remaining() + bArrA2.length);
                byteBufferAllocate.put(bytes2);
                byteBufferAllocate.put(byteBufferAllocate2);
                byteBufferAllocate.put(bArrA2);
            }
            byteBufferAllocate.flip();
            return byteBufferAllocate.array();
        } catch (UnsupportedEncodingException e2) {
            kVar.E().a("AppLovinSdk", "encode2", e2);
            throw new RuntimeException("UTF-8 encoding not found", e2);
        } catch (IOException e10) {
            kVar.E().a("AppLovinSdk", "encode2", e10);
            return null;
        }
    }

    private static byte[] a(byte[] bArr, long j, byte[] bArr2) {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        long j9 = j;
        for (int i7 = 0; i7 < bArr.length; i7++) {
            if (i7 % 8 == 0) {
                long j10 = ((long) i7) + j;
                long j11 = (j10 ^ (j10 >>> 33)) * (-4417276706812531889L);
                long j12 = (j11 ^ (j11 >>> 29)) * (-8796714831421723037L);
                j9 = j12 ^ (j12 >>> 32);
            }
            byte b8 = bArrCopyOf[i7];
            bArrCopyOf[i7] = (byte) (((long) b8) ^ (((j9 >> (r4 * 8)) & 255) ^ ((long) bArr2[i7 % bArr2.length])));
        }
        return bArrCopyOf;
    }

    private static String a(String str, String str2, com.applovin.impl.sdk.k kVar) {
        String str3;
        String[] strArrSplit = str.split(":");
        char c5 = 0;
        try {
            try {
                if (!"1".equals(strArrSplit[0])) {
                    return null;
                }
                try {
                    if (strArrSplit.length != 4) {
                        return null;
                    }
                    String str4 = strArrSplit[1];
                    String str5 = strArrSplit[2];
                    byte[] bArrB = b(strArrSplit[3]);
                    if (!str2.endsWith(str5)) {
                        return null;
                    }
                    byte[] bArr = f14102a;
                    if (!a(bArr, kVar).equals(str4)) {
                        return null;
                    }
                    char c8 = ' ';
                    byte[] bArrA = a(str2.substring(0, 32), bArr, kVar);
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrB);
                    char c10 = '\b';
                    long j = (((long) ((byteArrayInputStream.read() ^ bArrA[1]) & 255)) << 8) | ((long) ((byteArrayInputStream.read() ^ bArrA[0]) & 255)) | (((long) ((byteArrayInputStream.read() ^ bArrA[2]) & 255)) << 16) | (((long) ((byteArrayInputStream.read() ^ bArrA[3]) & 255)) << 24) | (((long) ((byteArrayInputStream.read() ^ bArrA[4]) & 255)) << 32) | (((long) ((byteArrayInputStream.read() ^ bArrA[5]) & 255)) << 40) | (((long) ((byteArrayInputStream.read() ^ bArrA[6]) & 255)) << 48) | (((long) ((byteArrayInputStream.read() ^ bArrA[7]) & 255)) << 56);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[8];
                    int i7 = byteArrayInputStream.read(bArr2);
                    int i9 = 0;
                    while (i7 >= 0) {
                        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                        long j9 = ((long) i9) + j;
                        long j10 = (j9 ^ (j9 >> 33)) * (-4417276706812531889L);
                        long j11 = (j10 ^ (j10 >> 29)) * (-8796714831421723037L);
                        long j12 = j11 ^ (j11 >> c8);
                        byteArrayOutputStream.write((byte) (((long) (bArr2[c5] ^ bArrA[i9 % bArrA.length])) ^ (j12 & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i9 + 1) % bArrA.length] ^ bArr2[1])) ^ ((j12 >> c10) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i9 + 2) % bArrA.length] ^ bArr2[2])) ^ ((j12 >> 16) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArr2[3] ^ bArrA[(i9 + 3) % bArrA.length])) ^ ((j12 >> 24) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i9 + 4) % bArrA.length] ^ bArr2[4])) ^ ((j12 >> 32) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i9 + 5) % bArrA.length] ^ bArr2[5])) ^ ((j12 >> 40) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i9 + 6) % bArrA.length] ^ bArr2[6])) ^ ((j12 >> 48) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArr2[7] ^ bArrA[(i9 + 7) % bArrA.length])) ^ ((j12 >> 56) & 255)));
                        i9 += 8;
                        byteArrayInputStream = byteArrayInputStream2;
                        i7 = byteArrayInputStream2.read(bArr2);
                        j = j;
                        c10 = '\b';
                        c5 = 0;
                        c8 = ' ';
                    }
                    return new String(byteArrayOutputStream.toByteArray(), "UTF-8").trim();
                } catch (IOException e2) {
                    e = e2;
                    str3 = null;
                    com.applovin.impl.sdk.o.b("AppLovinSdk", "Failed to read bytes", e);
                    kVar.E().a("AppLovinSdk", "decode", e);
                    return str3;
                }
            } catch (UnsupportedEncodingException e10) {
                kVar.E().a("AppLovinSdk", "decode", e10);
                throw new RuntimeException("UTF-8 encoding not found", e10);
            }
        } catch (IOException e11) {
            e = e11;
            str3 = null;
        }
    }

    private static String a(byte[] bArr, String str, com.applovin.impl.sdk.k kVar) {
        try {
            int iC = c(bArr, str, kVar);
            if (iC == 0) {
                return null;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, iC, bArr.length);
            if (bArrCopyOfRange.length < 16) {
                return null;
            }
            long jA = a7.a(bArrCopyOfRange, 8);
            byte[] bArrA = a(str.substring(0, 32), f14103b, kVar);
            return new String(a7.d(a(Arrays.copyOfRange(bArrCopyOfRange, 16, bArrCopyOfRange.length), jA ^ a7.c(bArrA), bArrA)), "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            kVar.E().a("AppLovinSdk", "decode2", e2);
            throw new RuntimeException("UTF-8 encoding not found", e2);
        } catch (IOException e10) {
            com.applovin.impl.sdk.o.b("AppLovinSdk", "Failed to ungzip decode", e10);
            kVar.E().a("AppLovinSdk", "decode2", e10);
            return null;
        }
    }

    private static int a(byte[] bArr, byte b8) {
        if (bArr != null && bArr.length != 0) {
            for (int i7 = 0; i7 < bArr.length; i7++) {
                if (bArr[i7] == b8) {
                    return i7;
                }
            }
        }
        return -1;
    }

    private static byte[] a(String str, byte[] bArr, com.applovin.impl.sdk.k kVar) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            messageDigest.update(str.getBytes("UTF-8"));
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e2) {
            kVar.E().a("AppLovinSdk", "SHA256", e2);
            throw new RuntimeException("SHA-256 algorithm not found", e2);
        }
    }

    private static String a(byte[] bArr, com.applovin.impl.sdk.k kVar) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            messageDigest.update(bArr);
            return StringUtils.toHexString(messageDigest.digest());
        } catch (NoSuchAlgorithmException e2) {
            kVar.E().a("AppLovinSdk", "SHA1", e2);
            throw new RuntimeException("SHA-1 algorithm not found", e2);
        }
    }

    private static String a(String str) {
        return str.replace('-', '+').replace('_', '/').replace('*', '=');
    }

    private static String a(byte[] bArr) {
        return new String(bArr, "UTF-8").replace('+', '-').replace('/', '_').replace('=', '*');
    }
}
