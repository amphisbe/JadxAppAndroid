package com.bytedance.sdk.shortplay.a;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f18876a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Random f18877b = new SecureRandom();

    public static String a() {
        int iNextInt = f18877b.nextInt(7) + 6;
        try {
            String strB = b(UUID.randomUUID().toString());
            return strB.length() <= iNextInt ? strB : strB.substring(0, iNextInt);
        } catch (Throwable unused) {
            return String.valueOf(iNextInt);
        }
    }

    public static String b() {
        try {
            String string = UUID.randomUUID().toString();
            return string.substring(1, 4) + string.substring(string.length() - 4);
        } catch (Throwable unused) {
            return String.valueOf(System.currentTimeMillis());
        }
    }

    public static String a(String str) {
        String str2 = l.b().securityKey;
        Locale.getDefault();
        return b(str2 + str).toLowerCase().substring(0, 16);
    }

    private static String b(String str) {
        return (str == null || str.length() <= 0) ? "" : a(str.getBytes());
    }

    private static String a(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                return b(a(bArr, SameMD5.TAG));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return "";
    }

    private static String b(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i7 = 0;
        for (byte b8 : bArr) {
            int i9 = i7 + 1;
            char[] cArr2 = f18876a;
            cArr[i7] = cArr2[(b8 >> 4) & 15];
            i7 += 2;
            cArr[i9] = cArr2[b8 & 15];
        }
        return new String(cArr);
    }

    public static String a(String... strArr) {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < 4; i7++) {
                String str = strArr[i7];
                if (str != null) {
                    arrayList.add(str);
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
            }
            byte[] bytes = sb2.toString().getBytes();
            return b((bytes == null || bytes.length <= 0) ? null : a(bytes, "SHA1"));
        } catch (Throwable unused) {
            return "";
        }
    }

    private static byte[] a(byte[] bArr, String str) {
        if (bArr != null && bArr.length > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                messageDigest.update(bArr);
                return messageDigest.digest();
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
