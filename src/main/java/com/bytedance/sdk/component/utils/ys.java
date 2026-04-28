package com.bytedance.sdk.component.utils;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private static final char[] ZAy = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String ZAy(byte[] bArr) {
        if (bArr != null) {
            return ZAy(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static String ZAy(byte[] bArr, int i7, int i9) {
        if (bArr != null) {
            if (i7 >= 0 && i7 + i9 <= bArr.length) {
                int i10 = i9 * 2;
                char[] cArr = new char[i10];
                int i11 = 0;
                for (int i12 = 0; i12 < i9; i12++) {
                    byte b8 = bArr[i12 + i7];
                    int i13 = i11 + 1;
                    char[] cArr2 = ZAy;
                    cArr[i11] = cArr2[(b8 & 255) >> 4];
                    i11 += 2;
                    cArr[i13] = cArr2[b8 & 15];
                }
                return new String(cArr, 0, i10);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }

    public static String ZAy(File file) {
        FileInputStream fileInputStream;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            if (messageDigest == null) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i7 = fileInputStream.read(bArr, 0, 8192);
                    if (i7 <= 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i7);
                }
                String strZAy = ZAy(messageDigest.digest());
                try {
                    fileInputStream.close();
                } catch (Exception unused) {
                }
                return strZAy;
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            fileInputStream = null;
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Exception unused4) {
            }
        }
        return null;
    }

    public static String ZAy(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                    messageDigest.update(str.getBytes("UTF-8"));
                    return ZAy(messageDigest.digest());
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
