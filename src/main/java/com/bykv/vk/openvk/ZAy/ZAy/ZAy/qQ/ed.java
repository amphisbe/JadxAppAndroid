package com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static final MessageDigest ZAy = ZAy();
    private static final char[] ed = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private ed() {
    }

    private static MessageDigest ZAy() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String ZAy(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigest = ZAy;
        if (messageDigest == null || TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        synchronized (ed.class) {
            bArrDigest = messageDigest.digest(bytes);
        }
        return ZAy(bArrDigest);
    }

    public static String ZAy(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i7 = 0;
        for (byte b8 : bArr) {
            int i9 = i7 + 1;
            char[] cArr2 = ed;
            cArr[i7] = cArr2[(b8 & 240) >> 4];
            i7 += 2;
            cArr[i9] = cArr2[b8 & 15];
        }
        return new String(cArr);
    }
}
