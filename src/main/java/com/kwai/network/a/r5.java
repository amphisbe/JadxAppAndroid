package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.framework.adRequest.info.AppInfo;
import com.kwai.network.framework.adRequest.info.DeviceInfo;
import com.kwai.network.framework.adRequest.info.ExtInfo;
import com.kwai.network.framework.adRequest.info.Impression;
import com.kwai.network.framework.adRequest.info.UserInfo;
import com.kwai.network.sdk.event.AllianceConstants;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<String, JSONObject> f23171a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f23172b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f23173c = false;

    public static Map<String, Object> a(@Nullable List<Impression> list, @Nullable String str, @Nullable n8.b bVar) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            if (list.size() > 0) {
                Iterator<Impression> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().toJson());
                }
            }
            map.put("imp", jSONArray);
        }
        ExtInfo extInfo = new ExtInfo();
        if (bVar != null) {
            HashMap map2 = bVar.f35037b;
            String str2 = (String) map2.get(AllianceConstants.Request.MEDIATION_TYPE);
            if (!TextUtils.isEmpty(str2)) {
                extInfo.f23988a = q7.a(str2);
            }
            e0 e0Var = (e0) ServiceManager.get(e0.class);
            int iA = e0Var != null ? e0Var.a((h0) d5.SWITCH_REQUEST_EXT_LIMIT_LENGTH, 2048) : 0;
            String str3 = (String) map2.get(AllianceConstants.Request.MEDIATION_EXT_INFO);
            if (!TextUtils.isEmpty(str3) && str3.length() < iA) {
                extInfo.f23989b = str3;
            }
        }
        map.put("knExtInfo", extInfo.toJson());
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        map.put("id", str);
        return map;
    }

    public static Map<String, JSONObject> a() {
        if (!f23172b) {
            synchronized (r5.class) {
                try {
                    if (!f23172b) {
                        f23171a = new HashMap(32);
                        JSONObject jSONObjectA = AppInfo.a();
                        if (jSONObjectA != null) {
                            f23171a.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObjectA);
                        }
                        JSONObject json = new UserInfo().toJson();
                        if (json != null) {
                            f23171a.put("user", json);
                        }
                        JSONObject json2 = DeviceInfo.a().toJson();
                        if (json2 != null) {
                            f23171a.put("device", json2);
                        }
                        f23172b = true;
                    }
                } finally {
                }
            }
        }
        return f23171a;
    }
}
