package com.bytedance.adsdk.ugeno.pc;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.pc.HFI;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class QgL {
    public static HFI.ZAy ZAy(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HFI.ZAy zAy = new HFI.ZAy();
        String strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(str, jSONObject);
        Uri uri = Uri.parse(strZAy);
        if (uri == null) {
            return null;
        }
        zAy.JXf(strZAy);
        if (!TextUtils.isEmpty(uri.getScheme())) {
            zAy.ZAy(uri.getScheme());
        }
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = uri.getPath();
        }
        zAy.ed(authority);
        zAy.pc(zAy.ZAy() + "://" + zAy.ed());
        HashMap map = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                map.put(str2, com.bytedance.adsdk.ugeno.JXf.ed.ZAy(uri.getQueryParameter(str2), jSONObject));
            }
        }
        zAy.ZAy(map);
        return zAy;
    }
}
