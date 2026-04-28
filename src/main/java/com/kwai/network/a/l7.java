package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
public class l7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f22584a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @NonNull
    public static String a(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            int length = bArrDigest.length;
            for (int i7 = 0; i7 < length; i7++) {
                int i9 = bArrDigest[i7];
                if (i9 < 0) {
                    i9 += 256;
                }
                if (i9 < 16) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(i9));
            }
            return sb2.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
