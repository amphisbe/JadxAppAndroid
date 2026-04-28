package com.bytedance.sdk.openadsdk.GEA.ZAy;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.GEA.ZAy.pc;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc<T extends pc> implements JXf {
    private String JEb;
    private String JXf;
    private String QgL;
    private String ZAy;
    private String cMH;
    private String ed;
    private String par;
    private String qQ;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final String f18301pc = BuildConfig.VERSION_NAME;
    private long ys = System.currentTimeMillis() / 1000;
    private int HFI = 0;
    private int CjQ = 0;

    private JSONObject GEA() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, pOH.HFI());
            jSONObject.put("ua", pOH.pc());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private T NJ() {
        return this;
    }

    public static pc<pc> ed() {
        return new pc<>();
    }

    public long CjQ() {
        return this.ys;
    }

    public String HFI() {
        return this.JXf;
    }

    public int JEb() {
        return this.HFI;
    }

    public String JXf() {
        return this.ZAy;
    }

    public String QgL() {
        return this.JEb;
    }

    public String TH() {
        return this.cMH;
    }

    @Override // com.bytedance.sdk.openadsdk.GEA.ZAy.JXf
    public JSONObject ZAy() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_sdk_version", qQ());
            jSONObject2.put("app_version", pOH.CjQ());
            jSONObject2.put(CampaignEx.JSON_KEY_TIMESTAMP, CjQ());
            jSONObject2.put("conn_type", YF.ed(uLe.ZAy()));
            jSONObject2.put("appid", TextUtils.isEmpty(JEb.ed().pc()) ? "" : JEb.ed().pc());
            jSONObject2.put("device_info", GEA());
            if (!TextUtils.isEmpty(JXf())) {
                jSONObject2.put("type", JXf());
            }
            jSONObject2.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, par());
            if (!TextUtils.isEmpty(QgL())) {
                jSONObject2.put("error_msg", QgL());
            }
            if (!TextUtils.isEmpty(ys())) {
                jSONObject2.put("rit", ys());
            }
            if (!TextUtils.isEmpty(HFI())) {
                jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, HFI());
            }
            if (JEb() > 0) {
                jSONObject2.put("adtype", JEb());
            }
            if (!TextUtils.isEmpty(cMH())) {
                jSONObject2.put("req_id", cMH());
            }
            if (!TextUtils.isEmpty(TH())) {
                jSONObject2.put(GearStrategyConsts.EV_EXTRA_INFO, TH());
            }
            String strPc = pc();
            if (TextUtils.isEmpty(strPc)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(strPc);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONObject.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject2.put("event_extra", jSONObject.toString());
            } else if (!TextUtils.isEmpty(strPc)) {
                jSONObject2.put("event_extra", strPc);
            }
            if (!TextUtils.isEmpty(bzE())) {
                jSONObject2.put("duration", bzE());
            }
        } catch (Throwable th) {
            VN.JXf("LogStatsBase", th.getMessage());
        }
        return jSONObject2;
    }

    public String bzE() {
        return this.QgL;
    }

    public String cMH() {
        return this.qQ;
    }

    public int par() {
        return this.CjQ;
    }

    public String pc() {
        return this.par;
    }

    public String qQ() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    public String ys() {
        return this.ed;
    }

    public T CjQ(String str) {
        this.QgL = str;
        return (T) NJ();
    }

    public T HFI(String str) {
        this.JEb = str;
        return (T) NJ();
    }

    public T JXf(String str) {
        this.ed = str;
        return (T) NJ();
    }

    public T ed(String str) {
        this.par = str;
        return (T) NJ();
    }

    public T pc(String str) {
        this.JXf = str;
        return (T) NJ();
    }

    public T qQ(String str) {
        this.cMH = str;
        return (T) NJ();
    }

    public T ys(String str) {
        this.qQ = str;
        return (T) NJ();
    }

    public T ed(int i7) {
        this.CjQ = i7;
        return (T) NJ();
    }

    public T ZAy(String str) {
        this.ZAy = str;
        return (T) NJ();
    }

    public T ZAy(int i7) {
        this.HFI = i7;
        return (T) NJ();
    }
}
