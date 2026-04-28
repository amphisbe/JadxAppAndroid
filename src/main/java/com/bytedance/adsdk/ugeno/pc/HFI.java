package com.bytedance.adsdk.ugeno.pc;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private ZAy ZAy;
    private List<ZAy> ed;

    public static class ZAy {
        private Map<String, Object> HFI;
        private String JXf = "global";
        private String ZAy;
        private String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private String f17237pc;
        private Map<String, String> ys;

        public Map<String, String> JXf() {
            return this.ys;
        }

        public String ZAy() {
            return this.JXf;
        }

        public String ed() {
            return this.f17237pc;
        }

        public String pc() {
            return this.ZAy;
        }

        public String toString() {
            return "Action{scheme='" + this.JXf + "', name='" + this.f17237pc + "', params=" + this.ys + ", host='" + this.ed + "', origin='" + this.ZAy + "', extra=" + this.HFI + '}';
        }

        public String ys() {
            return this.ed;
        }

        public void JXf(String str) {
            this.ZAy = str;
        }

        public void ZAy(String str) {
            this.JXf = str;
        }

        public void ed(String str) {
            this.f17237pc = str;
        }

        public void pc(String str) {
            this.ed = str;
        }

        public void ZAy(Map<String, String> map) {
            this.ys = map;
        }

        public void ed(Map<String, Object> map) {
            this.HFI = map;
        }
    }

    public ZAy ZAy() {
        return this.ZAy;
    }

    public List<ZAy> ed() {
        return this.ed;
    }

    public static HFI ZAy(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        HFI hfi = new HFI();
        String strOptString = jSONObject.optString("on");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("handlers");
        hfi.ZAy = QgL.ZAy(strOptString, jSONObject2);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
            ZAy ZAy2 = QgL.ZAy(jSONArrayOptJSONArray.optString(i7), jSONObject2);
            if (ZAy2 != null) {
                arrayList.add(ZAy2);
            }
        }
        hfi.ed = arrayList;
        return hfi;
    }
}
