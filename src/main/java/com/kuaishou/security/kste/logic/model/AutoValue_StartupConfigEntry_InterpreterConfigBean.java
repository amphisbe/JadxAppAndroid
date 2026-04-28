package com.kuaishou.security.kste.logic.model;

import com.kuaishou.security.kste.logic.model.StartupConfigEntry;
import com.mbridge.msdk.video.bt.component.e;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoValue_StartupConfigEntry_InterpreterConfigBean extends StartupConfigEntry.InterpreterConfigBean {
    public final String interpreterCdn;
    public final String interpreterMd5;
    public final String interpreterVer;
    public final int needUpdate;

    public final class Builder extends StartupConfigEntry.InterpreterConfigBean.Builder {
        public String interpreterCdn;
        public String interpreterMd5;
        public String interpreterVer;
        public Integer needUpdate;

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.InterpreterConfigBean.Builder
        public StartupConfigEntry.InterpreterConfigBean build() {
            String strM = this.needUpdate == null ? " needUpdate" : "";
            if (this.interpreterVer == null) {
                strM = AbstractC3879d.m(strM, " interpreterVer");
            }
            if (this.interpreterCdn == null) {
                strM = AbstractC3879d.m(strM, " interpreterCdn");
            }
            if (this.interpreterMd5 == null) {
                strM = AbstractC3879d.m(strM, " interpreterMd5");
            }
            if (strM.isEmpty()) {
                return new AutoValue_StartupConfigEntry_InterpreterConfigBean(this.needUpdate.intValue(), this.interpreterVer, this.interpreterCdn, this.interpreterMd5);
            }
            throw new IllegalStateException("Missing required properties:".concat(strM));
        }

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.InterpreterConfigBean.Builder
        public StartupConfigEntry.InterpreterConfigBean.Builder interpreterCdn(String str) {
            if (str == null) {
                throw new NullPointerException("Null interpreterCdn");
            }
            this.interpreterCdn = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.InterpreterConfigBean.Builder
        public StartupConfigEntry.InterpreterConfigBean.Builder interpreterMd5(String str) {
            if (str == null) {
                throw new NullPointerException("Null interpreterMd5");
            }
            this.interpreterMd5 = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.InterpreterConfigBean.Builder
        public StartupConfigEntry.InterpreterConfigBean.Builder interpreterVer(String str) {
            if (str == null) {
                throw new NullPointerException("Null interpreterVer");
            }
            this.interpreterVer = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.InterpreterConfigBean.Builder
        public StartupConfigEntry.InterpreterConfigBean.Builder needUpdate(int i7) {
            this.needUpdate = Integer.valueOf(i7);
            return this;
        }
    }

    public AutoValue_StartupConfigEntry_InterpreterConfigBean(int i7, String str, String str2, String str3) {
        this.needUpdate = i7;
        this.interpreterVer = str;
        this.interpreterCdn = str2;
        this.interpreterMd5 = str3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StartupConfigEntry.InterpreterConfigBean)) {
            return false;
        }
        StartupConfigEntry.InterpreterConfigBean interpreterConfigBean = (StartupConfigEntry.InterpreterConfigBean) obj;
        return this.needUpdate == interpreterConfigBean.needUpdate() && this.interpreterVer.equals(interpreterConfigBean.interpreterVer()) && this.interpreterCdn.equals(interpreterConfigBean.interpreterCdn()) && this.interpreterMd5.equals(interpreterConfigBean.interpreterMd5());
    }

    public int hashCode() {
        return ((((((this.needUpdate ^ 1000003) * 1000003) ^ this.interpreterVer.hashCode()) * 1000003) ^ this.interpreterCdn.hashCode()) * 1000003) ^ this.interpreterMd5.hashCode();
    }

    @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.InterpreterConfigBean
    public String interpreterCdn() {
        return this.interpreterCdn;
    }

    @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.InterpreterConfigBean
    public String interpreterMd5() {
        return this.interpreterMd5;
    }

    @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.InterpreterConfigBean
    public String interpreterVer() {
        return this.interpreterVer;
    }

    @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.InterpreterConfigBean
    public int needUpdate() {
        return this.needUpdate;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("InterpreterConfigBean{needUpdate=");
        sb2.append(this.needUpdate);
        sb2.append(", interpreterVer=");
        sb2.append(this.interpreterVer);
        sb2.append(", interpreterCdn=");
        sb2.append(this.interpreterCdn);
        sb2.append(", interpreterMd5=");
        return e.i(sb2, this.interpreterMd5, "}");
    }
}
