package com.kuaishou.security.kste.logic.model;

import com.kuaishou.security.kste.logic.model.StartupConfigEntry;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoValue_StartupConfigEntry_BitcodeConfigBean extends StartupConfigEntry.BitcodeConfigBean {
    public final int needUpdate;

    public final class Builder extends StartupConfigEntry.BitcodeConfigBean.Builder {
        public Integer needUpdate;

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.BitcodeConfigBean.Builder
        public StartupConfigEntry.BitcodeConfigBean build() {
            String str = this.needUpdate == null ? " needUpdate" : "";
            if (str.isEmpty()) {
                return new AutoValue_StartupConfigEntry_BitcodeConfigBean(this.needUpdate.intValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        }

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.BitcodeConfigBean.Builder
        public StartupConfigEntry.BitcodeConfigBean.Builder needUpdate(int i7) {
            this.needUpdate = Integer.valueOf(i7);
            return this;
        }
    }

    public AutoValue_StartupConfigEntry_BitcodeConfigBean(int i7) {
        this.needUpdate = i7;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof StartupConfigEntry.BitcodeConfigBean) && this.needUpdate == ((StartupConfigEntry.BitcodeConfigBean) obj).needUpdate();
    }

    public int hashCode() {
        return this.needUpdate ^ 1000003;
    }

    @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.BitcodeConfigBean
    public int needUpdate() {
        return this.needUpdate;
    }

    public String toString() {
        return AbstractC3879d.p(new StringBuilder("BitcodeConfigBean{needUpdate="), this.needUpdate, "}");
    }
}
