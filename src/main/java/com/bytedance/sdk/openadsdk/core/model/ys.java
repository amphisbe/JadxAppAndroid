package com.bytedance.sdk.openadsdk.core.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private ArrayList<ZAy> ZAy;
    private pc ed;

    public static class ZAy {
        private com.bytedance.sdk.openadsdk.core.par.pc JXf;
        private final String ZAy;
        private final String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private Set<com.bytedance.sdk.openadsdk.core.par.cMH> f18563pc;

        public ZAy(JSONObject jSONObject) {
            this.ZAy = jSONObject.optString("vast_url");
            this.ed = jSONObject.optString("vast_content");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoTrackers");
            if (jSONObjectOptJSONObject != null) {
                com.bytedance.sdk.openadsdk.core.par.pc pcVar = new com.bytedance.sdk.openadsdk.core.par.pc();
                this.JXf = pcVar;
                pcVar.ZAy(jSONObjectOptJSONObject);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("viewabilityVendor");
            if (jSONArrayOptJSONArray != null) {
                this.f18563pc = com.bytedance.sdk.openadsdk.core.par.cMH.ZAy(jSONArrayOptJSONArray);
            }
        }

        public String JXf() {
            return this.ZAy;
        }

        public com.bytedance.sdk.openadsdk.core.par.pc ZAy() {
            return this.JXf;
        }

        public Set<com.bytedance.sdk.openadsdk.core.par.cMH> ed() {
            return this.f18563pc;
        }

        public String pc() {
            return this.ed;
        }

        public JSONObject ys() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("vast_url", this.ZAy);
            jSONObject.put("vast_content", this.ed);
            com.bytedance.sdk.openadsdk.core.par.pc pcVar = this.JXf;
            if (pcVar != null) {
                jSONObject.put("videoTrackers", pcVar.ZAy());
            }
            if (this.f18563pc != null) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.par.cMH cmh : this.f18563pc) {
                    if (cmh != null) {
                        jSONArray.put(cmh.pc());
                    }
                }
                jSONObject.put("viewabilityVendor", jSONArray);
            }
            return jSONObject;
        }

        public void ZAy(com.bytedance.sdk.openadsdk.core.par.pc pcVar) {
            this.JXf = pcVar;
        }

        public void ZAy(Set<com.bytedance.sdk.openadsdk.core.par.cMH> set) {
            this.f18563pc = set;
        }
    }

    public ys(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            ZAy zAy = new ZAy(jSONArray.optJSONObject(i7));
            if (this.ZAy == null) {
                this.ZAy = new ArrayList<>();
            }
            this.ZAy.add(zAy);
        }
    }

    public static boolean ZAy(hjQ hjq) {
        if (hjq == null || hjq.zJF()) {
            return false;
        }
        int iGQ = hjq.GQ();
        int iGZ = hjq.GZ();
        return (iGQ == 3 || iGQ == 7 || iGQ == 8) && (iGZ == 5 || iGZ == 15 || iGZ == 50);
    }

    public pc JXf() {
        if (this.ed == null) {
            this.ed = new pc();
            ArrayList<ZAy> arrayList = this.ZAy;
            if (arrayList != null) {
                for (ZAy zAy : arrayList) {
                    com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy = zAy.ZAy();
                    Set<com.bytedance.sdk.openadsdk.core.par.cMH> setEd = zAy.ed();
                    if (pcVarZAy != null) {
                        this.ed.ZAy().ZAy(pcVarZAy);
                    }
                    if (setEd != null) {
                        this.ed.ed().addAll(setEd);
                    }
                }
            }
        }
        return this.ed;
    }

    public JSONArray ed() {
        JSONArray jSONArray = new JSONArray();
        ArrayList<ZAy> arrayList = this.ZAy;
        if (arrayList != null) {
            try {
                Iterator<ZAy> it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().ys());
                }
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }

    public boolean pc() {
        ArrayList<ZAy> arrayList = this.ZAy;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public ArrayList<ZAy> ZAy() {
        return this.ZAy;
    }
}
