package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.uBq;
import com.kuaishou.weapon.p0.bg;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static final ConcurrentHashMap<String, ed> ZAy = new ConcurrentHashMap<>();

    public static void ZAy(boolean z3) {
        File fileEd = ed();
        if (fileEd.exists()) {
            try {
                HashMap<String, ed> mapEd = ed(new JSONArray(new String(com.bytedance.sdk.component.utils.qQ.pc(fileEd))));
                if (mapEd.isEmpty()) {
                    return;
                }
                for (Map.Entry<String, ed> entry : mapEd.entrySet()) {
                    ZAy.put(entry.getKey(), entry.getValue());
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        String strEd = com.bytedance.sdk.openadsdk.multipro.ed.JXf() ? com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("tt_sdk_settings", "ad_slot_conf", null) : uBq.ZAy("tt_sdk_settings", uLe.ZAy()).ZAy("ad_slot_conf", (String) null);
        if (TextUtils.isEmpty(strEd)) {
            return;
        }
        try {
            HashMap<String, ed> mapEd2 = ed(new JSONArray(strEd));
            if (mapEd2.isEmpty()) {
                return;
            }
            ConcurrentHashMap<String, ed> concurrentHashMap = ZAy;
            concurrentHashMap.clear();
            concurrentHashMap.putAll(mapEd2);
        } catch (Exception unused2) {
        }
    }

    private static HashMap<String, ed> ed(JSONArray jSONArray) {
        HashMap<String, ed> map = new HashMap<>();
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            try {
                ed edVarZAy = ZAy(jSONArray.getJSONObject(i7));
                if (edVarZAy != null) {
                    map.put(edVarZAy.ZAy, edVarZAy);
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }

    private static File ed() {
        return new File(uLe.ZAy().getFilesDir(), "tt_ads_conf_sr");
    }

    private static ed ed(String str) {
        return new ed(str, 1);
    }

    private static ed ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new ed(jSONObject);
    }

    public static ed ZAy(String str) {
        ed edVar = ZAy.get(str);
        return edVar == null ? ed(str) : edVar;
    }

    public static void ZAy(JSONArray jSONArray) throws Throwable {
        if (jSONArray == null) {
            return;
        }
        File fileEd = ed();
        File file = new File(fileEd.getParent(), fileEd.getName() + bg.k);
        FileWriter fileWriter = null;
        try {
            try {
                if (file.exists()) {
                    file.delete();
                }
                FileWriter fileWriter2 = new FileWriter(file);
                try {
                    fileWriter2.write(jSONArray.toString());
                    file.renameTo(fileEd);
                    uBq.ZAy("tt_sdk_settings", uLe.ZAy()).ZAy("ad_slot_conf");
                    if (file.exists()) {
                        file.delete();
                    }
                    com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileWriter2);
                } catch (Exception e2) {
                    e = e2;
                    fileWriter = fileWriter2;
                    Log.e("SdkSettings.AdSlot", "saveAdSlotToLocal: ", e);
                    if (file.exists()) {
                        file.delete();
                    }
                    com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileWriter);
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    if (file.exists()) {
                        file.delete();
                    }
                    com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileWriter);
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
            }
            HashMap<String, ed> mapEd = ed(jSONArray);
            if (mapEd.isEmpty()) {
                return;
            }
            for (Map.Entry<String, ed> entry : mapEd.entrySet()) {
                ZAy.put(entry.getKey(), entry.getValue());
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void ZAy() {
        File fileEd = ed();
        if (fileEd.exists()) {
            fileEd.delete();
        }
    }
}
