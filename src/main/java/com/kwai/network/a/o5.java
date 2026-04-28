package com.kwai.network.a;

import android.os.SystemClock;
import android.util.Base64;
import com.kwai.network.sdk.api.SdkConfig;
import java.nio.charset.Charset;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;

/* JADX INFO: loaded from: classes3.dex */
public final class o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o5 f22900a = new o5();

    public final String a(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        SdkConfig sdkConfig = C3139f.f22037b;
        if (sdkConfig == null || (str2 = sdkConfig.appId) == null) {
            str2 = "";
        }
        sb2.append(str2);
        sb2.append("#");
        if (str == null) {
            str = "";
        }
        sb2.append(str);
        sb2.append("#");
        UUID uuidRandomUUID = UUID.randomUUID();
        sb2.append(uuidRandomUUID != null ? uuidRandomUUID : "");
        sb2.append("#");
        sb2.append(n5.a());
        try {
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            Charset charset = AbstractC3930a.f34522a;
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = string.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            String strEncodeToString = bytes == null ? null : Base64.encodeToString(bytes, 11);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "Base64Utils.encodeUrlSaf…toString().toByteArray())");
            return strEncodeToString;
        } catch (Exception e2) {
            e2.printStackTrace();
            return String.valueOf(SystemClock.elapsedRealtime());
        }
    }
}
