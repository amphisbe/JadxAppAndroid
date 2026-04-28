package com.bytedance.adsdk.ugeno.pc;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.pc.HFI;
import com.bytedance.adsdk.ugeno.pc.ed.ZAy;
import com.bytedance.adsdk.ugeno.pc.pc.JXf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JEb implements par {
    private boolean HFI;
    private com.bytedance.adsdk.ugeno.ed.JXf JXf;
    private ZAy ZAy;
    private Map<String, List<com.bytedance.adsdk.ugeno.pc.pc.JXf>> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.adsdk.ugeno.core.ys f17238pc;
    private boolean ys;

    public static class ZAy {
        public Map<String, List<com.bytedance.adsdk.ugeno.pc.pc.JXf>> ZAy;
        public Map<String, com.bytedance.adsdk.ugeno.pc.pc.JXf> ed;

        public ZAy(Map<String, List<com.bytedance.adsdk.ugeno.pc.pc.JXf>> map, Map<String, com.bytedance.adsdk.ugeno.pc.pc.JXf> map2) {
            this.ZAy = map;
            this.ed = map2;
        }
    }

    public JEb(com.bytedance.adsdk.ugeno.ed.JXf jXf, ZAy zAy) {
        this.JXf = jXf;
        this.ZAy = zAy;
        if (zAy != null) {
            this.ed = zAy.ZAy;
        }
    }

    public void JXf() {
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> value;
        ZAy zAy = this.ZAy;
        if (zAy == null) {
            return;
        }
        for (Map.Entry<String, List<com.bytedance.adsdk.ugeno.pc.pc.JXf>> entry : zAy.ZAy.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !value.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf : value) {
                    if (jXf instanceof com.bytedance.adsdk.ugeno.pc.pc.pc) {
                        jXf.ZAy(this);
                        jXf.ZAy(new Object[0]);
                    }
                }
            }
        }
    }

    public void ZAy(com.bytedance.adsdk.ugeno.core.ys ysVar) {
        this.f17238pc = ysVar;
    }

    public void ed() {
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> listZAy = ZAy("twist");
        if (listZAy == null || listZAy.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf : listZAy) {
            if (jXf != null) {
                jXf.ZAy(this);
                jXf.ZAy(new Object[0]);
            }
        }
    }

    public void pc() {
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> listZAy = ZAy("animateState");
        if (listZAy == null || listZAy.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf : listZAy) {
            if (jXf != null) {
                jXf.ZAy(this);
                jXf.ZAy(new Object[0]);
            }
        }
    }

    public void ys() {
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> listZAy = ZAy("timer");
        if (listZAy == null || listZAy.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf : listZAy) {
            if (jXf != null) {
                jXf.ZAy(this);
                jXf.ZAy(new Object[0]);
            }
        }
    }

    public void ZAy() {
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> listZAy = ZAy("shake");
        if (listZAy == null || listZAy.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf : listZAy) {
            if (jXf != null) {
                jXf.ZAy(this);
                jXf.ZAy(new Object[0]);
            }
        }
    }

    public com.bytedance.adsdk.ugeno.pc.pc.JXf ed(String str) {
        Map<String, com.bytedance.adsdk.ugeno.pc.pc.JXf> map;
        if (this.ZAy == null || TextUtils.isEmpty(str) || (map = this.ZAy.ed) == null) {
            return null;
        }
        return map.get(str);
    }

    public boolean ZAy(MotionEvent motionEvent) {
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> listZAy = ZAy("touchStart");
        if (listZAy != null && !listZAy.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf : listZAy) {
                if (jXf instanceof com.bytedance.adsdk.ugeno.pc.pc.QgL) {
                    jXf.ZAy(this);
                    jXf.ZAy(motionEvent);
                }
            }
        }
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> listZAy2 = ZAy("touchEnd");
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> listZAy3 = ZAy("tap");
        List<com.bytedance.adsdk.ugeno.pc.pc.JXf> listZAy4 = ZAy("slide");
        if (listZAy != null && !listZAy.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf2 : listZAy2) {
                if (jXf2 instanceof com.bytedance.adsdk.ugeno.pc.pc.par) {
                    jXf2.ZAy(this);
                    this.HFI = jXf2.ZAy(motionEvent);
                }
            }
        }
        if ((listZAy3 != null && !listZAy3.isEmpty()) || (listZAy4 != null && !listZAy4.isEmpty())) {
            if (this.HFI && motionEvent.getAction() == 1) {
                return true;
            }
            if (listZAy3 != null && !listZAy3.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf3 : listZAy3) {
                    if (jXf3 instanceof com.bytedance.adsdk.ugeno.pc.pc.JEb) {
                        jXf3.ZAy(this);
                        this.ys = jXf3.ZAy(motionEvent);
                    }
                }
            }
            if (this.ys) {
                return true;
            }
            if (listZAy4 != null && !listZAy4.isEmpty()) {
                for (com.bytedance.adsdk.ugeno.pc.pc.JXf jXf4 : listZAy4) {
                    if (jXf4 instanceof com.bytedance.adsdk.ugeno.pc.pc.ys) {
                        jXf4.ZAy(this);
                        return jXf4.ZAy(motionEvent);
                    }
                }
            }
            return this.ys;
        }
        return this.HFI;
    }

    private void ZAy(String str, List<HFI.ZAy> list) {
        com.bytedance.adsdk.ugeno.pc.ed.ZAy ZAy2;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (HFI.ZAy zAy : list) {
            if (zAy != null && (ZAy2 = ZAy.C0062ZAy.ZAy(this.JXf, str, zAy)) != null) {
                ZAy2.ZAy();
                ZAy2.ed();
            }
        }
    }

    public List<com.bytedance.adsdk.ugeno.pc.pc.JXf> ZAy(String str) {
        Map<String, List<com.bytedance.adsdk.ugeno.pc.pc.JXf>> map = this.ed;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.ed.get(str);
    }

    public void ZAy(String str, Object... objArr) {
        com.bytedance.adsdk.ugeno.pc.pc.JXf jXfEd = ed(str);
        if (jXfEd != null) {
            jXfEd.ZAy(this);
            jXfEd.ZAy(objArr);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pc.par
    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, List<HFI.ZAy> list) {
        com.bytedance.adsdk.ugeno.core.ys ysVar = this.f17238pc;
        if (ysVar != null) {
            ysVar.ZAy(jXf, str, list);
        }
        ZAy(str, list);
    }

    public static JEb ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str) {
        com.bytedance.adsdk.ugeno.pc.pc.JXf jXfZAy;
        if (jXf != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                ZAy zAy = new ZAy(new HashMap(), new HashMap());
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                    if (jSONObjectOptJSONObject != null && (jXfZAy = JXf.ZAy.ZAy(jXf.par().getContext(), jXf, jSONObjectOptJSONObject, jXf.QgL())) != null) {
                        if (zAy.ZAy.containsKey(jXfZAy.pc())) {
                            List<com.bytedance.adsdk.ugeno.pc.pc.JXf> list = zAy.ZAy.get(jXfZAy.pc());
                            if (list == null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(jXfZAy);
                                zAy.ZAy.put(jXfZAy.pc(), arrayList);
                            } else {
                                list.add(jXfZAy);
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(jXfZAy);
                            zAy.ZAy.put(jXfZAy.pc(), arrayList2);
                        }
                        zAy.ed.put(jXfZAy.ys(), jXfZAy);
                    }
                }
                return new JEb(jXf, zAy);
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
