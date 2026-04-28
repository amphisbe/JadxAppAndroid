package com.mbridge.msdk.reward.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.cache.a;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.reward.adapter.b;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.reward.player.MBRewardVideoActivity;
import com.mbridge.msdk.videocommon.a;
import com.ss.ttm.player.C;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private String f27124C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private h f27125D;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public String f27131K;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private List<CampaignEx> f27142V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f27143W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private List<CampaignEx> f27144X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f27145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f27146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f27147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f27151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f27152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.video.bt.module.orglistener.h f27153i;
    private volatile com.mbridge.msdk.reward.adapter.a j;
    private volatile a.j k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.setting.c f27154l;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f27160r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f27161s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f27163u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f27164v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f27165w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f27166x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CampaignUnit f27167y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f27168z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f27155m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f27156n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f27157o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f27158p = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f27159q = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f27162t = "";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f27122A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f27123B = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f27126E = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f27127F = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f27128G = "";
    public String H = "";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public String f27129I = "";

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f27130J = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Handler f27132L = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f27133M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f27134N = 0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    volatile boolean f27135O = false;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    volatile boolean f27136P = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    volatile boolean f27137Q = false;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    volatile boolean f27138R = false;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    volatile boolean f27139S = false;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public volatile boolean f27140T = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private String f27141U = "";

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:90:0x0236  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0238  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(android.os.Message r20) {
            /*
                Method dump skipped, instruction units count: 1214
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a.handleMessage(android.os.Message):void");
        }
    }

    public class b extends com.mbridge.msdk.reward.request.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.same.report.metrics.c f27170e;

        public b(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            this.f27170e = cVar;
        }

        @Override // com.mbridge.msdk.reward.request.a
        public void a(CampaignUnit campaignUnit) throws Throwable {
            CampaignEx campaignEx;
            try {
                c.this.c(campaignUnit);
                c.this.a(campaignUnit);
                if (campaignUnit != null) {
                    c.this.f27128G = campaignUnit.getRequestId();
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
                if (c.this.f27168z != null && c.this.f27168z.size() > 0 && (campaignEx = (CampaignEx) c.this.f27168z.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                    c.this.f27168z.clear();
                }
                if (c.this.f27142V != null) {
                    c.this.f27142V.clear();
                }
                c.this.f27135O = false;
                c.this.f27136P = false;
                synchronized (c.this.f27157o) {
                    try {
                        if (c.this.f27137Q) {
                            c.this.f27137Q = false;
                        }
                        c.this.f27139S = false;
                        c.this.f27138R = false;
                        c.this.b("exception after load success", this.f27170e);
                        c.this.n();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.reward.request.a
        public void b(int i7, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            CampaignEx campaignEx;
            if (i7 == -1) {
                c.this.f27123B = System.currentTimeMillis();
            }
            if (c.this.f27168z != null && c.this.f27168z.size() > 0 && (campaignEx = (CampaignEx) c.this.f27168z.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                c.this.f27168z.clear();
            }
            if (c.this.f27142V != null) {
                c.this.f27142V.clear();
            }
            c.this.f27135O = false;
            c.this.f27136P = false;
            synchronized (c.this.f27157o) {
                try {
                    if (c.this.f27137Q) {
                        c.this.f27137Q = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c.this.a(cVar, i7);
            c.this.f27139S = false;
            c.this.f27138R = false;
            if (!c.this.f27133M) {
                c.this.a(i7, str, cVar);
            }
            c.this.n();
        }
    }

    public class d implements b.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.mbridge.msdk.foundation.same.report.metrics.c f27193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f27195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f27196d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f27197e;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f27199a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.mbridge.msdk.foundation.error.b f27200b;

            public a(String str, com.mbridge.msdk.foundation.error.b bVar) {
                this.f27199a = str;
                this.f27200b = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                cVar.a(cVar.f27146b, (List<CampaignEx>) c.this.f27142V, c.this.f27161s, this.f27199a);
                if (c.this.f27132L != null) {
                    c.this.f27132L.removeMessages(5);
                }
                if (c.this.f27139S || c.this.j == null) {
                    return;
                }
                c.this.f27139S = false;
                com.mbridge.msdk.foundation.error.b bVar = this.f27200b;
                if (bVar != null) {
                    bVar.c("errorCode: 3202 errorMessage: temp resource download failed");
                }
                d dVar = d.this;
                if (dVar.f27193a == null) {
                    dVar.f27193a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                }
                d dVar2 = d.this;
                dVar2.f27193a.b(dVar2.f27196d);
                d.this.f27193a.a(this.f27200b);
                c.this.j.a(c.this.f27142V, this.f27200b, d.this.f27193a);
                p0.a("RewardMVVideoAdapter", "播放模板下载失败，非大模板 onVideoLoadFail");
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f27202a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.mbridge.msdk.foundation.error.b f27203b;

            public b(String str, com.mbridge.msdk.foundation.error.b bVar) {
                this.f27202a = str;
                this.f27203b = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                cVar.a(cVar.f27146b, (List<CampaignEx>) c.this.f27142V, c.this.f27161s, this.f27202a);
                if (c.this.f27132L != null) {
                    c.this.f27132L.removeMessages(5);
                }
                if (c.this.f27139S || c.this.j == null) {
                    return;
                }
                c.this.f27139S = false;
                com.mbridge.msdk.foundation.error.b bVar = this.f27203b;
                if (bVar != null) {
                    bVar.c("errorCode: 3203 errorMessage: tpl temp resource download failed");
                }
                d dVar = d.this;
                if (dVar.f27193a == null) {
                    dVar.f27193a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                }
                d dVar2 = d.this;
                dVar2.f27193a.b(dVar2.f27196d);
                d.this.f27193a.a(this.f27203b);
                c.this.j.a(c.this.f27142V, this.f27203b, d.this.f27193a);
                p0.a("RewardMVVideoAdapter", "播放模板下载失败，大模板，nscpt 1 onVideoLoadFail");
            }
        }

        public d(CampaignEx campaignEx, boolean z3, CopyOnWriteArrayList copyOnWriteArrayList, int i7) {
            this.f27194b = campaignEx;
            this.f27195c = z3;
            this.f27196d = copyOnWriteArrayList;
            this.f27197e = i7;
            this.f27193a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, String str3, String str4) {
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            p0.a("RewardMVVideoAdapter", "template 下载失败： ");
            if (bVar != null) {
                bVar.c("errorCode: 3202 errorMessage: temp resource download failed");
            }
            if (!this.f27195c && c.this.j != null && c.this.f27132L != null) {
                p0.a("RewardMVVideoAdapter", "播放模板下载失败，非大模板");
                if (this.f27194b.getRsIgnoreCheckRule() == null || this.f27194b.getRsIgnoreCheckRule().size() <= 0 || !this.f27194b.getRsIgnoreCheckRule().contains(1)) {
                    c.this.f27132L.post(new a(str2, bVar));
                    return;
                } else {
                    p0.c("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                    return;
                }
            }
            if (this.f27197e == 1) {
                if (this.f27194b.getRsIgnoreCheckRule() != null && this.f27194b.getRsIgnoreCheckRule().size() > 0) {
                    if (this.f27194b.getRsIgnoreCheckRule().contains(3)) {
                        p0.c("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                        return;
                    } else if (this.f27194b.getCMPTEntryUrl().equals(this.f27194b.getendcard_url()) && this.f27194b.getRsIgnoreCheckRule().contains(2)) {
                        p0.c("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                        return;
                    }
                }
                if (c.this.j == null || c.this.f27132L == null) {
                    return;
                }
                c.this.f27132L.post(new b(str2, bVar));
            }
        }
    }

    public class f extends c.a {
        public f() {
        }

        @Override // com.mbridge.msdk.foundation.same.c.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.reward.report.metrics.a.a().a(str, cVar);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignUnit f27217a;

        public g(CampaignUnit campaignUnit) {
            this.f27217a = campaignUnit;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.a(com.mbridge.msdk.foundation.db.g.a(c.this.f27145a)).a();
            CampaignUnit campaignUnit = this.f27217a;
            if (campaignUnit == null || campaignUnit.getAds() == null || this.f27217a.getAds().size() <= 0) {
                return;
            }
            c.this.d(this.f27217a.getAds());
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.report.metrics.c f27220b;

        public h(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            this.f27219a = str;
            this.f27220b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (c.this.f27126E) {
                    return;
                }
                c.this.f27127F = true;
                if (c.this.f27132L != null) {
                    Message messageObtainMessage = c.this.f27132L.obtainMessage();
                    messageObtainMessage.obj = this.f27219a;
                    messageObtainMessage.what = 2;
                    if (this.f27220b != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("metrics_data_lrid", this.f27220b.o());
                        messageObtainMessage.setData(bundle);
                    }
                    c.this.f27132L.sendMessage(messageObtainMessage);
                }
            } catch (Exception e2) {
                p0.b("RewardMVVideoAdapter", e2.getMessage());
            }
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.report.metrics.c f27223b;

        public i(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            this.f27222a = str;
            this.f27223b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (com.mbridge.msdk.util.b.a()) {
                    c cVar = c.this;
                    cVar.f27163u = com.mbridge.msdk.b.a(cVar.f27146b, c.this.f27145a);
                }
                c cVar2 = c.this;
                cVar2.f27152h = u0.a(cVar2.f27145a, c.this.f27146b);
                if (c.this.f27127F) {
                    return;
                }
                if (c.this.f27125D != null && c.this.f27132L != null) {
                    c.this.f27132L.removeCallbacks(c.this.f27125D);
                }
                c.this.f27126E = true;
                if (c.this.f27132L != null) {
                    Message messageObtainMessage = c.this.f27132L.obtainMessage();
                    messageObtainMessage.obj = this.f27222a;
                    messageObtainMessage.what = 1;
                    if (this.f27223b != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("metrics_data_lrid", this.f27223b.o());
                        messageObtainMessage.setData(bundle);
                    }
                    c.this.f27132L.sendMessage(messageObtainMessage);
                }
                if (TextUtils.isEmpty(c.this.f27152h)) {
                    return;
                }
                p0.b("RewardMVVideoAdapter", "excludeId : " + c.this.f27152h);
            } catch (Exception e2) {
                p0.b("RewardMVVideoAdapter", e2.getMessage());
            }
        }
    }

    public c(Context context, String str, String str2) {
        try {
            this.f27145a = context.getApplicationContext();
            this.f27146b = str2;
            this.f27147c = str;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private String i() {
        try {
            if (z0.b(com.mbridge.msdk.reward.controller.a.f27240c0)) {
                return com.mbridge.msdk.reward.controller.a.f27240c0;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return "";
    }

    private String k() {
        com.mbridge.msdk.setting.g gVarB = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
        return com.mbridge.msdk.foundation.same.net.utils.d.h().a(this.f27124C, TextUtils.isEmpty(this.f27124C) ? gVarB.p0() : gVarB.B());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            if (z0.b(this.f27146b)) {
                com.mbridge.msdk.reward.controller.a.a(this.f27146b, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void c(String str) {
        this.f27162t = str;
    }

    public void d(boolean z3) {
        this.f27160r = z3;
    }

    public void e(boolean z3) {
        this.f27161s = z3;
    }

    public void f(boolean z3) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList;
        if (z3 || (copyOnWriteArrayList = this.f27168z) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        com.mbridge.msdk.videocommon.cache.a.a().a(this.f27146b, this.f27168z);
    }

    public boolean g(boolean z3) {
        if (z3) {
            List<CampaignEx> list = this.f27144X;
            if (list == null || list.size() <= 0) {
                return false;
            }
            for (CampaignEx campaignEx : this.f27144X) {
                if (campaignEx != null) {
                    campaignEx.setLoadTimeoutState(1);
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27146b + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e(), true);
                    }
                }
            }
            com.mbridge.msdk.videocommon.cache.a.a().a(this.f27146b, this.f27144X, "load_timeout", 1);
            return true;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f27168z;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        for (CampaignEx campaignEx2 : this.f27168z) {
            if (campaignEx2 != null) {
                campaignEx2.setLoadTimeoutState(1);
                if (campaignEx2.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx2.getRewardTemplateMode().e())) {
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27146b + "_" + campaignEx2.getRequestId() + "_" + campaignEx2.getRewardTemplateMode().e(), true);
                }
            }
        }
        com.mbridge.msdk.videocommon.cache.a.a().a(this.f27146b, this.f27168z, "load_timeout", 1);
        return true;
    }

    public void h(boolean z3) {
        if (z3) {
            List<CampaignEx> list = this.f27144X;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (CampaignEx campaignEx : this.f27144X) {
                if (campaignEx != null) {
                    campaignEx.setLoadTimeoutState(0);
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27146b + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e(), false);
                    }
                }
            }
            com.mbridge.msdk.videocommon.cache.a.a().a(this.f27146b, this.f27144X, "load_timeout", 0);
            return;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f27168z;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        for (CampaignEx campaignEx2 : this.f27168z) {
            if (campaignEx2 != null) {
                campaignEx2.setLoadTimeoutState(0);
                if (campaignEx2.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx2.getRewardTemplateMode().e())) {
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27146b + "_" + campaignEx2.getRequestId() + "_" + campaignEx2.getRewardTemplateMode().e(), false);
                }
            }
        }
        com.mbridge.msdk.videocommon.cache.a.a().a(this.f27146b, this.f27168z, "load_timeout", 0);
    }

    public String j() {
        return this.f27146b;
    }

    public boolean l() {
        return b(false);
    }

    public boolean m() {
        List<CampaignEx> listC = com.mbridge.msdk.videocommon.cache.a.a().c(this.f27146b, 1, this.f27161s, this.f27162t);
        if (listC == null || listC.size() <= 0) {
            p0.a("test_isReay_db", "database has not can use data");
            return false;
        }
        CampaignEx campaignEx = listC.get(0);
        int iA = com.mbridge.msdk.videocommon.cache.a.a().a(this.f27146b, 1, this.f27161s, this.f27162t);
        if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || listC.size() >= iA) {
            return a(listC, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(List<CampaignEx> list) {
        if (this.f27145a == null || list == null || list.size() == 0) {
            return;
        }
        j jVarA = j.a(com.mbridge.msdk.foundation.db.g.a(this.f27145a));
        for (int i7 = 0; i7 < list.size(); i7++) {
            CampaignEx campaignEx = list.get(i7);
            if (campaignEx != null) {
                if (com.mbridge.msdk.util.b.a()) {
                    if (u0.c(this.f27145a, campaignEx.getPackageName())) {
                        com.mbridge.msdk.b.a(campaignEx);
                    } else {
                        a(jVarA, campaignEx);
                    }
                } else {
                    a(jVarA, campaignEx);
                }
            }
        }
    }

    private String e() {
        return com.mbridge.msdk.b.a();
    }

    public void c(boolean z3) {
        this.f27133M = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
            return;
        }
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c metricsData = campaignUnit.getMetricsData();
            if (metricsData != null) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", 1);
                eVar.a("timeout", Integer.valueOf(this.f27150f));
                eVar.a("hst", k());
                metricsData.b(campaignUnit.getAds());
                metricsData.a("2000126", eVar);
                campaignUnit.setLocalRequestId(metricsData.o());
                com.mbridge.msdk.reward.report.metrics.a.a().a("2000126", metricsData);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardMVVideoAdapter", e2.getMessage());
            }
        }
    }

    public CopyOnWriteArrayList<CampaignEx> f() {
        return this.f27143W;
    }

    public void b(String str) {
        this.f27129I = str;
    }

    public boolean b(boolean z3) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.cache.a.a().b(this.f27146b, 1, this.f27161s, this.f27162t);
        if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
            CampaignEx campaignEx = copyOnWriteArrayListB.get(0);
            cVar.i(campaignEx.getCurrentLocalRid());
            int iA = com.mbridge.msdk.videocommon.cache.a.a().a(this.f27146b, 1, this.f27161s, this.f27162t);
            if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || copyOnWriteArrayListB.size() >= iA) {
                boolean zA = a(copyOnWriteArrayListB, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt(), z3);
                if (z3) {
                    a(zA, cVar, copyOnWriteArrayListB);
                }
                return zA;
            }
            if (z3) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("event_name", "is_ready_cltr");
                eVar.a("reason", "nscpt error");
                eVar.a("type", 8);
                a(cVar, eVar, copyOnWriteArrayListB);
            }
            return false;
        }
        p0.a("RewardVideoController", "database has not can use data");
        if (z3) {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar2.a("event_name", "is_ready_cse");
            eVar2.a("reason", "no effective campaign list");
            eVar2.a("type", 8);
            a(cVar, eVar2, copyOnWriteArrayListB);
        }
        return false;
    }

    public class e implements b.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.mbridge.msdk.foundation.same.report.metrics.c f27205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f27207c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f27208d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f27209e;

        public e(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, boolean z3, int i7) {
            this.f27206b = campaignEx;
            this.f27207c = copyOnWriteArrayList;
            this.f27208d = z3;
            this.f27209e = i7;
            this.f27205a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, String str3, String str4) {
            p0.a("RewardMVVideoAdapter", "大模板业务，大模板下载成功");
            c.this.f27136P = true;
            if (!c.this.f27135O || c.this.f27137Q || c.this.f27132L == null) {
                return;
            }
            synchronized (c.this.f27157o) {
                try {
                    if (c.this.f27137Q) {
                        return;
                    }
                    c.this.f27137Q = true;
                    c.this.f27132L.post(new a(str3, str, str2));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            p0.a("RewardMVVideoAdapter", "大模板业务，大模板下载失败");
            if (this.f27206b.getRsIgnoreCheckRule() != null && this.f27206b.getRsIgnoreCheckRule().size() > 0) {
                if (this.f27206b.getRsIgnoreCheckRule().contains(3)) {
                    p0.c("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                    return;
                } else if (this.f27206b.getCMPTEntryUrl().equals(this.f27206b.getendcard_url()) && this.f27206b.getRsIgnoreCheckRule().contains(2)) {
                    p0.c("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                    return;
                }
            }
            c cVar = c.this;
            cVar.a(cVar.f27146b, (List<CampaignEx>) c.this.f27142V, c.this.f27161s, str2);
            c.this.f27136P = false;
            if (c.this.f27132L != null) {
                c.this.f27132L.removeMessages(5);
            }
            if (c.this.j == null || c.this.f27139S) {
                return;
            }
            c.this.f27139S = false;
            if (bVar != null) {
                bVar.c("errorCode: 3203 errorMessage: tpl temp resource download failed");
            }
            if (this.f27205a == null) {
                this.f27205a = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.f27205a.b(this.f27207c);
            this.f27205a.a(bVar);
            c.this.j.a(c.this.f27142V, bVar, this.f27205a);
            p0.a("RewardMVVideoAdapter", "大模板业务，大模板下载失败 onVideoLoadFail");
        }

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f27211a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f27212b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27213c;

            public a(String str, String str2, String str3) {
                this.f27211a = str;
                this.f27212b = str2;
                this.f27213c = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mbridge.msdk.reward.adapter.b bVarB = com.mbridge.msdk.reward.adapter.b.b();
                boolean z3 = c.this.f27122A;
                Handler handler = c.this.f27132L;
                boolean z7 = c.this.f27160r;
                boolean z10 = c.this.f27161s;
                String str = this.f27211a;
                String requestIdNotice = e.this.f27206b.getRequestIdNotice();
                String str2 = this.f27212b;
                String str3 = this.f27213c;
                String cMPTEntryUrl = e.this.f27206b.getCMPTEntryUrl();
                int i7 = c.this.f27159q;
                e eVar = e.this;
                bVarB.a(z3, handler, z7, z10, str, requestIdNotice, str2, str3, cMPTEntryUrl, i7, eVar.f27206b, eVar.f27207c, H5DownLoadManager.getInstance().getH5ResAddress(e.this.f27206b.getCMPTEntryUrl()), this.f27213c, c.this.f27154l, new C0255a(), false);
            }

            /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$e$a$a, reason: collision with other inner class name */
            public class C0255a implements b.o {
                public C0255a() {
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, String str4, String str5, a.C0301a c0301a) {
                    N.C("模板加载成功 requestId ", str4, "HBOPTIMIZE");
                    e eVar = e.this;
                    if (c.this.a(eVar.f27207c, eVar.f27208d, eVar.f27209e)) {
                        c cVar = c.this;
                        cVar.a(cVar.f27146b, (List<CampaignEx>) c.this.f27142V, (List<CampaignEx>) c.this.f27144X, c.this.f27161s);
                        if (c.this.f27132L != null) {
                            c.this.f27132L.removeMessages(5);
                        }
                        if (c.this.j == null || c.this.f27138R) {
                            return;
                        }
                        c.this.f27138R = true;
                        e eVar2 = e.this;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = eVar2.f27205a;
                        if (cVar2 != null) {
                            cVar2.b(eVar2.f27207c);
                        }
                        com.mbridge.msdk.reward.adapter.a aVar = c.this.j;
                        e eVar3 = e.this;
                        aVar.a(eVar3.f27207c, eVar3.f27205a);
                        return;
                    }
                    c cVar3 = c.this;
                    cVar3.a(str3, (List<CampaignEx>) cVar3.f27142V, c.this.f27161s, a.this.f27211a);
                    if (c.this.f27132L != null) {
                        c.this.f27132L.removeMessages(5);
                    }
                    if (c.this.j == null || c.this.f27139S) {
                        return;
                    }
                    c.this.f27139S = false;
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880008, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                    e eVar4 = e.this;
                    if (eVar4.f27205a == null) {
                        eVar4.f27205a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    e eVar5 = e.this;
                    eVar5.f27205a.b(eVar5.f27207c);
                    e.this.f27205a.a(bVarA);
                    c.this.j.a(c.this.f27142V, bVarA, e.this.f27205a);
                    p0.a("RewardMVVideoAdapter", "大模板业务，大模板预加载成功 isReady false  onVideoLoadFail");
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, a.C0301a c0301a, com.mbridge.msdk.foundation.error.b bVar) {
                    p0.a("RewardMVVideoAdapter", "大模板业务，大模板预加载失败");
                    p0.b("HBOPTIMIZE", "模板加载失败 requestId " + str2);
                    a aVar = a.this;
                    c cVar = c.this;
                    cVar.a(aVar.f27213c, (List<CampaignEx>) cVar.f27142V, c.this.f27161s, str2);
                    if (c.this.f27132L != null) {
                        c.this.f27132L.removeMessages(5);
                    }
                    if (c.this.j == null || c.this.f27139S) {
                        return;
                    }
                    c.this.f27139S = false;
                    e eVar = e.this;
                    if (eVar.f27205a == null) {
                        eVar.f27205a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    e eVar2 = e.this;
                    eVar2.f27205a.b(eVar2.f27207c);
                    e.this.f27205a.a(bVar);
                    c.this.j.a(c.this.f27142V, bVar, e.this.f27205a);
                    p0.a("RewardMVVideoAdapter", "大模板业务，大模板预加载失败 onVideoLoadFail");
                }
            }
        }
    }

    private void d() {
        try {
            Map<String, Long> map = com.mbridge.msdk.foundation.same.buffer.b.f25513l;
            if (map == null || map.size() <= 0) {
                return;
            }
            com.mbridge.msdk.foundation.same.buffer.b.f25513l.clear();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public String a(boolean z3) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB;
        CampaignEx campaignEx;
        if (z3) {
            if (TextUtils.isEmpty(this.H) && (copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(this.f27146b)) != null && copyOnWriteArrayListB.size() > 0 && (campaignEx = copyOnWriteArrayListB.get(0)) != null) {
                this.H = campaignEx.getRequestId();
            }
            return this.H;
        }
        return this.f27128G;
    }

    public String g() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f27168z;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            return com.mbridge.msdk.foundation.same.c.b(this.f27168z);
        }
        return com.mbridge.msdk.foundation.same.c.b(this.f27144X);
    }

    public CopyOnWriteArrayList<CampaignEx> h() {
        return this.f27168z;
    }

    private void c() {
        try {
            com.mbridge.msdk.foundation.db.i.a(com.mbridge.msdk.foundation.db.g.a(this.f27145a)).a(this.f27146b);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(int i7) {
        this.f27159q = i7;
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$c, reason: collision with other inner class name */
    public class C0252c implements b.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.mbridge.msdk.foundation.same.report.metrics.c f27172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27173b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f27174c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f27175d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f27176e;

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$c$c, reason: collision with other inner class name */
        public class RunnableC0254c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CopyOnWriteArrayList f27190a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.mbridge.msdk.foundation.error.b f27191b;

            public RunnableC0254c(CopyOnWriteArrayList copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar) {
                this.f27190a = copyOnWriteArrayList;
                this.f27191b = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                cVar.a(cVar.f27146b, this.f27190a, c.this.f27161s, "");
                if (c.this.f27132L != null) {
                    c.this.f27132L.removeMessages(5);
                }
                if (c.this.f27139S || c.this.j == null) {
                    return;
                }
                c.this.f27139S = false;
                C0252c c0252c = C0252c.this;
                if (c0252c.f27172a == null) {
                    c0252c.f27172a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                }
                C0252c c0252c2 = C0252c.this;
                c0252c2.f27172a.b(c0252c2.f27175d);
                com.mbridge.msdk.foundation.error.b bVar = this.f27191b;
                if (bVar != null) {
                    bVar.c("errorCode: 3201 errorMessage: campaign resource download failed");
                }
                C0252c.this.f27172a.a(this.f27191b);
                c.this.j.a(this.f27190a, this.f27191b, C0252c.this.f27172a);
                p0.a("RewardMVVideoAdapter", "Campaign 下载失败：onVideoLoadFail");
            }
        }

        public C0252c(CampaignEx campaignEx, boolean z3, CopyOnWriteArrayList copyOnWriteArrayList, int i7) {
            this.f27173b = campaignEx;
            this.f27174c = z3;
            this.f27175d = copyOnWriteArrayList;
            this.f27176e = i7;
            this.f27172a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.b.h
        public void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            c.this.f27135O = true;
            if (this.f27174c) {
                if (!c.this.f27136P || c.this.f27137Q || c.this.f27132L == null) {
                    return;
                }
                synchronized (c.this.f27157o) {
                    try {
                        if (c.this.f27137Q) {
                            return;
                        }
                        c.this.f27137Q = true;
                        c.this.f27132L.post(new b(str3, str2, copyOnWriteArrayList));
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            for (CampaignEx campaignEx : copyOnWriteArrayList) {
                if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e()) && !campaignEx.getRewardTemplateMode().e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) && c.this.f27132L != null) {
                    c.this.f27132L.post(new a(campaignEx, str, str2, str3, copyOnWriteArrayList));
                } else if (c.this.a(this.f27175d, this.f27174c, this.f27176e)) {
                    c cVar = c.this;
                    cVar.a(cVar.f27146b, copyOnWriteArrayList, (List<CampaignEx>) c.this.f27144X, c.this.f27161s);
                    if (c.this.f27132L != null) {
                        c.this.f27132L.removeMessages(5);
                    }
                    if (c.this.j != null && !c.this.f27138R) {
                        c.this.f27138R = true;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = this.f27172a;
                        if (cVar2 != null) {
                            cVar2.b(this.f27175d);
                        }
                        c.this.j.a(this.f27175d, this.f27172a);
                    }
                } else {
                    c cVar3 = c.this;
                    cVar3.a(str2, (List<CampaignEx>) cVar3.f27142V, c.this.f27161s, str3);
                    if (c.this.f27132L != null) {
                        c.this.f27132L.removeMessages(5);
                    }
                    if (c.this.j != null && !c.this.f27139S) {
                        c.this.f27139S = false;
                        com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3503 errorMessage: have no temp but isReady false");
                        if (this.f27172a == null) {
                            this.f27172a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        }
                        this.f27172a.b(this.f27175d);
                        this.f27172a.a(bVarA);
                        c.this.j.a(this.f27175d, bVarA, this.f27172a);
                        p0.a("RewardMVVideoAdapter", "Campaign 下载成功： 非大模板，不存在播放模板,isReay false onVideoLoadFail");
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignEx f27178a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f27179b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27180c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f27181d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ CopyOnWriteArrayList f27182e;

            public a(CampaignEx campaignEx, String str, String str2, String str3, CopyOnWriteArrayList copyOnWriteArrayList) {
                this.f27178a = campaignEx;
                this.f27179b = str;
                this.f27180c = str2;
                this.f27181d = str3;
                this.f27182e = copyOnWriteArrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mbridge.msdk.reward.adapter.b bVarB = com.mbridge.msdk.reward.adapter.b.b();
                boolean z3 = c.this.f27122A;
                Handler handler = c.this.f27132L;
                boolean z7 = c.this.f27160r;
                boolean z10 = c.this.f27161s;
                String strE = this.f27178a.getRewardTemplateMode().e();
                int i7 = c.this.f27159q;
                C0252c c0252c = C0252c.this;
                bVarB.a(z3, handler, z7, z10, null, strE, i7, c0252c.f27173b, c0252c.f27175d, H5DownLoadManager.getInstance().getH5ResAddress(this.f27178a.getRewardTemplateMode().e()), this.f27179b, this.f27180c, this.f27181d, this.f27178a.getRequestIdNotice(), c.this.f27154l, new C0253a());
            }

            /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$c$a$a, reason: collision with other inner class name */
            public class C0253a implements b.o {
                public C0253a() {
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, String str4, String str5, a.C0301a c0301a) {
                    C0252c c0252c = C0252c.this;
                    if (c.this.a(c0252c.f27175d, c0252c.f27174c, c0252c.f27176e)) {
                        c cVar = c.this;
                        String str6 = cVar.f27146b;
                        a aVar = a.this;
                        cVar.a(str6, aVar.f27182e, (List<CampaignEx>) c.this.f27144X, c.this.f27161s);
                        if (c.this.f27132L != null) {
                            c.this.f27132L.removeMessages(5);
                        }
                        if (c.this.j == null || c.this.f27138R) {
                            return;
                        }
                        c.this.f27138R = true;
                        C0252c c0252c2 = C0252c.this;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = c0252c2.f27172a;
                        if (cVar2 != null) {
                            cVar2.b(c0252c2.f27175d);
                        }
                        com.mbridge.msdk.reward.adapter.a aVar2 = c.this.j;
                        C0252c c0252c3 = C0252c.this;
                        aVar2.a(c0252c3.f27175d, c0252c3.f27172a);
                        return;
                    }
                    c cVar3 = c.this;
                    cVar3.a(str3, (List<CampaignEx>) cVar3.f27142V, c.this.f27161s, str4);
                    if (c.this.f27132L != null) {
                        c.this.f27132L.removeMessages(5);
                    }
                    if (c.this.j == null || c.this.f27139S) {
                        return;
                    }
                    c.this.f27139S = false;
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                    C0252c c0252c4 = C0252c.this;
                    if (c0252c4.f27172a == null) {
                        c0252c4.f27172a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    C0252c c0252c5 = C0252c.this;
                    c0252c5.f27172a.b(c0252c5.f27175d);
                    C0252c.this.f27172a.a(bVarA);
                    com.mbridge.msdk.reward.adapter.a aVar3 = c.this.j;
                    C0252c c0252c6 = C0252c.this;
                    aVar3.a(c0252c6.f27175d, bVarA, c0252c6.f27172a);
                    p0.a("RewardMVVideoAdapter", "Campaign 下载成功： 非大模板，播放模板预加载成功,isReay false onVideoLoadFail");
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, a.C0301a c0301a, com.mbridge.msdk.foundation.error.b bVar) {
                    if (bVar != null) {
                        bVar.a("his_reason", "preload template failed is tpl :" + C0252c.this.f27174c);
                    }
                    if (C0252c.this.f27173b.getRsIgnoreCheckRule() != null && C0252c.this.f27173b.getRsIgnoreCheckRule().size() > 0 && C0252c.this.f27173b.getRsIgnoreCheckRule().contains(1)) {
                        p0.c("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                        return;
                    }
                    a aVar = a.this;
                    c cVar = c.this;
                    cVar.a(aVar.f27180c, (List<CampaignEx>) cVar.f27142V, c.this.f27161s, str2);
                    if (c.this.f27132L != null) {
                        c.this.f27132L.removeMessages(5);
                    }
                    if (c.this.j == null || c.this.f27139S) {
                        return;
                    }
                    c.this.f27139S = false;
                    C0252c c0252c = C0252c.this;
                    if (c0252c.f27172a == null) {
                        c0252c.f27172a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    C0252c c0252c2 = C0252c.this;
                    c0252c2.f27172a.b(c0252c2.f27175d);
                    C0252c.this.f27172a.a(bVar);
                    c.this.j.a(c.this.f27142V, bVar, C0252c.this.f27172a);
                    p0.a("RewardMVVideoAdapter", "Campaign 下载失败： 非大模板，播放模板预加载失败 onVideoLoadFail");
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$c$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f27185a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f27186b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ CopyOnWriteArrayList f27187c;

            public b(String str, String str2, CopyOnWriteArrayList copyOnWriteArrayList) {
                this.f27185a = str;
                this.f27186b = str2;
                this.f27187c = copyOnWriteArrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mbridge.msdk.reward.adapter.b bVarB = com.mbridge.msdk.reward.adapter.b.b();
                boolean z3 = c.this.f27122A;
                Handler handler = c.this.f27132L;
                boolean z7 = c.this.f27160r;
                boolean z10 = c.this.f27161s;
                String str = this.f27185a;
                String requestIdNotice = C0252c.this.f27173b.getRequestIdNotice();
                String str2 = c.this.f27147c;
                String str3 = this.f27186b;
                String cMPTEntryUrl = C0252c.this.f27173b.getCMPTEntryUrl();
                int i7 = c.this.f27159q;
                C0252c c0252c = C0252c.this;
                bVarB.a(z3, handler, z7, z10, str, requestIdNotice, str2, str3, cMPTEntryUrl, i7, c0252c.f27173b, c0252c.f27175d, H5DownLoadManager.getInstance().getH5ResAddress(C0252c.this.f27173b.getCMPTEntryUrl()), this.f27186b, c.this.f27154l, new a(), false);
            }

            /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$c$b$a */
            public class a implements b.o {
                public a() {
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, String str4, String str5, a.C0301a c0301a) {
                    C0252c c0252c = C0252c.this;
                    if (c.this.a(c0252c.f27175d, c0252c.f27174c, c0252c.f27176e)) {
                        c cVar = c.this;
                        String str6 = cVar.f27146b;
                        b bVar = b.this;
                        cVar.a(str6, bVar.f27187c, (List<CampaignEx>) c.this.f27144X, c.this.f27161s);
                        if (c.this.f27132L != null) {
                            c.this.f27132L.removeMessages(5);
                        }
                        if (c.this.j == null || c.this.f27138R) {
                            return;
                        }
                        c.this.f27138R = true;
                        C0252c c0252c2 = C0252c.this;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = c0252c2.f27172a;
                        if (cVar2 != null) {
                            cVar2.b(c0252c2.f27175d);
                        }
                        com.mbridge.msdk.reward.adapter.a aVar = c.this.j;
                        C0252c c0252c3 = C0252c.this;
                        aVar.a(c0252c3.f27175d, c0252c3.f27172a);
                        return;
                    }
                    c cVar3 = c.this;
                    cVar3.a(str3, (List<CampaignEx>) cVar3.f27142V, c.this.f27161s, str4);
                    if (c.this.f27132L != null) {
                        c.this.f27132L.removeMessages(5);
                    }
                    if (c.this.j == null || c.this.f27139S) {
                        return;
                    }
                    c.this.f27139S = false;
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                    C0252c c0252c4 = C0252c.this;
                    if (c0252c4.f27172a == null) {
                        c0252c4.f27172a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    C0252c c0252c5 = C0252c.this;
                    c0252c5.f27172a.b(c0252c5.f27175d);
                    C0252c.this.f27172a.a(bVarA);
                    c.this.j.a(c.this.f27142V, bVarA, C0252c.this.f27172a);
                    p0.a("RewardMVVideoAdapter", "Campaign 下载成功： 大模板预加载成功,isReady false onVideoLoadFail");
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, a.C0301a c0301a, com.mbridge.msdk.foundation.error.b bVar) {
                    if (bVar != null) {
                        bVar.a("his_reason", "errorCode: 3303 errorMessage: tpl temp preload failed");
                    }
                    if (C0252c.this.f27173b.getRsIgnoreCheckRule() != null && C0252c.this.f27173b.getRsIgnoreCheckRule().size() > 0 && C0252c.this.f27173b.getRsIgnoreCheckRule().contains(3)) {
                        p0.c("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                        return;
                    }
                    b bVar2 = b.this;
                    c cVar = c.this;
                    cVar.a(bVar2.f27186b, (List<CampaignEx>) cVar.f27142V, c.this.f27161s, str2);
                    if (c.this.f27132L != null) {
                        c.this.f27132L.removeMessages(5);
                    }
                    if (c.this.j == null || c.this.f27139S) {
                        return;
                    }
                    c.this.f27139S = false;
                    C0252c c0252c = C0252c.this;
                    if (c0252c.f27172a == null) {
                        c0252c.f27172a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    C0252c c0252c2 = C0252c.this;
                    c0252c2.f27172a.b(c0252c2.f27175d);
                    C0252c.this.f27172a.a(bVar);
                    c.this.j.a(c.this.f27142V, bVar, C0252c.this.f27172a);
                    p0.a("RewardMVVideoAdapter", "Campaign 下载成功： 大模板预加载失败 onVideoLoadFail");
                }
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.b.h
        public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar) {
            c.this.f27135O = false;
            if (c.this.j == null || c.this.f27132L == null) {
                return;
            }
            c.this.f27132L.post(new RunnableC0254c(copyOnWriteArrayList, bVar));
        }
    }

    public void a(int i7, String str) {
        this.f27130J = i7;
        this.f27131K = str;
    }

    public void c(List<CampaignEx> list) {
        this.f27144X = list;
    }

    public boolean a(CampaignEx campaignEx, boolean z3, com.mbridge.msdk.foundation.error.b bVar, int i7, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.foundation.cache.c cVar2;
        com.mbridge.msdk.foundation.cache.c cVar3 = new com.mbridge.msdk.foundation.cache.c();
        com.mbridge.msdk.reward.candidate.a aVar = new com.mbridge.msdk.reward.candidate.a(this.f27146b, this.f27160r);
        boolean z7 = false;
        if (aVar.a(this.f27124C)) {
            return false;
        }
        if (!this.f27140T) {
            this.f27140T = true;
            cVar3 = aVar.a(this.f27124C, cVar, campaignEx, bVar, i7, this);
            if (cVar3 != null && cVar3.g() > com.mbridge.msdk.foundation.cache.c.f25118i) {
                if (cVar3.c() != null && cVar3.c().size() > 0) {
                    a(cVar3.c(), true, true, true);
                } else if (cVar3.g() == com.mbridge.msdk.foundation.cache.c.k && bVar != null) {
                    bVar.a(com.mbridge.msdk.foundation.error.a.b(880038));
                    bVar.d(cVar3.e());
                }
            }
            cVar2 = cVar3;
            aVar.a(cVar, this.f27124C, cVar2, (List<a.b>) null, (JSONObject) null, 3);
            return z7;
        }
        cVar3.d("isCandidate:false");
        cVar3.a(com.mbridge.msdk.foundation.cache.c.k);
        cVar2 = cVar3;
        z7 = true;
        aVar.a(cVar, this.f27124C, cVar2, (List<a.b>) null, (JSONObject) null, 3);
        return z7;
    }

    public void b(String str, boolean z3, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        String strO;
        boolean zA;
        try {
            if (this.f27145a == null) {
                com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null");
                if (cVar != null) {
                    cVar.a(bVarA);
                }
                b("errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null", cVar);
                return;
            }
            if (z0.a(this.f27146b)) {
                com.mbridge.msdk.foundation.error.b bVarA2 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null");
                if (cVar != null) {
                    cVar.a(bVarA2);
                }
                b("errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null", cVar);
                return;
            }
            if (this.f27154l == null) {
                com.mbridge.msdk.foundation.error.b bVarA3 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is RewardUnitSetting is null");
                if (cVar != null) {
                    cVar.a(bVarA3);
                }
                b("errorCode: 3507 errorMessage: data load failed, errorMsg is RewardUnitSetting is null", cVar);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() - this.f27123B < this.f27154l.p() * 1000) {
                    com.mbridge.msdk.foundation.error.b bVarA4 = com.mbridge.msdk.foundation.error.a.a(880018, "errorCode: 3507 errorMessage: data load failed, errorMsg is EXCEPTION_RETURN_EMPTY");
                    if (cVar != null) {
                        cVar.a(bVarA4);
                        cVar.b(true);
                    }
                    b("errorCode: 3507 errorMessage: data load failed, errorMsg is EXCEPTION_RETURN_EMPTY", cVar);
                    return;
                }
            }
            if (cVar == null) {
                strO = "";
            } else {
                strO = cVar.o();
            }
            com.mbridge.msdk.foundation.same.net.wrapper.e eVarA = new com.mbridge.msdk.reward.adapter.e(this.f27147c, this.f27146b, this.f27160r, this.f27154l, strO).a(this.f27151g, this.f27152h, this.f27148d, i(), e(), this.f27163u, str, z3, this.f27164v);
            if (eVarA == null) {
                com.mbridge.msdk.foundation.error.b bVarA5 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is Load param is null");
                if (cVar != null) {
                    cVar.a(bVarA5);
                }
                b("errorCode: 3507 errorMessage: data load failed, errorMsg is Load param is null", cVar);
                return;
            }
            if (this.f27130J != 0) {
                eVarA.a("r_index", this.f27130J + "");
            }
            if (!TextUtils.isEmpty(this.f27131K)) {
                eVarA.a("invalid_ad_ids", this.f27131K);
            }
            this.f27134N = System.currentTimeMillis();
            com.mbridge.msdk.reward.request.b bVar = new com.mbridge.msdk.reward.request.b(this.f27145a);
            b bVar2 = new b(cVar);
            bVar2.a(str);
            bVar2.setUnitId(this.f27146b);
            bVar2.setPlacementId(this.f27147c);
            bVar2.setAdType(this.f27160r ? 287 : 94);
            bVar2.a(cVar);
            try {
                zA = com.mbridge.msdk.videocommon.download.j.a().a(this.f27160r ? 287 : 94);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardMVVideoAdapter", "isRewardVideoRefactorForCampaignRequest exception " + e2.getMessage());
                }
                zA = false;
            }
            boolean z7 = zA;
            try {
                if (com.mbridge.msdk.foundation.same.net.utils.c.b().a(eVarA) == null) {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    eVar.a("hst", k());
                    if (this.f27130J != 0) {
                        eVar.a("r_index", this.f27130J + "");
                    }
                    cVar.a("2000125", eVar);
                    com.mbridge.msdk.reward.report.metrics.a.a().a("2000125", cVar);
                }
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                }
            }
            if (z7) {
                bVar.getCampaign(1, str, eVarA, bVar2, com.mbridge.msdk.foundation.same.c.a(this.f27150f * 1000, 30000L));
            } else {
                bVar.choiceV3OrV5BySetting(1, eVarA, bVar2, str, com.mbridge.msdk.foundation.same.c.a(this.f27150f * 1000, 30000L));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            b("Load exception", cVar);
            n();
        }
    }

    public void a(com.mbridge.msdk.videocommon.setting.c cVar) {
        try {
            this.f27154l = cVar;
            if (cVar == null || cVar.o() * 1000 == com.mbridge.msdk.foundation.same.a.f25462L) {
                return;
            }
            com.mbridge.msdk.foundation.same.a.f25462L = this.f27154l.o() * 1000;
        } catch (Throwable th) {
            p0.b("RewardMVVideoAdapter", th.getMessage(), th);
        }
    }

    public boolean a(List<CampaignEx> list, boolean z3, int i7, boolean z7) {
        return a(list, z3, i7, false, z7);
    }

    public boolean a(List<CampaignEx> list, boolean z3, int i7) {
        return a(list, z3, i7, false, false);
    }

    public boolean a(List<CampaignEx> list, boolean z3) {
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx != null && com.mbridge.msdk.videocommon.download.b.getInstance().a(94, this.f27146b, list)) {
                if (z3) {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            p0.c("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        }
                        if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            p0.c("RewardMVVideoAdapter", "Is not check big template ENDCARD download status");
                            return true;
                        }
                    }
                    if (ResDownloadCheckManager.getInstance().checkPreLoadState(this.f27146b + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl())) {
                        p0.a("RewardVideoController", "大模板业务，开始检查大模板预加载情况，大模板预加载成功");
                        return true;
                    }
                } else {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        p0.c("RewardMVVideoAdapter", "Is not check template download status");
                        return true;
                    }
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        if (ResDownloadCheckManager.getInstance().checkPreLoadState(this.f27146b + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e())) {
                            p0.a("RewardVideoController", "非大模板业务，存在播放模板，播放模板预加载成功");
                            return true;
                        }
                    } else {
                        p0.a("RewardVideoController", "非大模板 没有 template");
                        return true;
                    }
                }
            }
        } else {
            p0.a("RewardVideoController", "数据为空");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r18, boolean r19, int r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a(java.util.List, boolean, int, boolean, boolean):boolean");
    }

    private void b(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f27132L != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 18;
            if (cVar != null) {
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", cVar.o());
                messageObtain.setData(bundle);
            }
            this.f27132L.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f27132L != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            if (cVar != null) {
                cVar.b(true);
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", cVar.o());
                messageObtain.setData(bundle);
            }
            if (str.contains("exception")) {
                this.f27132L.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.f27132L.sendMessage(messageObtain);
            }
        }
    }

    public void a(com.mbridge.msdk.video.bt.module.orglistener.h hVar, String str, String str2, int i7, String str3, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        try {
            this.f27153i = hVar;
            if (this.f27145a != null && !z0.a(this.f27146b)) {
                Intent intent = new Intent(this.f27145a, (Class<?>) MBRewardVideoActivity.class);
                intent.putExtra(MBRewardVideoActivity.INTENT_UNITID, this.f27146b);
                intent.putExtra(MBridgeConstans.PLACEMENT_ID, this.f27147c);
                intent.putExtra(MBRewardVideoActivity.INTENT_REWARD, str);
                intent.putExtra(MBRewardVideoActivity.INTENT_MUTE, i7);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISIV, this.f27160r);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBID, this.f27161s);
                intent.putExtra(MBRewardVideoActivity.INTENT_EXTRADATA, str3);
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(this.f27146b);
                boolean z3 = false;
                if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
                    CampaignEx campaignEx = copyOnWriteArrayListB.get(0);
                    if (copyOnWriteArrayListB.size() == 1 && !com.mbridge.msdk.foundation.same.c.a(this.f27145a, campaignEx) && campaignEx.getFilterAdsShowCallState() == 1) {
                        com.mbridge.msdk.videocommon.cache.a.a().b(this.f27146b, campaignEx);
                        com.mbridge.msdk.video.bt.module.orglistener.h hVar2 = this.f27153i;
                        if (hVar2 != null) {
                            hVar2.a(cVar, "show_campaign_filtered");
                            return;
                        }
                    }
                    if (campaignEx != null) {
                        this.H = campaignEx.getRequestId();
                    }
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                        z3 = true;
                    }
                    a();
                } else {
                    com.mbridge.msdk.video.bt.module.orglistener.h hVar3 = this.f27153i;
                    if (hVar3 != null) {
                        hVar3.a(cVar, "load failed");
                        return;
                    }
                }
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBIG_OFFER, z3);
                if (this.f27160r) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_MODETYPE, this.f27164v);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUETYPE, this.f27165w);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUE, this.f27166x);
                }
                if (!TextUtils.isEmpty(str2)) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_USERID, str2);
                }
                RewardUnitCacheManager.getInstance().add(this.f27147c, this.f27146b, this.f27154l);
                try {
                } catch (Throwable th) {
                    p0.b("RewardMVVideoAdapter", th.getMessage());
                }
                if (com.mbridge.msdk.foundation.controller.c.m() != null && com.mbridge.msdk.foundation.controller.c.m().f() != null) {
                    ((Activity) com.mbridge.msdk.foundation.controller.c.m().f()).startActivity(intent);
                    return;
                }
                if (com.mbridge.msdk.foundation.controller.c.m() != null && com.mbridge.msdk.foundation.controller.c.m().d() != null && (com.mbridge.msdk.foundation.controller.c.m().d() instanceof Activity)) {
                    ((Activity) com.mbridge.msdk.foundation.controller.c.m().d()).startActivity(intent);
                    return;
                }
                intent.addFlags(C.ENCODING_PCM_MU_LAW);
                this.f27145a.startActivity(intent);
                return;
            }
            com.mbridge.msdk.video.bt.module.orglistener.h hVar4 = this.f27153i;
            if (hVar4 != null) {
                hVar4.a(cVar, "context or unitid is null");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            com.mbridge.msdk.video.bt.module.orglistener.h hVar5 = this.f27153i;
            if (hVar5 != null) {
                hVar5.a(cVar, "show failed, exception is " + e2.getMessage());
            }
        }
    }

    private void b() {
        if (com.mbridge.msdk.videocommon.cache.a.a() != null) {
            try {
                com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (gVarD == null) {
                    gVarD = com.mbridge.msdk.setting.h.b().a();
                }
                com.mbridge.msdk.videocommon.cache.a.a().a(gVarD.a0() * 1000, this.f27146b);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e8 A[Catch: all -> 0x0023, Exception -> 0x0026, TryCatch #1 {all -> 0x0023, blocks: (B:8:0x001b, B:10:0x001f, B:16:0x002b, B:18:0x0031, B:20:0x003b, B:22:0x0048, B:24:0x0052, B:25:0x0057, B:27:0x005d, B:28:0x006e, B:30:0x0074, B:31:0x007c, B:33:0x0081, B:37:0x008c, B:39:0x0098, B:41:0x00a6, B:77:0x0167, B:79:0x0176, B:81:0x017c, B:83:0x0182, B:126:0x0228, B:85:0x018b, B:86:0x018e, B:76:0x0164, B:45:0x00b3, B:48:0x00be, B:87:0x018f, B:89:0x0197, B:91:0x019d, B:93:0x01a7, B:98:0x01bc, B:99:0x01c1, B:101:0x01c8, B:103:0x01ce, B:107:0x01dd, B:108:0x01e0, B:110:0x01e8, B:117:0x0215, B:111:0x01ec, B:113:0x01f5, B:115:0x01fb, B:116:0x020a, B:96:0x01b2), top: B:144:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ec A[Catch: all -> 0x0023, Exception -> 0x0026, TryCatch #1 {all -> 0x0023, blocks: (B:8:0x001b, B:10:0x001f, B:16:0x002b, B:18:0x0031, B:20:0x003b, B:22:0x0048, B:24:0x0052, B:25:0x0057, B:27:0x005d, B:28:0x006e, B:30:0x0074, B:31:0x007c, B:33:0x0081, B:37:0x008c, B:39:0x0098, B:41:0x00a6, B:77:0x0167, B:79:0x0176, B:81:0x017c, B:83:0x0182, B:126:0x0228, B:85:0x018b, B:86:0x018e, B:76:0x0164, B:45:0x00b3, B:48:0x00be, B:87:0x018f, B:89:0x0197, B:91:0x019d, B:93:0x01a7, B:98:0x01bc, B:99:0x01c1, B:101:0x01c8, B:103:0x01ce, B:107:0x01dd, B:108:0x01e0, B:110:0x01e8, B:117:0x0215, B:111:0x01ec, B:113:0x01f5, B:115:0x01fb, B:116:0x020a, B:96:0x01b2), top: B:144:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0236 A[PHI: r15
  0x0236: PHI (r15v4 'e' java.io.IOException) = (r15v7 'e' java.io.IOException), (r15v8 'e' java.io.IOException) binds: [B:132:0x0234, B:124:0x0225] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018f A[Catch: all -> 0x0023, Exception -> 0x0026, PHI: r4
  0x018f: PHI (r4v6 java.io.FileOutputStream) = (r4v5 java.io.FileOutputStream), (r4v10 java.io.FileOutputStream) binds: [B:38:0x0096, B:82:0x0180] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0023, blocks: (B:8:0x001b, B:10:0x001f, B:16:0x002b, B:18:0x0031, B:20:0x003b, B:22:0x0048, B:24:0x0052, B:25:0x0057, B:27:0x005d, B:28:0x006e, B:30:0x0074, B:31:0x007c, B:33:0x0081, B:37:0x008c, B:39:0x0098, B:41:0x00a6, B:77:0x0167, B:79:0x0176, B:81:0x017c, B:83:0x0182, B:126:0x0228, B:85:0x018b, B:86:0x018e, B:76:0x0164, B:45:0x00b3, B:48:0x00be, B:87:0x018f, B:89:0x0197, B:91:0x019d, B:93:0x01a7, B:98:0x01bc, B:99:0x01c1, B:101:0x01c8, B:103:0x01ce, B:107:0x01dd, B:108:0x01e0, B:110:0x01e8, B:117:0x0215, B:111:0x01ec, B:113:0x01f5, B:115:0x01fb, B:116:0x020a, B:96:0x01b2), top: B:144:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.mbridge.msdk.reward.adapter.d b(com.mbridge.msdk.foundation.entity.CampaignUnit r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.b(com.mbridge.msdk.foundation.entity.CampaignUnit):com.mbridge.msdk.reward.adapter.d");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a() {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r0 = r0.d()
            com.mbridge.msdk.foundation.db.b r0 = com.mbridge.msdk.foundation.db.b.a(r0)
            java.lang.String r1 = r4.f27146b
            java.lang.String r2 = r4.H
            java.util.List r0 = r0.a(r1, r2)
            if (r0 == 0) goto La7
            int r1 = r0.size()
            java.lang.String r2 = r4.f27146b
            java.lang.String r2 = com.mbridge.msdk.foundation.same.buffer.b.d(r2)
            if (r1 != 0) goto L23
            return
        L23:
            r3 = 1
            if (r1 != r3) goto L44
            r1 = 0
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Exception -> L42
            if (r3 == 0) goto L6f
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Exception -> L42
            com.mbridge.msdk.foundation.entity.d r3 = (com.mbridge.msdk.foundation.entity.d) r3     // Catch: java.lang.Exception -> L42
            java.lang.String r3 = r3.d()     // Catch: java.lang.Exception -> L42
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L42
            com.mbridge.msdk.foundation.entity.d r0 = (com.mbridge.msdk.foundation.entity.d) r0     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = r0.b()     // Catch: java.lang.Exception -> L42
            goto L72
        L42:
            r0 = move-exception
            goto L9e
        L44:
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L42
            if (r1 != 0) goto L6f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L42
        L4e:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> L42
            if (r1 == 0) goto L6f
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> L42
            com.mbridge.msdk.foundation.entity.d r1 = (com.mbridge.msdk.foundation.entity.d) r1     // Catch: java.lang.Exception -> L42
            if (r1 == 0) goto L4e
            java.lang.String r3 = r1.a()     // Catch: java.lang.Exception -> L42
            boolean r3 = r2.equals(r3)     // Catch: java.lang.Exception -> L42
            if (r3 == 0) goto L4e
            java.lang.String r3 = r1.d()     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = r1.b()     // Catch: java.lang.Exception -> L42
            goto L72
        L6f:
            java.lang.String r0 = ""
            r3 = r0
        L72:
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L42
            if (r1 != 0) goto La7
            java.lang.String r1 = r4.H     // Catch: java.lang.Exception -> L42
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Exception -> L42
            if (r1 == 0) goto La7
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch: java.lang.Exception -> L42
            android.content.Context r1 = r1.d()     // Catch: java.lang.Exception -> L42
            com.mbridge.msdk.foundation.db.b r1 = com.mbridge.msdk.foundation.db.b.a(r1)     // Catch: java.lang.Exception -> L42
            java.lang.String r3 = r4.f27146b     // Catch: java.lang.Exception -> L42
            r1.b(r2, r3)     // Catch: java.lang.Exception -> L42
            java.lang.String r1 = r4.f27146b     // Catch: java.lang.Exception -> L42
            java.lang.String r2 = r4.H     // Catch: java.lang.Exception -> L42
            com.mbridge.msdk.foundation.same.buffer.b.a(r1, r2, r0)     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = r4.f27146b     // Catch: java.lang.Exception -> L42
            com.mbridge.msdk.foundation.same.buffer.b.e(r0)     // Catch: java.lang.Exception -> L42
            goto La7
        L9e:
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = "RewardMVVideoAdapter"
            com.mbridge.msdk.foundation.tools.p0.a(r1, r0)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a():void");
    }

    public void a(int i7, int i9, boolean z3, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        a(i7, i9, z3, "", this.f27122A, cVar);
    }

    public void a(int i7, int i9, boolean z3, String str, boolean z7, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        CampaignEx campaignEx;
        this.f27149e = i7;
        this.f27150f = i9;
        this.f27151g = z3;
        this.f27124C = str;
        this.f27122A = z7;
        boolean zB = false;
        this.f27140T = false;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f27168z;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0 && (campaignEx = this.f27168z.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
            this.f27168z.clear();
        }
        List<CampaignEx> list = this.f27142V;
        if (list != null) {
            list.clear();
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f27143W;
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.clear();
        }
        this.f27135O = false;
        this.f27136P = false;
        synchronized (this.f27157o) {
            try {
                if (this.f27137Q) {
                    this.f27137Q = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f27139S = false;
        this.f27138R = false;
        try {
            zB = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(this.f27145a);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardMVVideoAdapter", e2.getMessage());
            }
        }
        if (!zB) {
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is WebView is not available");
            if (cVar != null) {
                cVar.a(bVarA);
            }
            b("errorCode: 3507 errorMessage: data load failed, errorMsg is WebView is not available", cVar);
            return;
        }
        if (this.f27145a == null) {
            com.mbridge.msdk.foundation.error.b bVarA2 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null");
            if (cVar != null) {
                cVar.a(bVarA2);
            }
            b("errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null", cVar);
            return;
        }
        if (z0.a(this.f27146b)) {
            com.mbridge.msdk.foundation.error.b bVarA3 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null");
            if (cVar != null) {
                cVar.a(bVarA3);
            }
            b("errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null", cVar);
            return;
        }
        if (this.f27154l == null) {
            com.mbridge.msdk.foundation.error.b bVarA4 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is RewardUnitSetting is null");
            if (cVar != null) {
                cVar.a(bVarA4);
            }
            b("RewardUnitSetting is null", cVar);
            return;
        }
        d();
        c();
        p0.c("RewardMVVideoAdapter", "load 开始清除过期数据");
        b();
        a(str, z7, cVar);
    }

    private void b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.f27148d += list.size();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        com.mbridge.msdk.videocommon.setting.c cVar = this.f27154l;
        if (cVar == null || this.f27148d > cVar.r()) {
            this.f27148d = 0;
        }
        if (z0.b(this.f27146b)) {
            com.mbridge.msdk.reward.controller.a.a(this.f27146b, this.f27148d);
        }
    }

    private boolean b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002a A[Catch: Exception -> 0x0027, TryCatch #0 {Exception -> 0x0027, blocks: (B:4:0x0004, B:6:0x000a, B:14:0x0021, B:18:0x002f, B:20:0x004d, B:22:0x0055, B:24:0x0059, B:27:0x0062, B:29:0x007b, B:28:0x0070, B:30:0x0091, B:17:0x002a), top: B:36:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c r6, int r7) {
        /*
            r5 = this;
            java.lang.String r0 = "2000126"
            if (r6 == 0) goto Lb6
            boolean r1 = r6.A()     // Catch: java.lang.Exception -> L27
            if (r1 != 0) goto Lb6
            com.mbridge.msdk.foundation.same.report.metrics.e r1 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch: java.lang.Exception -> L27
            r1.<init>()     // Catch: java.lang.Exception -> L27
            r2 = 3
            java.lang.String r3 = "result"
            if (r7 == r2) goto L2a
            r2 = 880023(0xd6d97, float:1.233175E-39)
            if (r7 == r2) goto L2a
            r2 = 880041(0xd6da9, float:1.2332E-39)
            if (r7 == r2) goto L2a
            switch(r7) {
                case 10: goto L2a;
                case 11: goto L2a;
                case 12: goto L2a;
                default: goto L21;
            }
        L21:
            java.lang.String r7 = "1"
            r1.a(r3, r7)     // Catch: java.lang.Exception -> L27
            goto L2f
        L27:
            r6 = move-exception
            goto Laf
        L2a:
            java.lang.String r7 = "2"
            r1.a(r3, r7)     // Catch: java.lang.Exception -> L27
        L2f:
            java.lang.String r7 = "timeout"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L27
            r2.<init>()     // Catch: java.lang.Exception -> L27
            int r3 = r5.f27150f     // Catch: java.lang.Exception -> L27
            r2.append(r3)     // Catch: java.lang.Exception -> L27
            java.lang.String r3 = ""
            r2.append(r3)     // Catch: java.lang.Exception -> L27
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L27
            r1.a(r7, r2)     // Catch: java.lang.Exception -> L27
            com.mbridge.msdk.foundation.error.b r7 = r6.p()     // Catch: java.lang.Exception -> L27
            if (r7 == 0) goto L91
            java.lang.String r2 = "campaign_request_error"
            java.lang.Object r2 = r7.a(r2)     // Catch: java.lang.Exception -> L27
            if (r2 == 0) goto L91
            boolean r3 = r2 instanceof com.mbridge.msdk.foundation.same.net.exception.a     // Catch: java.lang.Exception -> L27
            if (r3 == 0) goto L91
            r3 = r2
            com.mbridge.msdk.foundation.same.net.exception.a r3 = (com.mbridge.msdk.foundation.same.net.exception.a) r3     // Catch: java.lang.Exception -> L27
            com.mbridge.msdk.foundation.same.net.toolbox.a r3 = r3.f25571c     // Catch: java.lang.Exception -> L27
            java.lang.String r4 = "code"
            if (r3 == 0) goto L70
            com.mbridge.msdk.foundation.same.net.exception.a r2 = (com.mbridge.msdk.foundation.same.net.exception.a) r2     // Catch: java.lang.Exception -> L27
            com.mbridge.msdk.foundation.same.net.toolbox.a r2 = r2.f25571c     // Catch: java.lang.Exception -> L27
            int r2 = r2.f25592d     // Catch: java.lang.Exception -> L27
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L27
            r1.a(r4, r2)     // Catch: java.lang.Exception -> L27
            goto L7b
        L70:
            int r2 = r7.b()     // Catch: java.lang.Exception -> L27
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L27
            r1.a(r4, r2)     // Catch: java.lang.Exception -> L27
        L7b:
            java.lang.String r2 = "reason"
            java.lang.String r3 = r7.g()     // Catch: java.lang.Exception -> L27
            r1.a(r2, r3)     // Catch: java.lang.Exception -> L27
            java.lang.String r2 = "err_desc"
            java.lang.String r7 = r7.d()     // Catch: java.lang.Exception -> L27
            r1.a(r2, r7)     // Catch: java.lang.Exception -> L27
            r7 = 0
            r6.a(r7)     // Catch: java.lang.Exception -> L27
        L91:
            java.lang.String r7 = "hst"
            java.lang.String r2 = r5.k()     // Catch: java.lang.Exception -> L27
            r1.a(r7, r2)     // Catch: java.lang.Exception -> L27
            java.lang.String r7 = "126_exclude"
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L27
            r1.a(r7, r2)     // Catch: java.lang.Exception -> L27
            r6.a(r0, r1)     // Catch: java.lang.Exception -> L27
            com.mbridge.msdk.reward.report.metrics.a r7 = com.mbridge.msdk.reward.report.metrics.a.a()     // Catch: java.lang.Exception -> L27
            r7.a(r0, r6)     // Catch: java.lang.Exception -> L27
            goto Lb6
        Laf:
            boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r7 == 0) goto Lb6
            r6.printStackTrace()
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a(com.mbridge.msdk.foundation.same.report.metrics.c, int):void");
    }

    private void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f27132L != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            if (cVar != null) {
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", cVar.o());
                messageObtain.setData(bundle);
            }
            this.f27132L.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f27132L != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            messageObtain.arg1 = i7;
            if (cVar != null) {
                cVar.b(true);
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", cVar.o());
                messageObtain.setData(bundle);
            }
            if (str.contains("exception")) {
                this.f27132L.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.f27132L.sendMessage(messageObtain);
            }
        }
    }

    private void a(j jVar, CampaignEx campaignEx) {
        if (jVar == null || jVar.a(campaignEx.getId())) {
            return;
        }
        com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
        gVar.a(campaignEx.getId());
        gVar.b(campaignEx.getFca());
        gVar.c(campaignEx.getFcb());
        gVar.a(0);
        gVar.d(0);
        gVar.a(System.currentTimeMillis());
        jVar.b(gVar);
    }

    private void a(String str, String str2, List<CampaignEx> list) {
        if (com.mbridge.msdk.videocommon.cache.a.a() != null) {
            com.mbridge.msdk.videocommon.cache.a.a().a(str, str2, list);
        }
    }

    public void a(com.mbridge.msdk.reward.adapter.a aVar) {
        this.j = aVar;
    }

    public void a(a.j jVar) {
        this.k = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.mbridge.msdk.reward.adapter.d a(com.mbridge.msdk.foundation.entity.CampaignUnit r6) throws java.lang.Throwable {
        /*
            r5 = this;
            r5.f27167y = r6
            com.mbridge.msdk.reward.adapter.d r0 = r5.b(r6)
            com.mbridge.msdk.reward.candidate.a r1 = new com.mbridge.msdk.reward.candidate.a
            java.lang.String r2 = r5.f27146b
            boolean r3 = r5.f27160r
            r1.<init>(r2, r3)
            java.util.concurrent.CopyOnWriteArrayList r2 = r0.b()
            java.lang.String r3 = r5.f27124C
            java.lang.String r4 = r5.f27146b
            r1.a(r2, r3, r5, r4)
            java.util.concurrent.CopyOnWriteArrayList r1 = r0.b()
            boolean r2 = r0.e()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L43
            int r2 = r0.d()
            if (r2 != 0) goto L30
            r1.clear()
            goto L3d
        L30:
            boolean r2 = r0.a()
            if (r2 == 0) goto L3d
            com.mbridge.msdk.foundation.same.report.metrics.c r6 = r6.getMetricsData()
            r5.b(r6)
        L3d:
            int r6 = r0.c()
            if (r6 == 0) goto L45
        L43:
            r6 = r4
            goto L46
        L45:
            r6 = r3
        L46:
            r5.a(r1, r4, r3, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a(com.mbridge.msdk.foundation.entity.CampaignUnit):com.mbridge.msdk.reward.adapter.d");
    }

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, boolean z3, boolean z7, boolean z10) {
        com.mbridge.msdk.foundation.same.report.metrics.c metricsData;
        try {
            if (z7) {
                this.f27142V = copyOnWriteArrayList;
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
                this.f27143W = copyOnWriteArrayList2;
                metricsData = a((List<CampaignEx>) copyOnWriteArrayList2);
            } else {
                metricsData = this.f27167y.getMetricsData();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardMVVideoAdapter", e2.getMessage());
            }
            metricsData = null;
        }
        a(this.f27167y, copyOnWriteArrayList);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            p0.c("RewardMVVideoAdapter", "onload load success size:" + copyOnWriteArrayList.size());
            if (z3) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                if (z7) {
                    eVar.a("cache", 1);
                } else {
                    eVar.a("cache", 2);
                }
                if (metricsData != null) {
                    metricsData.a("2000127", eVar);
                    metricsData.a("2000048", eVar);
                }
                a(metricsData);
            }
            List<CampaignEx> listB = com.mbridge.msdk.videocommon.cache.a.a().b(this.f27146b, 1, this.f27161s);
            if (listB != null && listB.size() > 0 && metricsData != null) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
                CampaignEx campaignEx = copyOnWriteArrayList.get(0);
                eVar2.a(BidResponsedEx.KEY_CID, campaignEx.getId());
                eVar2.a("price", "");
                eVar2.a("bid_tk", this.f27124C);
                eVar2.a("lrid", campaignEx.getLocalRequestId());
                CampaignEx campaignEx2 = listB.get(0);
                eVar2.a("cid_old", com.mbridge.msdk.foundation.same.c.a(listB));
                eVar2.a("price_old", "");
                eVar2.a("bid_tk_old", campaignEx2.getBidToken());
                eVar2.a("lrid_old", campaignEx2.getLocalRequestId());
                metricsData.a("m_load_overwrite", eVar2);
                com.mbridge.msdk.reward.report.metrics.a.a().a("m_load_overwrite", metricsData);
            }
            if (z10) {
                a(copyOnWriteArrayList);
                return;
            } else {
                this.f27141U = "campaign filtered";
                a(880021, "campaign filtered", metricsData);
                return;
            }
        }
        p0.c("RewardMVVideoAdapter", "onload load fail, callback campaign have not video");
        if (TextUtils.isEmpty(this.f27141U)) {
            this.f27141U = "APP ALREADY INSTALLED";
        }
        a(this.f27141U.contains("INSTALL") ? 880021 : 880003, this.f27141U, metricsData);
    }

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        CampaignUnit campaignUnit = this.f27167y;
        if (campaignUnit != null) {
            a(campaignUnit.getSessionId());
        }
        b(copyOnWriteArrayList);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            p0.c("RewardMVVideoAdapter", "#######onload 把广告存在本地 size:" + copyOnWriteArrayList.size());
            a(this.f27147c, this.f27146b, copyOnWriteArrayList);
        }
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        this.f27168z = copyOnWriteArrayList;
        a(campaignEx);
    }

    private void a(CampaignEx campaignEx) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>(this.f27168z);
        boolean zIsEmpty = TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        boolean z3 = !zIsEmpty;
        int nscpt = campaignEx.getNscpt();
        this.f27135O = false;
        this.f27136P = false;
        synchronized (this.f27157o) {
            try {
                if (this.f27137Q) {
                    this.f27137Q = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f27139S = false;
        this.f27138R = false;
        if (this.f27161s) {
            com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getBidToken(), campaignEx.getCampaignUnitId(), campaignEx.getEncryptPrice());
        }
        com.mbridge.msdk.reward.adapter.b.b().a(this.f27145a, z3, nscpt, this.f27161s, this.f27160r ? 287 : 94, this.f27147c, this.f27146b, campaignEx.getRequestId(), copyOnWriteArrayList, new C0252c(campaignEx, z3, copyOnWriteArrayList, nscpt), new d(campaignEx, z3, copyOnWriteArrayList, nscpt));
        if (zIsEmpty) {
            return;
        }
        com.mbridge.msdk.reward.adapter.b.b().a(this.f27145a, campaignEx, this.f27147c, this.f27146b, campaignEx.getRequestId(), new e(campaignEx, copyOnWriteArrayList, z3, nscpt));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, List<CampaignEx> list, List<CampaignEx> list2, boolean z3) {
        com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(str, list, list2, z3);
        if (list2 != null && list2.size() > 0) {
            for (CampaignEx campaignEx : list2) {
                if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                    StringBuilder sbC = AbstractC4428f.c(str, "_");
                    sbC.append(campaignEx.getId());
                    sbC.append("_");
                    sbC.append(campaignEx.getRequestId());
                    sbC.append("_");
                    sbC.append(campaignEx.getRewardTemplateMode().e());
                    com.mbridge.msdk.videocommon.a.e(sbC.toString());
                    com.mbridge.msdk.videocommon.a.b(campaignEx.getAdType(), campaignEx);
                }
            }
        }
        if (z3) {
            a(str, list, list2);
        }
        if (list == null || list.size() <= 0) {
            return;
        }
        try {
            CampaignEx campaignEx2 = list.get(0);
            com.mbridge.msdk.reward.candidate.a aVar = new com.mbridge.msdk.reward.candidate.a(str, this.f27160r);
            if (campaignEx2 == null || !TextUtils.isEmpty(campaignEx2.getNLRid())) {
                return;
            }
            aVar.a(campaignEx2.getLocalRequestId(), campaignEx2.getRequestId(), 1, campaignEx2.getEcppv());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.String r12, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r13, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r14) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a(java.lang.String, java.util.List, java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, List<CampaignEx> list, boolean z3, String str2) {
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getEcppv()) && !TextUtils.isEmpty(str2)) {
                com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(str, (CampaignEx) null, z3, str2);
                return;
            } else {
                com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(str, list, z3);
                return;
            }
        }
        com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(str, (CampaignEx) null, z3, str2);
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.f27145a, cVar, new f());
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(CampaignUnit campaignUnit, List<CampaignEx> list) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new g(campaignUnit));
    }

    private void a(String str) {
        if (z0.b(str)) {
            com.mbridge.msdk.reward.controller.a.f27240c0 = str;
        }
    }

    public void a(int i7, int i9, int i10) {
        this.f27164v = i7;
        this.f27165w = i9;
        this.f27166x = i10;
    }

    public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f27154l != null && TextUtils.isEmpty(str)) {
            int iQ = this.f27154l.q() * 1000;
            List<CampaignEx> list = this.f27144X;
            if (list != null && list.size() > 0) {
                if (System.currentTimeMillis() - this.f27144X.get(0).getTimestamp() < iQ) {
                    b("hit ltorwc", cVar);
                    return;
                }
            }
        }
        b(str, this.f27122A, cVar);
    }

    public void a(String str, boolean z3, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.foundation.same.threadpool.a.f().execute(new i(str, cVar));
        if (this.f27132L != null) {
            h hVar = new h(str, cVar);
            this.f27125D = hVar;
            this.f27132L.postDelayed(hVar, 90000L);
            return;
        }
        b(str, z3, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(Message message) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        if (message == null) {
            return cVar;
        }
        try {
            Bundle data = message.getData();
            return data != null ? com.mbridge.msdk.foundation.same.report.metrics.d.b().b(data.getString("metrics_data_lrid")) : cVar;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return cVar;
            }
            e2.printStackTrace();
            return cVar;
        }
    }

    private com.mbridge.msdk.foundation.same.report.metrics.c a(List<CampaignEx> list) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        String localRequestId = "";
        if (list != null) {
            try {
                if (list.size() > 0) {
                    if (list.get(0) != null) {
                        localRequestId = list.get(0).getLocalRequestId();
                    }
                    if (com.mbridge.msdk.foundation.same.report.metrics.d.b().c().containsKey(localRequestId)) {
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(localRequestId);
                        if (cVar2 == null) {
                            try {
                                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            } catch (Exception e2) {
                                e = e2;
                                cVar = cVar2;
                                if (MBridgeConstans.DEBUG) {
                                    e.printStackTrace();
                                }
                            }
                        } else {
                            cVar = cVar2;
                        }
                    }
                    cVar.i(localRequestId);
                    cVar.b(list);
                }
            } catch (Exception e10) {
                e = e10;
            }
        }
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("cache", 1);
        eVar.a(CampaignEx.JSON_KEY_HB, 1);
        eVar.a("auto_load", 2);
        cVar.a("2000127", eVar);
        cVar.a("2000048", eVar);
        cVar.a(this.f27160r ? 287 : 94);
        cVar.h("1");
        cVar.f("2");
        if (!TextUtils.isEmpty(localRequestId)) {
            com.mbridge.msdk.foundation.same.report.metrics.d.b().c().put(localRequestId, cVar);
        }
        return cVar;
    }

    private void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.e eVar, List<CampaignEx> list) {
        if (cVar != null) {
            if (list != null) {
                try {
                    if (list.size() > 0) {
                        cVar.b(list);
                        CampaignEx campaignEx = list.get(0);
                        if (campaignEx != null) {
                            cVar.i(campaignEx.getLocalRequestId());
                        }
                        cVar.b(list);
                    }
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            a(false, cVar, eVar);
        }
    }

    private void a(boolean z3, com.mbridge.msdk.foundation.same.report.metrics.c cVar, List<CampaignEx> list) {
        if (cVar == null) {
            cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx != null) {
                cVar.i(campaignEx.getLocalRequestId());
            }
            cVar.b(list);
        }
        a(z3, cVar, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
    }

    private void a(boolean z3, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        if (eVar == null) {
            eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        }
        cVar.n(this.f27146b);
        cVar.a(this.f27160r ? 287 : 94);
        eVar.a("result", Integer.valueOf(z3 ? 1 : 2));
        eVar.a("bid_tk", this.f27124C);
        eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(this.f27161s ? 1 : 0));
        cVar.a("m_offer_ready", eVar);
        com.mbridge.msdk.reward.report.metrics.a.a().a("m_offer_ready", cVar);
    }
}
