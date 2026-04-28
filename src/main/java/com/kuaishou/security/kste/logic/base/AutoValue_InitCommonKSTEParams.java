package com.kuaishou.security.kste.logic.base;

import android.content.Context;
import com.kuaishou.security.kste.export.IKSTECallback;
import com.kuaishou.security.kste.logic.base.InitCommonKSTEParams;
import com.kuaishou.security.kste.logic.base.KSTEContext;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoValue_InitCommonKSTEParams extends InitCommonKSTEParams {
    public final String appKPN;
    public final String appVer;
    public final String appkey;
    public final Context context;
    public final String did;
    public final IKSTECallback initCallback;
    public final KSTEContext.Mode initMode;
    public final String userId;

    public final class Builder extends InitCommonKSTEParams.Builder {
        public String appKPN;
        public String appVer;
        public String appkey;
        public Context context;
        public String did;
        public IKSTECallback initCallback;
        public KSTEContext.Mode initMode;
        public String userId;

        public Builder() {
        }

        @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams.Builder
        public InitCommonKSTEParams.Builder appKPN(String str) {
            if (str == null) {
                throw new NullPointerException("Null appKPN");
            }
            this.appKPN = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams.Builder
        public InitCommonKSTEParams.Builder appVer(String str) {
            if (str == null) {
                throw new NullPointerException("Null appVer");
            }
            this.appVer = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams.Builder
        public InitCommonKSTEParams.Builder appkey(String str) {
            if (str == null) {
                throw new NullPointerException("Null appkey");
            }
            this.appkey = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams.Builder
        public InitCommonKSTEParams autoBuild() {
            String strM = this.context == null ? " context" : "";
            if (this.appkey == null) {
                strM = AbstractC3879d.m(strM, " appkey");
            }
            if (this.initCallback == null) {
                strM = AbstractC3879d.m(strM, " initCallback");
            }
            if (this.did == null) {
                strM = AbstractC3879d.m(strM, " did");
            }
            if (this.userId == null) {
                strM = AbstractC3879d.m(strM, " userId");
            }
            if (this.appVer == null) {
                strM = AbstractC3879d.m(strM, " appVer");
            }
            if (this.appKPN == null) {
                strM = AbstractC3879d.m(strM, " appKPN");
            }
            if (this.initMode == null) {
                strM = AbstractC3879d.m(strM, " initMode");
            }
            if (strM.isEmpty()) {
                return new AutoValue_InitCommonKSTEParams(this.context, this.appkey, this.initCallback, this.did, this.userId, this.appVer, this.appKPN, this.initMode);
            }
            throw new IllegalStateException("Missing required properties:".concat(strM));
        }

        @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams.Builder
        public InitCommonKSTEParams.Builder context(Context context) {
            if (context == null) {
                throw new NullPointerException("Null context");
            }
            this.context = context;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams.Builder
        public InitCommonKSTEParams.Builder did(String str) {
            if (str == null) {
                throw new NullPointerException("Null did");
            }
            this.did = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams.Builder
        public InitCommonKSTEParams.Builder initCallback(IKSTECallback iKSTECallback) {
            if (iKSTECallback == null) {
                throw new NullPointerException("Null initCallback");
            }
            this.initCallback = iKSTECallback;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams.Builder
        public InitCommonKSTEParams.Builder initMode(KSTEContext.Mode mode) {
            if (mode == null) {
                throw new NullPointerException("Null initMode");
            }
            this.initMode = mode;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams.Builder
        public InitCommonKSTEParams.Builder userId(String str) {
            if (str == null) {
                throw new NullPointerException("Null userId");
            }
            this.userId = str;
            return this;
        }

        public Builder(InitCommonKSTEParams initCommonKSTEParams) {
            this.context = initCommonKSTEParams.context();
            this.appkey = initCommonKSTEParams.appkey();
            this.initCallback = initCommonKSTEParams.initCallback();
            this.did = initCommonKSTEParams.did();
            this.userId = initCommonKSTEParams.userId();
            this.appVer = initCommonKSTEParams.appVer();
            this.appKPN = initCommonKSTEParams.appKPN();
            this.initMode = initCommonKSTEParams.initMode();
        }
    }

    public AutoValue_InitCommonKSTEParams(Context context, String str, IKSTECallback iKSTECallback, String str2, String str3, String str4, String str5, KSTEContext.Mode mode) {
        this.context = context;
        this.appkey = str;
        this.initCallback = iKSTECallback;
        this.did = str2;
        this.userId = str3;
        this.appVer = str4;
        this.appKPN = str5;
        this.initMode = mode;
    }

    @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams
    public String appKPN() {
        return this.appKPN;
    }

    @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams
    public String appVer() {
        return this.appVer;
    }

    @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams
    public String appkey() {
        return this.appkey;
    }

    @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams
    public Context context() {
        return this.context;
    }

    @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams
    public String did() {
        return this.did;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InitCommonKSTEParams)) {
            return false;
        }
        InitCommonKSTEParams initCommonKSTEParams = (InitCommonKSTEParams) obj;
        return this.context.equals(initCommonKSTEParams.context()) && this.appkey.equals(initCommonKSTEParams.appkey()) && this.initCallback.equals(initCommonKSTEParams.initCallback()) && this.did.equals(initCommonKSTEParams.did()) && this.userId.equals(initCommonKSTEParams.userId()) && this.appVer.equals(initCommonKSTEParams.appVer()) && this.appKPN.equals(initCommonKSTEParams.appKPN()) && this.initMode.equals(initCommonKSTEParams.initMode());
    }

    public int hashCode() {
        return ((((((((((((((this.context.hashCode() ^ 1000003) * 1000003) ^ this.appkey.hashCode()) * 1000003) ^ this.initCallback.hashCode()) * 1000003) ^ this.did.hashCode()) * 1000003) ^ this.userId.hashCode()) * 1000003) ^ this.appVer.hashCode()) * 1000003) ^ this.appKPN.hashCode()) * 1000003) ^ this.initMode.hashCode();
    }

    @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams
    public IKSTECallback initCallback() {
        return this.initCallback;
    }

    @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams
    public KSTEContext.Mode initMode() {
        return this.initMode;
    }

    @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams
    public InitCommonKSTEParams.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "InitCommonKSTEParams{context=" + this.context + ", appkey=" + this.appkey + ", initCallback=" + this.initCallback + ", did=" + this.did + ", userId=" + this.userId + ", appVer=" + this.appVer + ", appKPN=" + this.appKPN + ", initMode=" + this.initMode + "}";
    }

    @Override // com.kuaishou.security.kste.logic.base.InitCommonKSTEParams
    public String userId() {
        return this.userId;
    }
}
