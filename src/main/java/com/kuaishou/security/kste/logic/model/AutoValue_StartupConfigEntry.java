package com.kuaishou.security.kste.logic.model;

import com.kuaishou.security.kste.logic.model.StartupConfigEntry;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoValue_StartupConfigEntry extends StartupConfigEntry {
    public final StartupConfigEntry.BitcodeConfigBean bitcodeConfig;
    public final String configPolicy;
    public final StartupConfigEntry.InterpreterConfigBean interpreterConfig;

    public final class Builder extends StartupConfigEntry.Builder {
        public StartupConfigEntry.BitcodeConfigBean bitcodeConfig;
        public String configPolicy;
        public StartupConfigEntry.InterpreterConfigBean interpreterConfig;

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.Builder
        public StartupConfigEntry.Builder bitcodeConfig(StartupConfigEntry.BitcodeConfigBean bitcodeConfigBean) {
            if (bitcodeConfigBean == null) {
                throw new NullPointerException("Null bitcodeConfig");
            }
            this.bitcodeConfig = bitcodeConfigBean;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.Builder
        public StartupConfigEntry build() {
            String strM = this.configPolicy == null ? " configPolicy" : "";
            if (this.bitcodeConfig == null) {
                strM = AbstractC3879d.m(strM, " bitcodeConfig");
            }
            if (this.interpreterConfig == null) {
                strM = AbstractC3879d.m(strM, " interpreterConfig");
            }
            if (strM.isEmpty()) {
                return new AutoValue_StartupConfigEntry(this.configPolicy, this.bitcodeConfig, this.interpreterConfig);
            }
            throw new IllegalStateException("Missing required properties:".concat(strM));
        }

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.Builder
        public StartupConfigEntry.Builder configPolicy(String str) {
            if (str == null) {
                throw new NullPointerException("Null configPolicy");
            }
            this.configPolicy = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry.Builder
        public StartupConfigEntry.Builder interpreterConfig(StartupConfigEntry.InterpreterConfigBean interpreterConfigBean) {
            if (interpreterConfigBean == null) {
                throw new NullPointerException("Null interpreterConfig");
            }
            this.interpreterConfig = interpreterConfigBean;
            return this;
        }
    }

    public AutoValue_StartupConfigEntry(String str, StartupConfigEntry.BitcodeConfigBean bitcodeConfigBean, StartupConfigEntry.InterpreterConfigBean interpreterConfigBean) {
        this.configPolicy = str;
        this.bitcodeConfig = bitcodeConfigBean;
        this.interpreterConfig = interpreterConfigBean;
    }

    @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry
    public StartupConfigEntry.BitcodeConfigBean bitcodeConfig() {
        return this.bitcodeConfig;
    }

    @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry
    public String configPolicy() {
        return this.configPolicy;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StartupConfigEntry)) {
            return false;
        }
        StartupConfigEntry startupConfigEntry = (StartupConfigEntry) obj;
        return this.configPolicy.equals(startupConfigEntry.configPolicy()) && this.bitcodeConfig.equals(startupConfigEntry.bitcodeConfig()) && this.interpreterConfig.equals(startupConfigEntry.interpreterConfig());
    }

    public int hashCode() {
        return ((((this.configPolicy.hashCode() ^ 1000003) * 1000003) ^ this.bitcodeConfig.hashCode()) * 1000003) ^ this.interpreterConfig.hashCode();
    }

    @Override // com.kuaishou.security.kste.logic.model.StartupConfigEntry
    public StartupConfigEntry.InterpreterConfigBean interpreterConfig() {
        return this.interpreterConfig;
    }

    public String toString() {
        return "StartupConfigEntry{configPolicy=" + this.configPolicy + ", bitcodeConfig=" + this.bitcodeConfig + ", interpreterConfig=" + this.interpreterConfig + "}";
    }
}
