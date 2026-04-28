package com.ss.ttvideoengine.utils;

import android.text.TextUtils;
import android.util.Base64;
import java.util.Random;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes4.dex */
public class SessionIDGenerator {
    public static String generateSessionID(String str) {
        String str2 = new String();
        if (str != null) {
            str2 = str2.concat(str);
        }
        Random random = new Random();
        StringBuilder sbB = AbstractC4428f.b(str2);
        sbB.append(random.nextInt());
        StringBuilder sbB2 = AbstractC4428f.b(sbB.toString());
        sbB2.append(System.currentTimeMillis());
        return Base64.encodeToString(sbB2.toString().getBytes(), 2);
    }

    public static String generateTrackID(String str) {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            sb2.append("T");
        }
        sb2.append(Long.toString(System.currentTimeMillis()));
        sb2.append("T");
        sb2.append(Integer.toString((int) (Math.random() * 65535.0d)));
        return sb2.toString();
    }
}
