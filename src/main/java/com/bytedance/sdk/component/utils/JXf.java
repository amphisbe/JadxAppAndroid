package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.Signature;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static HashMap<String, ArrayList<String>> ZAy = new HashMap<>();

    public static ArrayList<String> ZAy(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (ZAy.get(str) != null) {
                return ZAy.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : ed(context, packageName)) {
                    String strZAy = "error!";
                    if (SameMD5.TAG.equals(str)) {
                        strZAy = ZAy(signature, SameMD5.TAG);
                    } else if ("SHA1".equals(str)) {
                        strZAy = ZAy(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        strZAy = ZAy(signature, "SHA256");
                    }
                    arrayList.add(strZAy);
                }
            } catch (Exception unused) {
            }
            ZAy.put(str, arrayList);
        }
        return arrayList;
    }

    private static Signature[] ed(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String ZAy(Context context) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<String> arrayListZAy = ZAy(context, "SHA1");
        if (arrayListZAy != null && arrayListZAy.size() != 0) {
            for (int i7 = 0; i7 < arrayListZAy.size(); i7++) {
                sb2.append(arrayListZAy.get(i7));
                if (i7 < arrayListZAy.size() - 1) {
                    sb2.append(",");
                }
            }
        }
        return sb2.toString();
    }

    private static String ZAy(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] bArrDigest = messageDigest.digest(byteArray);
            StringBuilder sb2 = new StringBuilder();
            for (byte b8 : bArrDigest) {
                sb2.append(Integer.toHexString((b8 & 255) | 256).substring(1, 3).toUpperCase());
                sb2.append(":");
            }
            return sb2.substring(0, sb2.length() - 1).toString();
        } catch (Exception unused) {
            return "error!";
        }
    }
}
