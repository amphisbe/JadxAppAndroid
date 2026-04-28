package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.C1084a0;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class g5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f14006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f14007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f14008i;

    public interface b {
        void a(C1084a0.b bVar, String str);

        void a(String str, String str2);
    }

    public g5(com.applovin.impl.sdk.k kVar, String str, b bVar) {
        super("TaskFetchAppAdsContent", kVar);
        this.f14007h = str;
        this.f14006g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList(Arrays.asList(Uri.parse(this.f14007h).getAuthority().split("\\.")));
        if (arrayList.size() > 0) {
            String str = (String) arrayList.get(0);
            if ("www".equals(str) || com.kuaishou.weapon.p0.t.f21494m.equals(str)) {
                arrayList.remove(0);
            }
        }
        String strJoin = TextUtils.join(".", arrayList);
        Uri uriBuild = new Uri.Builder().scheme("https").authority(strJoin).appendPath("app-ads.txt").build();
        com.applovin.impl.sdk.network.a aVarA = com.applovin.impl.sdk.network.a.a(this.f16225a).c("GET").b(uriBuild.toString()).a(new Uri.Builder().scheme("http").authority(strJoin).appendPath("app-ads.txt").build().toString()).a((Object) "").a(false).a();
        this.f14008i = uriBuild.toString();
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Looking up app-ads.txt at " + this.f14008i);
        }
        this.f16225a.q0().a(new a(aVarA, this.f16225a));
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, String str2, int i7) {
            if (TextUtils.isEmpty(str2)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "No app-ads.txt found");
                }
                g5.this.f14006g.a(C1084a0.b.APPADSTXT_NOT_FOUND, g5.this.f14008i);
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.a(this.f16226b, "Found app-ads.txt");
                }
                g5.this.f14006g.a(str2, g5.this.f14008i);
            }
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, String str3) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Unable to fetch app-ads.txt due to: " + str2 + ", and received error code: " + i7);
            }
            g5.this.f14006g.a(C1084a0.b.APPADSTXT_NOT_FOUND, g5.this.f14008i);
        }
    }
}
