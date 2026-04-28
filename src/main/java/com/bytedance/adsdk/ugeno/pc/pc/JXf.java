package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.pc.HFI;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class JXf {
    protected String CjQ;
    protected String HFI;
    protected String JEb;
    protected com.bytedance.adsdk.ugeno.pc.HFI JXf;
    protected com.bytedance.adsdk.ugeno.pc.par ZAy;
    protected Context cMH;
    protected com.bytedance.adsdk.ugeno.ed.JXf ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected HFI.ZAy f17240pc;
    protected String qQ;
    protected Map<String, String> ys;

    public static class ZAy {
        public static JXf ZAy(Context context, com.bytedance.adsdk.ugeno.ed.JXf jXf, JSONObject jSONObject, JSONObject jSONObject2) {
            com.bytedance.adsdk.ugeno.pc.HFI hfiZAy;
            HFI.ZAy ZAy;
            if (jXf == null || jSONObject == null || (hfiZAy = com.bytedance.adsdk.ugeno.pc.HFI.ZAy(jSONObject, jSONObject2)) == null || (ZAy = hfiZAy.ZAy()) == null) {
                return null;
            }
            String strZAy = ZAy.ZAy();
            if (TextUtils.equals(strZAy, "custom")) {
                pc pcVar = new pc(context);
                pcVar.ZAy(jXf);
                pcVar.ZAy(hfiZAy);
                pcVar.JXf();
                return pcVar;
            }
            com.bytedance.adsdk.ugeno.pc.qQ qQVarZAy = (TextUtils.isEmpty(strZAy) || TextUtils.equals(strZAy, "global")) ? com.bytedance.adsdk.ugeno.pc.cMH.ZAy(ZAy.ed()) : com.bytedance.adsdk.ugeno.pc.cMH.ZAy(ZAy.ys());
            if (qQVarZAy == null) {
                return null;
            }
            JXf jXfZAy = qQVarZAy.ZAy(context);
            jXfZAy.ZAy(jXf);
            jXfZAy.ZAy(hfiZAy);
            jXfZAy.JXf();
            return jXfZAy;
        }
    }

    public JXf(Context context) {
        this.cMH = context;
    }

    public void JXf() {
        this.f17240pc = this.JXf.ZAy();
        com.bytedance.adsdk.ugeno.pc.HFI hfi = this.JXf;
        if (hfi == null) {
            return;
        }
        HFI.ZAy ZAy2 = hfi.ZAy();
        this.f17240pc = ZAy2;
        if (ZAy2 == null) {
            return;
        }
        this.ys = ZAy2.JXf();
        this.HFI = this.f17240pc.ed();
        this.qQ = this.f17240pc.ZAy();
        this.CjQ = this.f17240pc.pc();
        this.JEb = this.f17240pc.ys();
    }

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        this.ed = jXf;
    }

    public abstract boolean ZAy(Object... objArr);

    public String pc() {
        return this.HFI;
    }

    public String ys() {
        return this.CjQ;
    }

    public void ZAy(com.bytedance.adsdk.ugeno.pc.HFI hfi) {
        this.JXf = hfi;
    }

    public void ZAy(com.bytedance.adsdk.ugeno.pc.par parVar) {
        this.ZAy = parVar;
    }
}
