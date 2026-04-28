package com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static String ZAy(File file) {
        return ZAy(file, null);
    }

    public static String ZAy(File file, String str) {
        if (!file.isFile()) {
            return "";
        }
        byte[] bArr = new byte[1024];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            while (true) {
                int i7 = bufferedInputStream.read(bArr, 0, 1024);
                if (i7 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i7);
            }
            if (!TextUtils.isEmpty(str)) {
                messageDigest.update(str.getBytes());
            }
            bufferedInputStream.close();
            return ZAy(messageDigest.digest());
        } catch (Exception unused) {
            return "";
        }
    }

    private static String ZAy(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            char[] cArr2 = new char[bArr.length * 2];
            int i7 = 0;
            for (byte b8 : bArr) {
                int i9 = i7 + 1;
                cArr2[i7] = cArr[(b8 >>> 4) & 15];
                i7 += 2;
                cArr2[i9] = cArr[b8 & 15];
            }
            return new String(cArr2);
        }
        return "";
    }
}
