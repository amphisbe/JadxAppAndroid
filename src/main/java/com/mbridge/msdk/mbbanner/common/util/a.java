package com.mbridge.msdk.mbbanner.common.util;

import android.os.Handler;
import android.os.Looper;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f26309c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f26310a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26311b;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.util.a$a, reason: collision with other inner class name */
    public class RunnableC0233a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f26312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignUnit f26314c;

        public RunnableC0233a(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, CampaignUnit campaignUnit) {
            this.f26312a = bVar;
            this.f26313b = str;
            this.f26314c = campaignUnit;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b bVar = this.f26312a;
            if (bVar != null) {
                bVar.a(this.f26313b, this.f26314c, a.this.f26311b);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f26316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.error.b f26317b;

        public b(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
            this.f26316a = bVar;
            this.f26317b = bVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26316a != null) {
                this.f26317b.a(a.this.f26311b);
                this.f26316a.a(this.f26317b);
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f26319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26321c;

        public c(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, int i7) {
            this.f26319a = bVar;
            this.f26320b = str;
            this.f26321c = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b bVar = this.f26319a;
            if (bVar != null) {
                bVar.a(this.f26320b, this.f26321c, a.this.f26311b);
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f26323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.error.b f26324b;

        public d(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
            this.f26323a = bVar;
            this.f26324b = bVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26323a != null) {
                this.f26324b.a(a.this.f26311b);
                this.f26323a.b(this.f26324b);
            }
        }
    }

    public void b(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
        p0.b(f26309c, "postResourceFail unitId=" + bVar2);
        this.f26310a.post(new d(bVar, bVar2));
    }

    public void a(boolean z3) {
        this.f26311b = z3;
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, CampaignUnit campaignUnit, String str) {
        N.B("postCampaignSuccess unitId=", str, f26309c);
        this.f26310a.post(new RunnableC0233a(bVar, str, campaignUnit));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
        this.f26310a.post(new b(bVar, bVar2));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, int i7) {
        N.B("postResourceSuccess unitId=", str, f26309c);
        this.f26310a.post(new c(bVar, str, i7));
    }
}
