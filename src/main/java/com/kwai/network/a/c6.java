package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f21858a;

    public c6(Context context) {
        this.f21858a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentHashMap<String, String> concurrentHashMapB = b6.j.b();
        Context context = this.f21858a;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getSharedPreferences("net_idc_file_name", 0).getString("net_idc_key_current_using", "");
        if (string == null) {
            string = "";
        }
        Intrinsics.checkNotNullExpressionValue(string, "context.getSharedPrefere…_CURRENT_USING, \"\") ?: \"\"");
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next, "");
                if (TextUtils.isEmpty(strOptString) || TextUtils.equals("null", strOptString)) {
                    strOptString = "";
                }
                map.put(next, strOptString);
            }
        } catch (JSONException unused) {
        }
        Intrinsics.checkNotNullExpressionValue(map, "JsonUtil.parseJSON2MapString(currentUsingContent)");
        concurrentHashMapB.putAll(map);
        Map<String, List<String>> mapC = b6.j.c();
        Context context2 = this.f21858a;
        Intrinsics.checkNotNullParameter(context2, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String string2 = context2.getSharedPreferences("net_idc_file_name", 0).getString("net_idc_key_host_config", "");
            String str = string2 != null ? string2 : "";
            Intrinsics.checkNotNullExpressionValue(str, "context.getSharedPrefere…EY_HOST_CONFIG, \"\") ?: \"\"");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                Iterator<String> itKeys2 = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "hostConfigObj.keys()");
                while (itKeys2.hasNext()) {
                    String hostType = itKeys2.next();
                    if (!TextUtils.isEmpty(hostType)) {
                        Intrinsics.checkNotNullExpressionValue(hostType, "hostType");
                        List listA = C3139f.a(jSONObject2.optJSONArray(hostType));
                        Intrinsics.checkNotNullExpressionValue(listA, "JsonUtil.jsonArrayToList…j.optJSONArray(hostType))");
                        linkedHashMap2.put(hostType, listA);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            linkedHashMap.putAll(linkedHashMap2);
            if (linkedHashMap.isEmpty()) {
                String assetHostConfigContent = i7.a(context2, "idc.json");
                Intrinsics.checkNotNullExpressionValue(assetHostConfigContent, "assetHostConfigContent");
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                try {
                    JSONObject jSONObject3 = new JSONObject(assetHostConfigContent);
                    Iterator<String> itKeys3 = jSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "hostConfigObj.keys()");
                    while (itKeys3.hasNext()) {
                        String hostType2 = itKeys3.next();
                        if (!TextUtils.isEmpty(hostType2)) {
                            Intrinsics.checkNotNullExpressionValue(hostType2, "hostType");
                            List listA2 = C3139f.a(jSONObject3.optJSONArray(hostType2));
                            Intrinsics.checkNotNullExpressionValue(listA2, "JsonUtil.jsonArrayToList…j.optJSONArray(hostType))");
                            linkedHashMap3.put(hostType2, listA2);
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                linkedHashMap.putAll(linkedHashMap3);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        mapC.putAll(linkedHashMap);
        for (String str2 : b6.j.c().keySet()) {
            b6 b6Var = b6.j;
            if (!b6Var.b().containsKey(str2)) {
                String strA = b6Var.a(str2);
                if (strA.length() > 0) {
                    b6Var.b().put(str2, strA);
                }
            }
            b6Var.b(str2);
        }
        g6 g6Var = j6.f22416a;
        Context context3 = this.f21858a;
        Intrinsics.checkNotNullParameter(context3, "context");
        try {
            boolean z3 = ServiceManager.getContext().getSharedPreferences("net_idc_file_name", 0).getBoolean("net_idc_sp_key_sig_config", false);
            gc.d("KSTESignDecryptRequestTool", "safeInit enableKSTESdk:" + z3);
            if (z3) {
                st.f23276a.a(context3);
                j6.f22417b.a(true, null);
            }
        } catch (Exception e12) {
            gc.a("KSTESignDecryptRequestTool", "safeInit error", e12);
            j6.f22417b.a(false, e12.getMessage());
        }
        b6.f21780b = false;
        b6.f21779a = true;
        gc.a("NetIdcManager", "initNetIdcConfig success");
    }
}
