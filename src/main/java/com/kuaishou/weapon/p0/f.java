package com.kuaishou.weapon.p0;

import android.text.TextUtils;
import com.bytedance.applog.network.INetworkClient;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f21389a = {"0", "1", "2", "3", "4", "5", "6", "7", PerfUtils.ERRORCODE_ID, PerfUtils.EXCEPTION_DESC_ID, "a", "b", t.j, "d", "e", "f"};

    public static String a(byte b8) {
        int i7 = b8;
        if (b8 < 0) {
            i7 = b8 + INetworkClient.METHOD_GET;
        }
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = f21389a;
        sb2.append(strArr[i7 / 16]);
        sb2.append(strArr[i7 % 16]);
        return sb2.toString();
    }

    public static String b(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            return a(MessageDigest.getInstance(SameMD5.TAG).digest(bArr));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String c(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            byte b8 = bArr[i7];
            int i9 = i7 * 2;
            cArr2[i9] = cArr[(b8 >>> 4) & 15];
            cArr2[i9 + 1] = cArr[b8 & 15];
        }
        return new String(cArr2);
    }

    public static byte[] d(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            return MessageDigest.getInstance(SameMD5.TAG).digest(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(File file) {
        FileInputStream fileInputStream;
        if (file != null && file.exists()) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i7 = fileInputStream.read(bArr);
                        if (i7 == -1) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i7);
                    }
                    String strC = c(messageDigest.digest());
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused) {
                    }
                    return strC;
                } catch (Throwable unused2) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return null;
                }
            } catch (Throwable unused4) {
                fileInputStream = null;
            }
        }
        return null;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str2 = new String(str);
            try {
                return a(MessageDigest.getInstance(SameMD5.TAG).digest(str2.getBytes()));
            } catch (Throwable unused) {
                return str2;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b8 : bArr) {
            stringBuffer.append(a(b8));
        }
        return stringBuffer.toString();
    }
}
