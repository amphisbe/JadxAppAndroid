package com.pgl.ssdk.ces.out;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class PglSSConfig {
    public static final int COLLECT_MODE_DEFAULT = 0;
    public static final int COLLECT_MODE_ML_MINIMIZE = 1;
    public static final String CUSTOMINFO_KEY_ALLOWED_FIELDS = "fields_allowed";
    public static final String CUSTOMINFO_KEY_CHECKCLAZZ = "check_clz";
    public static final String CUSTOMINFO_KEY_IPV6 = "key_ipv6";
    public static final String CUSTOMINFO_KEY_SEC_CONFIG_STR = "sec_config";
    public static final String CUSTOMINFO_KEY_TARGET_IDC = "target-idc";
    public static final String CUSTOMINFO_KEY_TRANSFER_HOST = "key_transfer_host";
    public static final int OVREGION_TYPE_SG = 2;
    public static final int OVREGION_TYPE_UNKNOWN = -1;
    public static final int OVREGION_TYPE_VA = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f30615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f30618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Object> f30619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PglSSCallBack f30620f;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f30621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f30622b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f30623c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f30624d;

        public PglSSConfig build() {
            if (TextUtils.isEmpty(this.f30621a)) {
                return null;
            }
            return new PglSSConfig(this.f30621a, this.f30622b, this.f30623c, this.f30624d);
        }

        public Builder setAdsdkVersion(String str) {
            this.f30624d = str;
            return this;
        }

        public Builder setAppId(String str) {
            this.f30621a = str;
            return this;
        }

        public Builder setCollectMode(int i7) {
            this.f30623c = i7;
            return this;
        }

        public Builder setOVRegionType(int i7) {
            this.f30622b = i7;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getAdSdkVersion() {
        return this.f30618d;
    }

    public String getAppId() {
        return this.f30615a;
    }

    public PglSSCallBack getCallBack() {
        return this.f30620f;
    }

    public int getCollectMode() {
        return this.f30617c;
    }

    public Map<String, Object> getCustomInfo() {
        return this.f30619e;
    }

    public int getOVRegionType() {
        return this.f30616b;
    }

    public void setCallBack(PglSSCallBack pglSSCallBack) {
        this.f30620f = pglSSCallBack;
    }

    public void setCustomInfo(Map<String, Object> map) {
        this.f30619e = map;
    }

    private PglSSConfig(String str, int i7, int i9, String str2) {
        this.f30615a = str;
        this.f30616b = i7;
        this.f30617c = i9;
        this.f30618d = str2;
    }
}
