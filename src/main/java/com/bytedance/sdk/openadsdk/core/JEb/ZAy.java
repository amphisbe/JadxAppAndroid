package com.bytedance.sdk.openadsdk.core.JEb;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.QgL;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.pc.pc;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.MBridgeConstans;
import com.pgl.ssdk.ces.out.PglSSCallBack;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class ZAy {
    private PglSSManager ZAy;
    private volatile boolean ed;
    private volatile boolean JXf = true;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private volatile boolean f18478pc = false;

    public ZAy() {
        ZAy();
    }

    private boolean CjQ() {
        if (!this.ed && this.JXf) {
            ZAy();
        }
        return this.ed;
    }

    private void JEb() {
        if (this.ZAy == null) {
            this.ZAy = PglSSManager.getInstance();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Class cMH() {
        try {
            this.JXf = true;
        } catch (Throwable unused) {
            this.JXf = false;
        }
        return PglSSManager.class;
    }

    public long HFI() {
        if (!CjQ()) {
            return 0L;
        }
        JEb();
        PglSSManager pglSSManager = this.ZAy;
        if (pglSSManager != null) {
            return pglSSManager.getECForBidding();
        }
        return 0L;
    }

    public void JXf() {
        if (CjQ()) {
            JEb();
            if (this.ZAy != null) {
                bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.JEb.ZAy.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            HashMap map = new HashMap();
                            map.put(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ, uLe.pc().pf());
                            ZAy.this.ZAy.setCustomInfo(map);
                        } catch (Throwable th) {
                            VN.JXf("MSSdkImpl", "setCustomInfo", th.getMessage());
                        }
                    }
                });
            }
        }
    }

    public boolean ed() {
        return this.ed;
    }

    public String pc() {
        if (!CjQ()) {
            return "";
        }
        JEb();
        PglSSManager pglSSManager = this.ZAy;
        return pglSSManager != null ? pglSSManager.getToken() : "";
    }

    public int qQ() {
        if (this.JXf) {
            return PglSSManager.getInitStatus();
        }
        return 5;
    }

    public String ys() {
        if (!CjQ()) {
            return "";
        }
        JEb();
        PglSSManager pglSSManager = this.ZAy;
        return pglSSManager != null ? pglSSManager.getSofChara() : "";
    }

    public synchronized void ZAy() {
        if (!this.ed) {
            try {
                Context contextZAy = uLe.ZAy();
                String strPc = JEb.ed().pc();
                if (TextUtils.isEmpty(strPc)) {
                    strPc = JEb.ZAy(MBridgeConstans.APP_ID, Long.MAX_VALUE);
                }
                if (TextUtils.isEmpty(strPc)) {
                    return;
                }
                String strZAy = QgL.ZAy(contextZAy);
                String strEd = com.bytedance.sdk.openadsdk.blP.ZAy.ed.ZAy.ZAy().ed();
                PglSSConfig pglSSConfigBuild = PglSSConfig.builder().setAppId(strPc).setOVRegionType(2).setAdsdkVersion(BuildConfig.VERSION_NAME).build();
                String strEd2 = pc.ed("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(strEd2)) {
                    map.put(PglSSConfig.CUSTOMINFO_KEY_IPV6, strEd2);
                }
                Set<String> setNsT = TH.JA().nsT();
                if (setNsT != null && !setNsT.isEmpty()) {
                    map.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, setNsT);
                }
                String strYF = pOH.YF();
                if (!TextUtils.isEmpty(strYF)) {
                    map.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, strYF);
                }
                map.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, TH.JA().NfI());
                String strZAy2 = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, "");
                if (!TextUtils.isEmpty(strZAy2)) {
                    map.put(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, strZAy2);
                }
                pglSSConfigBuild.setCustomInfo(map);
                pglSSConfigBuild.setCallBack(new PglSSCallBack() { // from class: com.bytedance.sdk.openadsdk.core.JEb.ZAy.1
                    @Override // com.pgl.ssdk.ces.out.PglSSCallBack
                    public void reportSoftDecData(final String str, final String str2) {
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(str, false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.core.JEb.ZAy.1.1
                            @Override // com.bytedance.sdk.openadsdk.GEA.ed
                            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy(str).ed(str2);
                            }
                        });
                    }
                });
                PglSSManager.init(contextZAy, pglSSConfigBuild, null, null, strZAy, strEd);
                JEb();
                this.ed = true;
            } catch (Throwable unused) {
                cMH();
                this.ed = false;
            }
            try {
                if (this.JXf) {
                    JXf(PglSSManager.getLoadError());
                }
            } catch (Throwable th) {
                VN.JXf("mssdk", th.getMessage());
            }
        }
    }

    public void ed(String str) {
        if (CjQ()) {
            JEb();
            PglSSManager pglSSManager = this.ZAy;
            if (pglSSManager != null) {
                pglSSManager.setDeviceId(str);
            }
        }
    }

    private void JXf(final String str) {
        if (this.f18478pc || TextUtils.isEmpty(str)) {
            return;
        }
        uLe.ys().ZAy(new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.core.JEb.ZAy.4
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("secsdk_init_error").ed(str);
            }
        }, false);
        this.f18478pc = true;
    }

    public void ZAy(String str) {
        if (CjQ()) {
            JEb();
            PglSSManager pglSSManager = this.ZAy;
            if (pglSSManager != null) {
                pglSSManager.setGaid(str);
            }
        }
    }

    public void ZAy(final Map<String, Object> map) {
        if (CjQ()) {
            JEb();
            if (this.ZAy != null) {
                bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.JEb.ZAy.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ZAy.this.ZAy.setCustomInfo(map);
                        } catch (Throwable th) {
                            VN.JXf("MSSdkImpl", "setCustomInfo", th.getMessage());
                        }
                    }
                });
            }
        }
    }

    public void ZAy(String str, Map<String, Object> map) {
        if (CjQ()) {
            JEb();
            PglSSManager pglSSManager = this.ZAy;
            if (pglSSManager != null) {
                pglSSManager.reportNow(str, map);
            }
        }
    }

    public void ZAy(MotionEvent motionEvent) {
        if (ed()) {
            JEb();
            PglSSManager pglSSManager = this.ZAy;
            if (pglSSManager != null) {
                pglSSManager.checkEventVirtual(motionEvent);
            }
        }
    }

    public Map<String, String> ZAy(String str, byte[] bArr) {
        Map<String, String> featureHash;
        return (!CjQ() || (featureHash = this.ZAy.getFeatureHash(str, bArr)) == null) ? new HashMap() : featureHash;
    }
}
