package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    private float CjQ;
    private JSONObject HFI;
    private float JEb;
    private String JXf;
    private JSONObject ZAy;
    private JSONObject ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private JSONObject f17232pc;
    private boolean qQ;
    private String ys;

    public static class ZAy {
        private String CjQ;
        private ZAy HFI;
        private boolean JEb;
        private JSONObject JXf;
        private String ZAy;
        private boolean cMH;
        private String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private JSONObject f17233pc;
        private String qQ;
        private LinkedList<ZAy> ys;

        public JSONObject HFI() {
            return this.f17233pc;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("UGNode{id='");
            sb2.append(this.ZAy);
            sb2.append("', name='");
            return e.i(sb2, this.ed, "'}");
        }

        public List<ZAy> ys() {
            return this.ys;
        }

        public JSONObject pc() {
            return this.JXf;
        }

        public String JXf() {
            return this.ed;
        }

        public String ed() {
            return this.qQ;
        }

        public String ZAy() {
            return this.ZAy;
        }

        public void ed(boolean z3) {
            this.cMH = z3;
        }

        public void ZAy(String str) {
            this.ed = str;
        }

        public void ed(ZAy zAy) {
            if (this.ys == null) {
                this.ys = new LinkedList<>();
            }
            this.ys.addLast(zAy);
        }

        public void ZAy(boolean z3) {
            this.JEb = z3;
        }

        public void ZAy(ZAy zAy) {
            if (this.ys == null) {
                this.ys = new LinkedList<>();
            }
            this.ys.add(zAy);
        }

        public void ZAy(int i7, ZAy zAy) {
            if (this.ys == null) {
                this.ys = new LinkedList<>();
            }
            this.ys.add(i7, zAy);
        }
    }

    public qQ(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    private ZAy ys() {
        if (!pc()) {
            return ZAy(this.ZAy, (ZAy) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("flexDirection", "row");
            jSONObject.put("justifyContent", "flex_start");
            jSONObject.put("alignItems", "flex_start");
            jSONObject.put("clickable", false);
            jSONObject.put("width", "match_parent");
            jSONObject.put("height", "wrap_content");
            float f5 = this.CjQ;
            if (f5 > 0.0f) {
                jSONObject.put("width", f5);
            }
            float f10 = this.JEb;
            if (f10 > 0.0f) {
                jSONObject.put("height", f10);
            }
            String strOptString = this.f17232pc.optString("xSize");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (jSONObject2.optInt("width") > 0) {
                    jSONObject.put("width", jSONObject2.optInt("width"));
                }
                if (jSONObject2.optInt("height") > 0) {
                    jSONObject.put("height", jSONObject2.optInt("height"));
                }
            }
        } catch (JSONException unused) {
        }
        ZAy zAy = new ZAy();
        zAy.ed = "View";
        zAy.ZAy = "virtualNode";
        zAy.JXf = jSONObject;
        zAy.HFI = null;
        zAy.qQ = this.JXf;
        zAy.CjQ = this.ys;
        zAy.ZAy(ZAy(this.ZAy, zAy));
        return zAy;
    }

    public List<ZAy> JXf() {
        if (this.ed == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = this.ed.keys();
        while (itKeys.hasNext()) {
            ZAy ZAy2 = ZAy(this.ed.optJSONObject(itKeys.next()), (ZAy) null);
            if (ZAy2 != null) {
                arrayList.add(ZAy2);
            }
        }
        return arrayList;
    }

    public ZAy ZAy() {
        return ys();
    }

    public String ed() {
        return this.JXf;
    }

    public boolean pc() {
        return this.qQ;
    }

    public qQ(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject != null) {
            if (jSONObject.has(TtmlNode.TAG_BODY)) {
                this.ZAy = jSONObject.optJSONObject(TtmlNode.TAG_BODY);
            } else {
                this.ZAy = jSONObject.optJSONObject("main_template");
            }
            this.ed = jSONObject.optJSONObject("sub_templates");
            JSONObject jSONObjectOptJSONObject = jSONObject.has(Constants.REFERRER_API_META) ? jSONObject.optJSONObject(Constants.REFERRER_API_META) : jSONObject.optJSONObject("template_info");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObject.has(TtmlNode.TAG_BODY)) {
                    this.qQ = true;
                    String strOptString = jSONObjectOptJSONObject.optString("version");
                    this.JXf = strOptString;
                    if (TextUtils.isEmpty(strOptString)) {
                        this.JXf = "3.0";
                    }
                } else {
                    this.JXf = jSONObjectOptJSONObject.optString(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION);
                }
                if (jSONObjectOptJSONObject.has("adType")) {
                    this.ys = jSONObjectOptJSONObject.optString("adType");
                }
            } else if (jSONObject.has(TtmlNode.TAG_BODY)) {
                this.JXf = "3.0";
                this.qQ = true;
            }
            this.f17232pc = jSONObject2;
            this.HFI = jSONObject3;
        }
    }

    public static boolean pc(ZAy zAy) {
        return (zAy == null || zAy.JXf == null) ? false : true;
    }

    public void ZAy(float f5, float f10) {
        this.CjQ = f5;
        this.JEb = f10;
    }

    public boolean ed(ZAy zAy) {
        JSONObject jSONObjectPc;
        if (zAy == null || (jSONObjectPc = zAy.pc()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectPc.optString("height"), "match_parent");
    }

    private ZAy ZAy(JSONObject jSONObject, ZAy zAy) {
        String strOptString;
        String strOptString2;
        ZAy ZAy2;
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has("type")) {
            strOptString = jSONObject.optString("type");
        } else {
            strOptString = jSONObject.optString("name");
        }
        String strOptString3 = jSONObject.optString("id");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.equals(next, "children")) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
        ZAy zAy2 = new ZAy();
        zAy2.ZAy = strOptString3;
        if (!this.qQ || !TextUtils.equals("Video", strOptString)) {
            zAy2.ed = strOptString;
        } else {
            zAy2.ed = strOptString + "V3";
        }
        zAy2.JXf = jSONObject2;
        zAy2.HFI = zAy;
        zAy2.qQ = this.JXf;
        zAy2.CjQ = this.ys;
        if (jSONObject2.has("i18n")) {
            zAy2.f17233pc = jSONObject2.optJSONObject("i18n");
        }
        if (TextUtils.equals(strOptString, "CustomComponent")) {
            ZAy(jSONObject, zAy2.JXf);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int i7 = 0;
            for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i9);
                if (jSONObject.has("type")) {
                    strOptString2 = jSONObject.optString("type");
                } else {
                    strOptString2 = jSONObject.optString("name");
                }
                String strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObjectOptJSONObject.optString("id"), this.f17232pc);
                if (TextUtils.equals(strOptString2, "Template")) {
                    JSONObject jSONObject3 = this.ed;
                    if (jSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject(strZAy);
                        ZAy2 = ZAy(jSONObjectOptJSONObject, zAy2);
                    } else {
                        ZAy2 = null;
                    }
                } else {
                    ZAy2 = ZAy(jSONObjectOptJSONObject, zAy2);
                }
                if (ZAy2 != null) {
                    ZAy2.ed(ed(ZAy2));
                    ZAy2.ZAy(ZAy(ZAy2));
                }
                if (JXf(ZAy2)) {
                    i7++;
                    zAy2.ed(ZAy2);
                } else if (ZAy2 != null) {
                    zAy2.ZAy(i9 - i7, ZAy2);
                }
            }
        }
        return zAy2;
    }

    public boolean JXf(ZAy zAy) {
        JSONObject jSONObjectPc;
        if (zAy == null || (jSONObjectPc = zAy.pc()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectPc.optString("position"), "absolute");
    }

    public boolean ZAy(ZAy zAy) {
        JSONObject jSONObjectPc;
        if (zAy == null || (jSONObjectPc = zAy.pc()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectPc.optString("width"), "match_parent");
    }

    private void ZAy(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.HFI == null || jSONObject2 == null) {
            return;
        }
        try {
            String strOptString = this.HFI.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("targetProps");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (TextUtils.equals(next, "events") && jSONObject3.has("events")) {
                        if (objOpt instanceof JSONArray) {
                            com.bytedance.adsdk.ugeno.qQ.ed.ZAy(jSONObject3.optJSONArray("events"), (JSONArray) objOpt);
                        }
                    } else {
                        jSONObject3.put(next, objOpt);
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", jSONArrayOptJSONArray);
            }
        } catch (JSONException unused) {
        }
    }
}
