package com.bytedance.sdk.openadsdk.core.par.ed;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.Vgq;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.par.ed.ZAy;
import com.bytedance.sdk.openadsdk.core.par.ed.ed;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static final Map<String, ed> ZAy = new ConcurrentHashMap();
    private static final AtomicBoolean ed = new AtomicBoolean(false);
    private boolean HFI;
    private final String JXf;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final boolean f18580pc;
    private EnumC0134JXf ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.par.ed.JXf$JXf, reason: collision with other inner class name */
    public enum EnumC0134JXf {
        TRACKING_URL,
        QUARTILE_EVENT
    }

    public static class ZAy {
        private final String ZAy;
        private EnumC0134JXf ed = EnumC0134JXf.TRACKING_URL;
        private boolean JXf = false;

        public ZAy(String str) {
            this.ZAy = str;
        }

        public ZAy ZAy(boolean z3) {
            this.JXf = z3;
            return this;
        }

        public JXf ZAy() {
            return new JXf(this.ZAy, this.ed, Boolean.valueOf(this.JXf));
        }
    }

    public static class ed {
        float JXf;
        final hjQ ZAy;
        String ed;

        public ed(String str, hjQ hjq) {
            this(str, hjq, -1.0f);
        }

        public String toString() {
            return super.toString();
        }

        public ed(String str, hjQ hjq, float f5) {
            this.ed = str;
            this.ZAy = hjq;
            this.JXf = f5;
        }
    }

    static {
        Vgq.ZAy(new Vgq.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.par.ed.JXf.1
            @Override // com.bytedance.sdk.component.utils.Vgq.ZAy
            public void ZAy(Context context, Intent intent, boolean z3, int i7) {
                if (i7 == 0 || JXf.ZAy.size() <= 0) {
                    return;
                }
                JXf.ed();
            }
        }, uLe.ZAy());
    }

    public JXf(String str, EnumC0134JXf enumC0134JXf, Boolean bool) {
        this.JXf = str;
        this.ys = enumC0134JXf;
        this.f18580pc = bool.booleanValue();
    }

    public static List<com.bytedance.sdk.openadsdk.core.par.ed.ZAy> JXf(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new ZAy.C0135ZAy(jSONObjectOptJSONObject.optString("content"), jSONObjectOptJSONObject.optLong("trackingMilliseconds", 0L)).ZAy());
                }
            }
        }
        return arrayList;
    }

    public static void ed(hjQ hjq, List<JXf> list, com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy zAy, long j, String str, String str2) {
        ZAy(hjq, list, zAy, j, str, null, str2);
    }

    public void m_() {
        this.HFI = true;
    }

    public boolean pc() {
        return this.f18580pc;
    }

    public boolean ys() {
        return this.HFI;
    }

    public static List<String> ZAy(hjQ hjq, List<JXf> list, com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy zAy, long j, String str, String str2) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (JXf jXf : list) {
            if (jXf != null && (!jXf.ys() || jXf.pc())) {
                arrayList.add(jXf.JXf());
                jXf.m_();
            }
        }
        return arrayList.isEmpty() ? arrayList : new com.bytedance.sdk.openadsdk.core.par.JXf.JXf(arrayList, hjq).ZAy(zAy).ZAy(j).ed(str).ZAy(str2).ZAy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed() {
        if (ed.compareAndSet(false, true)) {
            Map<String, ed> map = ZAy;
            HashSet<Map.Entry> hashSet = new HashSet(map.entrySet());
            map.clear();
            for (Map.Entry entry : hashSet) {
                if (entry != null) {
                    ZAy((String) entry.getKey(), (ed) entry.getValue(), true);
                }
            }
            ed.set(false);
        }
    }

    public String JXf() {
        return this.JXf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(final boolean z3, final String str, final String str2, final ed edVar, final String str3, final boolean z7) {
        hjQ hjq;
        if (edVar == null || (hjq = edVar.ZAy) == null) {
            return;
        }
        final boolean zEuA = hjq.EuA();
        final String str4 = zEuA ? "dsp_track_link_result" : "track_link_result";
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new CjQ(str4) { // from class: com.bytedance.sdk.openadsdk.core.par.ed.JXf.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", edVar.ed);
                    jSONObject.put("success", z3);
                    jSONObject.put("url", str3);
                    if (z7) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("retry", true);
                        jSONObject.put("pag_json_data", jSONObject2.toString());
                    }
                    if (zEuA) {
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject.put("description", str);
                        }
                        float f5 = edVar.JXf;
                        if (f5 >= 0.0f) {
                            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, ((double) Math.round(f5 * 100.0f)) / 100.0d);
                        }
                    }
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ed(edVar.ZAy, str2, str4, jSONObject);
            }
        });
    }

    public static List<com.bytedance.sdk.openadsdk.core.par.ed.ed> ed(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new ed.ZAy(jSONObjectOptJSONObject.optString("content"), (float) jSONObjectOptJSONObject.optDouble("trackingFraction", 0.0d)).ZAy());
                }
            }
        }
        return arrayList;
    }

    public static boolean ZAy(hjQ hjq, List<JXf> list, com.bytedance.sdk.openadsdk.core.par.ZAy.ZAy zAy, long j, String str, ed edVar, String str2) {
        List<String> listZAy = ZAy(hjq, list, zAy, j, str, str2);
        ZAy(listZAy, edVar);
        return !listZAy.isEmpty();
    }

    public static void ZAy(List<String> list, ed edVar) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            String str = list.get(i7);
            if (!TextUtils.isEmpty(str)) {
                ZAy(str, edVar, false);
            }
        }
    }

    private static void ZAy(final String str, final ed edVar, final boolean z3) {
        com.bytedance.sdk.component.qQ.ed.ed edVarJXf = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().JXf();
        if (edVarJXf == null) {
            return;
        }
        edVarJXf.ZAy(true);
        edVarJXf.ed(str);
        edVarJXf.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.par.ed.JXf.2
            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar2) {
                String str2;
                boolean z7;
                ed edVar3 = edVar;
                if (edVar3 == null || edVar3.ZAy == null) {
                    return;
                }
                String str3 = null;
                if (edVar2 == null || !edVar2.HFI()) {
                    if (edVar2 != null) {
                        str3 = edVar2.ZAy() + ":" + edVar2.ed();
                        if (!z3 && (edVar2.ZAy() <= 300 || edVar2.ZAy() >= 400)) {
                            JXf.ZAy.put(str, edVar);
                        }
                    }
                    str2 = str3;
                    z7 = false;
                } else {
                    z7 = true;
                    str2 = null;
                }
                JXf.ed(z7, str2, pOH.JXf(edVar.ZAy.GQ()), edVar, str, z3);
                if (!z7 || JXf.ZAy.isEmpty()) {
                    return;
                }
                JXf.ed();
            }

            @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
            public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                hjQ hjq;
                ed edVar2 = edVar;
                if (edVar2 != null && (hjq = edVar2.ZAy) != null) {
                    JXf.ed(false, iOException != null ? iOException.getMessage() : null, pOH.JXf(hjq.GQ()), edVar, str, z3);
                }
                if (z3 || edVar == null) {
                    return;
                }
                JXf.ZAy.put(str, edVar);
            }
        });
    }

    public static JSONArray ZAy(List<JXf> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i7 = 0; i7 < list.size(); i7++) {
            jSONArray.put(list.get(i7).JXf());
        }
        return jSONArray;
    }

    public static List<JXf> ZAy(JSONArray jSONArray) {
        return ZAy(jSONArray, false);
    }

    public static List<JXf> ZAy(JSONArray jSONArray, boolean z3) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                String strOptString = jSONArray.optString(i7);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(new ZAy(strOptString).ZAy(z3).ZAy());
                }
            }
        }
        return arrayList;
    }
}
