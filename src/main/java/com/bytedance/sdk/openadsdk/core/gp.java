package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.applovin.impl.N;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class gp implements lU {
    private static final Map<Integer, String> JXf = new HashMap<Integer, String>(12) { // from class: com.bytedance.sdk.openadsdk.core.gp.1
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, "gaid");
            put(4, "apk-sign");
            put(5, "screen_scale");
            put(6, "app_set_id_scope");
            put(7, "app_set_id");
            put(8, "installed_source");
            put(9, "app_running_time");
            put(10, "vendor");
            put(11, "model");
            put(12, "user_agent_device");
            put(13, "user_agent_webview");
            put(14, "sys_compiling_time");
            put(15, "sec_did");
            put(16, "url");
            put(17, "X-Argus");
            put(18, "X-Ladon");
            put(19, "X-Khronos");
            put(20, "X-Gorgon");
            put(21, "pangle_m");
            put(22, "screen_height");
            put(23, "screen_width");
            put(24, "rom_version");
            put(25, "carrier_name");
            put(26, TTVideoEngineInterface.PLAY_API_KEY_OSVERSION);
            put(27, "conn_type");
            put(28, "boot");
            put(29, "feature_data");
            put(30, "t_ver");
            put(31, CampaignEx.JSON_KEY_AAB);
            put(32, "w_ver");
            put(33, "is_fold");
            put(34, "abi");
            put(35, "is_multi");
        }
    };
    String ZAy = "com.union_test.internationad";
    String ed = "8025677";

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18529pc = 0;

    public static void CjQ() {
        try {
            com.bytedance.sdk.openadsdk.uLe.JXf.JXf(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.gp.4
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    return N.e("bidding_token");
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAdManagerImpl", th.getMessage());
        }
    }

    public static void HFI() {
        try {
            com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.gp.2
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    return N.e("bidding_token");
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAdManagerImpl", th.getMessage());
        }
    }

    private boolean JEb() {
        return "TX".equals(com.bytedance.sdk.openadsdk.core.settings.TH.JA().SEt()) || TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.TH.JA().SEt());
    }

    public static void qQ() {
        try {
            com.bytedance.sdk.openadsdk.uLe.JXf.ed(new com.bytedance.sdk.openadsdk.uLe.pc() { // from class: com.bytedance.sdk.openadsdk.core.gp.3
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    return N.e("bidding_token");
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAdManagerImpl", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public String JXf() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public gp ZAy(String str) {
        JEb.ed().ZAy(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    /* JADX INFO: renamed from: ys, reason: merged with bridge method [inline-methods] */
    public gp ed(String str) {
        JEb.ed().JXf(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public lU JXf(int i7) {
        this.f18529pc = i7;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public lU ZAy(int i7) {
        JEb.ed().HFI(i7);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public lU ed(int i7) {
        JEb.ed().pc(i7);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public int pc() {
        return this.f18529pc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public lU ys(int i7) {
        JEb.ed().ys(i7);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public lU JXf(String str) {
        JEb.ed().CjQ(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public lU ZAy() {
        com.bytedance.sdk.component.utils.GEA.ZAy("PangleSDK-7502");
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.JXf.ZAy("PangleSDK-7502");
        com.bytedance.sdk.component.utils.VN.ZAy("PangleSDK-7502");
        com.bytedance.sdk.component.utils.GEA.ed();
        com.bytedance.sdk.component.qQ.ZAy.ZAy();
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.JXf.ZAy();
        com.bytedance.sdk.component.utils.VN.ZAy();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public int ed() {
        return JEb.ed().cMH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public lU pc(int i7) {
        JEb.ed().JXf(i7);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public int ys() {
        return JEb.ed().par();
    }

    private JSONObject ed(PAGBiddingRequest pAGBiddingRequest) {
        try {
            PAGBannerSize bannerSize = pAGBiddingRequest.getBannerSize();
            if (bannerSize != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("width", bannerSize.getWidth());
                if (bannerSize.getType() == 3) {
                    jSONObject.put("height", bannerSize.getMaxHeight());
                } else {
                    jSONObject.put("height", bannerSize.getHeight());
                }
                jSONObject.put("type", bannerSize.getType());
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (com.bytedance.sdk.openadsdk.core.uLe.pc().Ztl(r5) == false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a A[Catch: all -> 0x02bc, TryCatch #0 {all -> 0x02bc, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x001d, B:9:0x0023, B:11:0x0031, B:18:0x004c, B:20:0x0050, B:22:0x005a, B:24:0x005e, B:27:0x0082, B:28:0x0096, B:30:0x00b1, B:34:0x00d0, B:33:0x00bf, B:35:0x00d7, B:37:0x00ef, B:41:0x0106, B:43:0x0123, B:45:0x0130, B:46:0x0139, B:48:0x020a, B:49:0x021a, B:52:0x0236, B:54:0x0241, B:55:0x0253, B:57:0x0260, B:60:0x026d, B:62:0x0273, B:64:0x0280, B:65:0x0296, B:67:0x029c, B:68:0x029f, B:70:0x02a5, B:71:0x02b1, B:38:0x00f5, B:40:0x0101, B:14:0x003c, B:16:0x0042), top: B:75:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: all -> 0x02bc, TryCatch #0 {all -> 0x02bc, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x001d, B:9:0x0023, B:11:0x0031, B:18:0x004c, B:20:0x0050, B:22:0x005a, B:24:0x005e, B:27:0x0082, B:28:0x0096, B:30:0x00b1, B:34:0x00d0, B:33:0x00bf, B:35:0x00d7, B:37:0x00ef, B:41:0x0106, B:43:0x0123, B:45:0x0130, B:46:0x0139, B:48:0x020a, B:49:0x021a, B:52:0x0236, B:54:0x0241, B:55:0x0253, B:57:0x0260, B:60:0x026d, B:62:0x0273, B:64:0x0280, B:65:0x0296, B:67:0x029c, B:68:0x029f, B:70:0x02a5, B:71:0x02b1, B:38:0x00f5, B:40:0x0101, B:14:0x003c, B:16:0x0042), top: B:75:0x000a }] */
    @Override // com.bytedance.sdk.openadsdk.core.lU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String ZAy(com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest r19) {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.gp.ZAy(com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest):java.lang.String");
    }

    private JSONObject ZAy(JSONObject jSONObject, boolean z3) {
        JSONObject jSONObjectZAy;
        if (z3) {
            jSONObjectZAy = PangleEncryptManager.encryptType4(jSONObject, new ycf(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
            zJF.ZAy(jSONObjectZAy);
        } else {
            jSONObjectZAy = com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObject);
        }
        return jSONObjectZAy != null ? jSONObjectZAy : new JSONObject();
    }

    @Override // com.bytedance.sdk.openadsdk.core.lU
    public boolean ZAy(String str, int i7, String str2, String str3, String str4) {
        if (!this.ZAy.equals(uLe.ZAy().getPackageName()) || !this.ed.equals(JEb.ed().pc()) || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            com.bytedance.sdk.openadsdk.component.reward.cMH.ZAy(str, i7, str2, str3, str4);
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }
}
