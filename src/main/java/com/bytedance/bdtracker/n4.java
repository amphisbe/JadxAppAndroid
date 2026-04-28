package com.bytedance.bdtracker;

import com.bytedance.applog.log.LoggerImpl;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f17824a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                    messageDigest.update(bArr);
                    return b(messageDigest.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            LoggerImpl.global().warn(Collections.singletonList("DigestUtils"), "bytes is null", new Object[0]);
            return null;
        }
        int length = bArr.length;
        if (length > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i7 = length * 2;
        char[] cArr = new char[i7];
        int i9 = 0;
        for (byte b8 : bArr) {
            int i10 = i9 + 1;
            char[] cArr2 = f17824a;
            cArr[i9] = cArr2[(b8 & 255) >> 4];
            i9 += 2;
            cArr[i10] = cArr2[b8 & 15];
        }
        return new String(cArr, 0, i7);
    }
}
