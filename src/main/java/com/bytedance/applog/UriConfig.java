package com.bytedance.applog;

import com.bytedance.applog.util.UriConstants;
import com.mbridge.msdk.video.bt.component.e;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class UriConfig {
    public static final String DOMAIN_BUSINESS = "https://log-api.oceanengine.com";
    public static final String PATH_AB = "/service/2/abtest_config/";
    public static final String PATH_ACTIVE = "/service/2/app_alert_check/";
    public static final String PATH_ALINK_ATTRIBUTION = "/service/2/attribution_data";
    public static final String PATH_ALINK_QUERY = "/service/2/alink_data";
    public static final String PATH_CONFIG = "/service/2/log_settings/";
    public static final String PATH_DEVICE_UPDATE = "/service/2/device_update";
    public static final String PATH_ID_BIND = "/service/2/id_bind";
    public static final String PATH_PROFILE = "/service/2/profile/";
    public static final String PATH_REGISTER = "/service/2/device_register/";
    public static final String PATH_SEND = "/service/2/app_log/";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f17338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17343i;
    public String j;
    public String k;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f17344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f17345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f17346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String[] f17347d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f17348e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f17349f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f17350g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f17351h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f17352i;
        public String j;
        public String k;

        public UriConfig build() {
            return new UriConfig(this, null);
        }

        public Builder setALinkAttributionUri(String str) {
            this.j = str;
            return this;
        }

        public Builder setALinkQueryUri(String str) {
            this.f17352i = str;
            return this;
        }

        public Builder setAbUri(String str) {
            this.f17349f = str;
            return this;
        }

        public Builder setActiveUri(String str) {
            this.f17346c = str;
            return this;
        }

        public Builder setBusinessUri(String str) {
            this.f17351h = str;
            return this;
        }

        public Builder setIDBindUri(String str) {
            this.k = str;
            return this;
        }

        public Builder setProfileUri(String str) {
            this.f17350g = str;
            return this;
        }

        public Builder setRegisterUri(String str) {
            this.f17344a = str;
            return this;
        }

        public Builder setReportOaidUri(String str) {
            this.f17345b = str;
            return this;
        }

        public Builder setSendUris(String[] strArr) {
            this.f17347d = strArr;
            return this;
        }

        public Builder setSettingUri(String str) {
            this.f17348e = str;
            return this;
        }
    }

    public /* synthetic */ UriConfig(Builder builder, a aVar) {
        this.f17335a = builder.f17344a;
        this.f17336b = builder.f17345b;
        this.f17337c = builder.f17346c;
        this.f17338d = builder.f17347d;
        this.f17339e = builder.f17348e;
        this.f17340f = builder.f17349f;
        this.f17341g = builder.f17350g;
        this.f17342h = builder.f17351h;
        this.f17343i = builder.f17352i;
        this.j = builder.j;
        this.k = builder.k;
    }

    public static UriConfig createByDomain(String str, String[] strArr) {
        Builder builder = new Builder();
        builder.setRegisterUri(str + PATH_REGISTER).setReportOaidUri(str + PATH_DEVICE_UPDATE).setActiveUri(str + PATH_ACTIVE).setALinkAttributionUri(str + PATH_ALINK_ATTRIBUTION).setALinkQueryUri(str + PATH_ALINK_QUERY);
        if (strArr == null || strArr.length == 0) {
            builder.setSendUris(new String[]{AbstractC3879d.m(str, PATH_SEND)});
        } else {
            int length = strArr.length + 1;
            String[] strArr2 = new String[length];
            strArr2[0] = AbstractC3879d.m(str, PATH_SEND);
            for (int i7 = 1; i7 < length; i7++) {
                strArr2[i7] = e.i(new StringBuilder(), strArr[i7 - 1], PATH_SEND);
            }
            builder.setSendUris(strArr2);
        }
        builder.setSettingUri(str + PATH_CONFIG).setAbUri(str + PATH_AB).setProfileUri(str + PATH_PROFILE).setIDBindUri(str + PATH_ID_BIND);
        return builder.build();
    }

    public static UriConfig createUriConfig(int i7) {
        return UriConstants.createUriConfig(i7);
    }

    public String getAbUri() {
        return this.f17340f;
    }

    public String getActiveUri() {
        return this.f17337c;
    }

    public String getAlinkAttributionUri() {
        return this.j;
    }

    public String getAlinkQueryUri() {
        return this.f17343i;
    }

    public String getBusinessUri() {
        return this.f17342h;
    }

    public String getIDBindUri() {
        return this.k;
    }

    public String getProfileUri() {
        return this.f17341g;
    }

    public String getRegisterUri() {
        return this.f17335a;
    }

    public String getReportOaidUri() {
        return this.f17336b;
    }

    public String[] getSendUris() {
        return this.f17338d;
    }

    public String getSettingUri() {
        return this.f17339e;
    }

    public void setALinkAttributionUri(String str) {
        this.j = str;
    }

    public void setALinkQueryUri(String str) {
        this.f17343i = str;
    }

    public void setAbUri(String str) {
        this.f17340f = str;
    }

    public void setActiveUri(String str) {
        this.f17337c = str;
    }

    public void setBusinessUri(String str) {
        this.f17342h = str;
    }

    public void setProfileUri(String str) {
        this.f17341g = str;
    }

    public void setRegisterUri(String str) {
        this.f17335a = str;
    }

    public void setReportOaidUri(String str) {
        this.f17336b = str;
    }

    public void setSendUris(String[] strArr) {
        this.f17338d = strArr;
    }

    public void setSettingUri(String str) {
        this.f17339e = str;
    }
}
