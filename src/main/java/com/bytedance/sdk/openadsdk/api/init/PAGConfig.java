package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bytedance.sdk.component.qQ.JXf.JXf;
import com.bytedance.sdk.component.utils.GEA;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.core.RMZ;
import com.bytedance.sdk.openadsdk.utils.pOH;

/* JADX INFO: loaded from: classes.dex */
public final class PAGConfig implements InitConfig {
    private static String cMH;
    private String CjQ;
    private String JEb;
    private int JXf;
    private String ZAy;
    private boolean ed;
    private String par;
    private boolean qQ;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18374pc = -1;
    private int ys = -1;
    private int HFI = 0;

    public static class Builder {
        private String[] CjQ;
        private String JEb;
        private int JXf;
        private String ZAy;
        private String cMH;
        private boolean ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private int f18375pc = -1;
        private int ys = -1;
        private int HFI = 0;
        private boolean qQ = false;
        private String par = "";

        public Builder appIcon(int i7) {
            this.JXf = i7;
            return this;
        }

        public Builder appId(String str) {
            this.ZAy = str;
            return this;
        }

        public PAGConfig build() {
            PAGConfig pAGConfig = new PAGConfig();
            pAGConfig.ed(this.ZAy);
            pAGConfig.ZAy(this.JXf);
            pAGConfig.pc(this.HFI);
            pAGConfig.ed(this.qQ);
            pAGConfig.ed(this.f18375pc);
            pAGConfig.JXf(this.ys);
            pAGConfig.ZAy(this.ed);
            pAGConfig.JXf(this.JEb);
            pAGConfig.ZAy(this.cMH);
            pAGConfig.pc(this.par);
            return pAGConfig;
        }

        public Builder debugLog(boolean z3) {
            this.ed = z3;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.CjQ = strArr;
            return this;
        }

        public Builder setAdxId(String str) {
            this.par = str;
            return this;
        }

        public Builder setGDPRConsent(int i7) {
            this.f18375pc = i7;
            return this;
        }

        public Builder setPAConsent(int i7) {
            if (i7 == 0 || i7 == 1) {
                this.ys = i7;
            } else {
                this.ys = -2;
            }
            return this;
        }

        public Builder setPackageName(String str) {
            this.JEb = str;
            return this;
        }

        public Builder setUserData(String str) {
            this.cMH = str;
            return this;
        }

        public Builder supportMultiProcess(boolean z3) {
            this.qQ = z3;
            return this;
        }

        public Builder titleBarTheme(int i7) {
            this.HFI = i7;
            return this;
        }

        public Builder useTextureView(boolean z3) {
            return this;
        }
    }

    public static void debugLog(boolean z3) {
        if (RMZ.ZAy() != null) {
            if (z3) {
                RMZ.ZAy().JXf(1);
                RMZ.ZAy().ZAy();
                return;
            }
            RMZ.ZAy().JXf(0);
            JXf.ZAy(JXf.ZAy.OFF);
            GEA.JXf();
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.JXf.ed();
            VN.ed();
        }
    }

    public static int getGDPRConsent() {
        if (!pOH.JEb("getGdpr")) {
            return -1;
        }
        int iEd = RMZ.ZAy().ed();
        if (iEd == 1) {
            return 0;
        }
        if (iEd == 0) {
            return 1;
        }
        return iEd;
    }

    public static int getPAConsent() {
        if (pOH.JEb("getPAConsent")) {
            return RMZ.ZAy().ys();
        }
        return -1;
    }

    public static void setAppIconId(int i7) {
        if (RMZ.ZAy() != null) {
            RMZ.ZAy().pc(i7);
        }
    }

    public static void setGDPRConsent(int i7) {
        pOH.JEb("setGdpr");
        if (i7 < -1 || i7 > 1) {
            i7 = -1;
        }
        RMZ.ZAy().ed(i7);
    }

    public static void setPAConsent(int i7) {
        if (pOH.JEb("setPAConsent")) {
            if (i7 == 1 || i7 == 0) {
                RMZ.ZAy().ys(i7);
            } else {
                RMZ.ZAy().ys(-2);
            }
        }
    }

    public static void setPackageName(String str) {
        cMH = str;
    }

    public static void setUserData(String str) {
        if (RMZ.ZAy() != null) {
            RMZ.ZAy().ed(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAdxId() {
        return this.par;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getAppIconId() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAppId() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getData() {
        return this.JEb;
    }

    public boolean getDebugLog() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getGdpr() {
        return this.f18374pc;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getPA() {
        return this.ys;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getPackageName() {
        return TextUtils.isEmpty(this.CjQ) ? cMH : this.CjQ;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getTitleBarTheme() {
        return this.HFI;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isSupportMultiProcess() {
        return this.qQ;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isUseTextureView() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf(int i7) {
        this.ys = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc(int i7) {
        this.HFI = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf(String str) {
        this.CjQ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str) {
        this.JEb = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(String str) {
        this.ZAy = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc(String str) {
        this.par = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(boolean z3) {
        this.ed = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(int i7) {
        if (i7 < -1 || i7 > 1) {
            i7 = -1;
        }
        this.f18374pc = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7) {
        this.JXf = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(boolean z3) {
        this.qQ = z3;
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(z3);
    }
}
