package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.C1084a0;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class i5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f14109g;

    public interface b {
        void a(C1084a0.b bVar);

        void a(String str);
    }

    public i5(com.applovin.impl.sdk.k kVar, b bVar) {
        super("TaskFetchDeveloperUri", kVar);
        this.f14109g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strValueOf = String.valueOf(this.f16225a.B().D().get(CampaignEx.JSON_KEY_PACKAGE_NAME));
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Looking up developer URI for package name: ".concat(strValueOf));
        }
        this.f16225a.q0().a(new a(com.applovin.impl.sdk.network.a.a(this.f16225a).c("GET").b("https://play.google.com/store/apps/details?id=".concat(strValueOf)).a((Object) "").a(false).a(), this.f16225a));
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, String str2, int i7) {
            if (TextUtils.isEmpty(str2)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "No developer URI found - response from the Play Store is empty");
                }
                i5.this.f14109g.a(C1084a0.b.APP_DETAILS_NOT_FOUND);
                return;
            }
            Matcher matcher = Pattern.compile("(?<=\"appstore:developer_url\" content=\").*?(?=\">)").matcher(str2);
            if (!matcher.find()) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "No developer URI found - unable to find the developer_url meta tag from the Play Store listing");
                }
                i5.this.f14109g.a(C1084a0.b.INVALID_DEVELOPER_URI);
                return;
            }
            String strGroup = matcher.group();
            if (!URLUtil.isValidUrl(strGroup)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "Developer URI (" + strGroup + ") is not valid");
                }
                i5.this.f14109g.a(C1084a0.b.INVALID_DEVELOPER_URI);
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                Z1.a.y("Found developer URI: ", strGroup, this.f16227c, this.f16226b);
            }
            i5.this.f14109g.a(strGroup);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, String str3) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Unable to fetch app details due to: " + str2 + ", and received error code: " + i7);
            }
            i5.this.f14109g.a(C1084a0.b.APP_DETAILS_NOT_FOUND);
        }
    }
}
