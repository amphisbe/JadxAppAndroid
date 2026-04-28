package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.p0;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f25681a = "DomainReport";

    public static boolean a(com.mbridge.msdk.setting.g gVar, String str) {
        if (gVar == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            int iK = gVar.K();
            JSONArray jSONArrayI = gVar.I();
            JSONArray jSONArrayH = gVar.H();
            if (jSONArrayH != null) {
                for (int i7 = 0; i7 < jSONArrayH.length(); i7++) {
                    if (str.contains(jSONArrayH.getString(i7))) {
                        return false;
                    }
                }
            }
            if (iK != 2) {
                return true;
            }
            if (jSONArrayI != null) {
                for (int i9 = 0; i9 < jSONArrayI.length(); i9++) {
                    if (str.contains(jSONArrayI.getString(i9))) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e2) {
            p0.b(f25681a, e2.getMessage());
            return true;
        }
    }
}
