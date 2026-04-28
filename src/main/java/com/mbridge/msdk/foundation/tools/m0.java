package com.mbridge.msdk.foundation.tools;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static char[] f25942a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static MessageDigest f25943b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f25944c = "SameFileMD5";

    static {
        try {
            f25943b = MessageDigest.getInstance(SameMD5.TAG);
        } catch (NoSuchAlgorithmException e2) {
            System.err.println(m0.class.getName().concat("初始化失败，MessageDigest不支持MD5Util."));
            e2.printStackTrace();
        }
    }

    public static String a(File file) throws IOException {
        RandomAccessFile randomAccessFile;
        if (file == null || !file.exists()) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                byte[] bArr = new byte[10485760];
                while (true) {
                    int i7 = randomAccessFile.read(bArr);
                    if (i7 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i7);
                }
                String strA = a(messageDigest.digest());
                try {
                    randomAccessFile.close();
                } catch (IOException e2) {
                    p0.b(f25944c, e2.getMessage());
                }
                return strA;
            } catch (Throwable th) {
                th = th;
                try {
                    p0.b(f25944c, th.getMessage());
                    return "";
                } finally {
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e10) {
                            p0.b(f25944c, e10.getMessage());
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    private static String a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    private static String a(byte[] bArr, int i7, int i9) {
        StringBuffer stringBuffer = new StringBuffer(i9 * 2);
        int i10 = i9 + i7;
        while (i7 < i10) {
            a(bArr[i7], stringBuffer);
            i7++;
        }
        return stringBuffer.toString();
    }

    private static void a(byte b8, StringBuffer stringBuffer) {
        char[] cArr = f25942a;
        char c5 = cArr[(b8 & 240) >> 4];
        char c8 = cArr[b8 & 15];
        stringBuffer.append(c5);
        stringBuffer.append(c8);
    }
}
