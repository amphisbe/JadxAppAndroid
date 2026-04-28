package com.kwai.network.a;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class qh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qh f23112a = new qh();

    public final Object a(Object obj, String str) {
        String strSubstring;
        int i7;
        if (obj == null) {
            return null;
        }
        if (str != null && str.length() != 0) {
            int length = str.length();
            for (int i9 = 0; i9 < length && obj != null; i9 = i7) {
                if (obj instanceof ph) {
                    String strSubstring2 = str.substring(i9);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                    return ((ph) obj).a(strSubstring2);
                }
                int iO = mb.u.O(str, '.', i9, false, 4);
                if (iO < 0) {
                    strSubstring = str.substring(i9);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    i7 = length;
                } else {
                    strSubstring = str.substring(i9, iO);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    i7 = iO + 1;
                }
                if (strSubstring.length() > 0) {
                    if (obj instanceof JSONObject) {
                        obj = strSubstring.length() == 0 ? null : ((JSONObject) obj).get(strSubstring);
                    } else if (obj instanceof Map) {
                        obj = ((Map) obj).get(strSubstring);
                    }
                }
            }
        }
        return obj;
    }
}
