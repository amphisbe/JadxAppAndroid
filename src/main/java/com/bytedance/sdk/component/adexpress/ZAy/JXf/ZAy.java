package com.bytedance.sdk.component.adexpress.ZAy.JXf;

import android.text.TextUtils;
import android.util.Pair;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private String HFI;
    private String JXf;
    private String ZAy;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private List<C0082ZAy> f18181pc;
    private Map<String, ZAy> qQ = new ConcurrentHashMap();
    private ed ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0082ZAy {
        private int JXf;
        private String ZAy;
        private String ed;

        public int JXf() {
            return this.JXf;
        }

        public String ZAy() {
            return this.ZAy;
        }

        public String ed() {
            return this.ed;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0082ZAy)) {
                return super.equals(obj);
            }
            String str2 = this.ZAy;
            if (str2 != null) {
                C0082ZAy c0082ZAy = (C0082ZAy) obj;
                if (str2.equals(c0082ZAy.ZAy()) && (str = this.ed) != null && str.equals(c0082ZAy.ed())) {
                    return true;
                }
            }
            return false;
        }

        public void ZAy(String str) {
            this.ZAy = str;
        }

        public void ed(String str) {
            this.ed = str;
        }

        public void ZAy(int i7) {
            this.JXf = i7;
        }
    }

    public static class ed {
        private List<Pair<String, String>> JXf;
        private String ZAy;
        private String ed;

        public String ZAy() {
            return this.ZAy;
        }

        public void ed(String str) {
            this.ed = str;
        }

        public void ZAy(String str) {
            this.ZAy = str;
        }

        public List<Pair<String, String>> ed() {
            return this.JXf;
        }

        public void ZAy(List<Pair<String, String>> list) {
            this.JXf = list;
        }
    }

    public boolean CjQ() {
        return (TextUtils.isEmpty(pc()) || TextUtils.isEmpty(JXf()) || TextUtils.isEmpty(ed())) ? false : true;
    }

    public List<C0082ZAy> HFI() {
        if (this.f18181pc == null) {
            this.f18181pc = new ArrayList();
        }
        return this.f18181pc;
    }

    public JSONObject JEb() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", ed());
            jSONObject.putOpt("version", JXf());
            jSONObject.putOpt("main", pc());
            if (!TextUtils.isEmpty(this.HFI)) {
                jSONObject.put("template_fetch_url", this.HFI);
            }
            JSONArray jSONArray = new JSONArray();
            if (HFI() != null) {
                for (C0082ZAy c0082ZAy : HFI()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c0082ZAy.ZAy());
                    jSONObject2.putOpt("md5", c0082ZAy.ed());
                    jSONObject2.putOpt(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(c0082ZAy.JXf()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.qQ.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z3 = false;
                for (String str : this.qQ.keySet()) {
                    ZAy zAy = this.qQ.get(str);
                    if (zAy != null) {
                        jSONObject3.put(str, zAy.JEb());
                        z3 = true;
                    }
                }
                if (z3) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            ed edVarYs = ys();
            if (edVarYs != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", edVarYs.ZAy);
                jSONObject4.put("md5", edVarYs.ed);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> listEd = edVarYs.ed();
                if (listEd != null) {
                    for (Pair<String, String> pair : listEd) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String JXf() {
        return this.ed;
    }

    public Map<String, ZAy> ZAy() {
        return this.qQ;
    }

    public String cMH() {
        JSONObject jSONObjectJEb;
        if (!CjQ() || (jSONObjectJEb = JEb()) == null) {
            return null;
        }
        return jSONObjectJEb.toString();
    }

    public String ed() {
        return this.ZAy;
    }

    public String pc() {
        return this.JXf;
    }

    public String qQ() {
        return this.HFI;
    }

    public ed ys() {
        return this.ys;
    }

    public static ZAy ys(String str) {
        if (str == null) {
            return null;
        }
        try {
            return ZAy(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void JXf(String str) {
        this.JXf = str;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ed(String str) {
        this.ed = str;
    }

    public void pc(String str) {
        this.HFI = str;
    }

    public void ZAy(ed edVar) {
        this.ys = edVar;
    }

    public void ZAy(List<C0082ZAy> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f18181pc = list;
    }

    public static ZAy ZAy(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        ZAy zAy = new ZAy();
        zAy.ZAy(jSONObject.optString("name"));
        zAy.ed(jSONObject.optString("version"));
        zAy.JXf(jSONObject.optString("main"));
        zAy.pc(jSONObject.optString("template_fetch_url", ""));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i7);
                C0082ZAy c0082ZAy = new C0082ZAy();
                c0082ZAy.ZAy(jSONObjectOptJSONObject2.optString("url"));
                c0082ZAy.ed(jSONObjectOptJSONObject2.optString("md5"));
                c0082ZAy.ZAy(jSONObjectOptJSONObject2.optInt(AppLovinEventTypes.USER_COMPLETED_LEVEL));
                arrayList.add(c0082ZAy);
            }
        }
        zAy.ZAy(arrayList);
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("engines");
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    ZAy ZAy = ZAy(jSONObjectOptJSONObject3.optJSONObject(next));
                    if (ZAy != null) {
                        zAy.ZAy().put(next, ZAy);
                    }
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
        if (jSONObject.has("resources_archive") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            ed edVar = new ed();
            edVar.ZAy(jSONObjectOptJSONObject.optString("url"));
            edVar.ed(jSONObjectOptJSONObject.optString("md5"));
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("map");
            if (jSONObjectOptJSONObject4 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    arrayList2.add(new Pair(next2, jSONObjectOptJSONObject4.optString(next2)));
                }
                edVar.ZAy(arrayList2);
            }
            zAy.ZAy(edVar);
        }
        if (zAy.CjQ()) {
            return zAy;
        }
        return null;
    }
}
