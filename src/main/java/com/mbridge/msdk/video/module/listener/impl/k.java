package com.mbridge.msdk.video.module.listener.impl;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.z0;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class k extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f29918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected CampaignEx f29919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<CampaignEx> f29920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f29921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.download.a f29922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.entity.c f29923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f29924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String f29925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected com.mbridge.msdk.video.module.listener.a f29926i;
    protected int j;
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f29927l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f29928m = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k kVar = k.this;
                if (!kVar.f29918a || kVar.f29919b == null || !z0.b(kVar.f29924g) || com.mbridge.msdk.foundation.controller.c.m().d() == null) {
                    return;
                }
                com.mbridge.msdk.foundation.db.i iVarA = com.mbridge.msdk.foundation.db.i.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                com.mbridge.msdk.foundation.entity.f fVar = new com.mbridge.msdk.foundation.entity.f();
                fVar.a(System.currentTimeMillis());
                fVar.b(k.this.f29924g);
                fVar.a(k.this.f29919b.getId());
                iVarA.a(fVar);
            } catch (Throwable th) {
                p0.b("NotifyListener", th.getMessage(), th);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k kVar = k.this;
                if (kVar.f29918a && kVar.f29919b != null && z0.b(kVar.f29924g)) {
                    com.mbridge.msdk.videocommon.cache.a aVarA = com.mbridge.msdk.videocommon.cache.a.a();
                    k kVar2 = k.this;
                    aVarA.a(kVar2.f29919b, kVar2.f29924g);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
            try {
                com.mbridge.msdk.videocommon.cache.a aVarA2 = com.mbridge.msdk.videocommon.cache.a.a();
                k kVar3 = k.this;
                aVarA2.b(kVar3.f29925h, kVar3.f29919b.getAdType());
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                }
            } catch (Throwable th) {
                p0.a("NotifyListener", th.getMessage());
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).b(k.this.f29919b.getId());
            } catch (Throwable th) {
                p0.b("NotifyListener", th.getMessage(), th);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.videocommon.download.a aVar;
            try {
                if (r0.a().a("c_r_v_f_w_s_e", false)) {
                    return;
                }
                k kVar = k.this;
                if (!kVar.f29918a || (aVar = kVar.f29922e) == null) {
                    return;
                }
                if (aVar.c() != null && !TextUtils.isEmpty(k.this.f29922e.c().getVideoUrlEncode())) {
                    com.mbridge.msdk.foundation.db.m.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(k.this.f29922e.c().getVideoUrlEncode());
                }
                if (TextUtils.isEmpty(k.this.f29922e.k())) {
                    return;
                }
                File file = new File(k.this.f29922e.k());
                if (file.exists() && file.isFile() && file.delete()) {
                    p0.a("NotifyListener", "DEL File :" + file.getAbsolutePath());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public k(CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, com.mbridge.msdk.videocommon.entity.c cVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i7, boolean z3) {
        this.f29921d = false;
        this.f29926i = new f();
        this.j = 1;
        if (!z3 && campaignEx != null && z0.b(str2) && aVar != null && aVar2 != null) {
            this.f29919b = campaignEx;
            this.f29925h = str;
            this.f29924g = str2;
            this.f29922e = aVar;
            this.f29923f = cVar;
            this.f29926i = aVar2;
            this.f29918a = true;
            this.j = i7;
            this.f29921d = false;
            return;
        }
        if (!z3 || campaignEx == null || !z0.b(str2) || aVar2 == null) {
            return;
        }
        this.f29919b = campaignEx;
        this.f29925h = str;
        this.f29924g = str2;
        this.f29922e = aVar;
        this.f29923f = cVar;
        this.f29926i = aVar2;
        this.f29918a = true;
        this.j = i7;
        this.f29921d = true;
    }

    private void d() {
        if (!this.f29918a || com.mbridge.msdk.foundation.same.buffer.b.k == null || TextUtils.isEmpty(this.f29919b.getId())) {
            return;
        }
        com.mbridge.msdk.foundation.same.buffer.b.a(this.f29924g, this.f29919b, "reward");
    }

    private void f() {
        if (this.f29919b != null) {
            try {
                HashMap map = new HashMap();
                List<com.mbridge.msdk.foundation.entity.d> listA = com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(this.f29919b.getCampaignUnitId(), this.f29919b.getRequestId());
                if (listA == null || listA.size() <= 0 || listA.get(0) == null) {
                    return;
                }
                if (listA.get(0).c() == 1) {
                    map.put("encrypt_p=", "encrypt_p=" + listA.get(0).b());
                    map.put("irlfa=", "irlfa=1");
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        CampaignEx campaignEx = this.f29919b;
                        campaignEx.setImpressionURL(campaignEx.getImpressionURL().replaceAll(str, str2));
                        CampaignEx campaignEx2 = this.f29919b;
                        campaignEx2.setOnlyImpressionURL(campaignEx2.getOnlyImpressionURL().replaceAll(str, str2));
                    }
                }
                p0.a("BidReplaceCampignDao", "removeReplace count " + com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(this.f29919b.getRequestId()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void m() {
        new Thread(new c()).start();
    }

    public void a(CampaignEx campaignEx) {
        this.f29919b = campaignEx;
    }

    public void b(int i7) {
        if (this.f29919b != null) {
            if (i7 == 1 || i7 == 2) {
                com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29919b, i7, this.j);
            }
        }
    }

    public void c() {
        a aVar = new a();
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
        } else {
            aVar.run();
        }
    }

    public void e() {
        d dVar = new d();
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(dVar);
        } else {
            dVar.run();
        }
    }

    public void g() {
        if (!this.f29918a || this.f29919b == null) {
            return;
        }
        com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("2000061", this.f29919b.getId(), this.f29919b.getRequestId(), this.f29919b.getRequestIdNotice(), this.f29924g, l0.s(com.mbridge.msdk.foundation.controller.c.m().d()));
        nVar.b(this.f29919b.isMraid() ? com.mbridge.msdk.foundation.entity.n.f25357N : com.mbridge.msdk.foundation.entity.n.f25358O);
        com.mbridge.msdk.foundation.same.report.g.b(nVar, com.mbridge.msdk.foundation.controller.c.m().d(), this.f29924g);
    }

    public void h() {
        String str;
        try {
            if (!this.f29918a || this.k || TextUtils.isEmpty(this.f29919b.getImpressionURL())) {
                return;
            }
            this.k = true;
            if (this.f29919b.isBidCampaign()) {
                f();
            }
            String impressionURL = this.f29919b.getImpressionURL();
            if (this.f29919b.getSpareOfferFlag() == 1) {
                str = impressionURL + "&to=1&cbt=" + this.f29919b.getCbt() + "&tmorl=" + this.j;
            } else {
                str = impressionURL + "&to=0&cbt=" + this.f29919b.getCbt() + "&tmorl=" + this.j;
            }
            com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29919b, this.f29924g, str, false, true, com.mbridge.msdk.click.retry.a.f24561m);
            com.mbridge.msdk.video.module.report.b.d(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29919b);
            m();
            d();
        } catch (Throwable th) {
            p0.b("NotifyListener", th.getMessage(), th);
        }
    }

    public void i() {
        CampaignEx campaignEx;
        Map<String, Long> map;
        String str;
        try {
            CampaignEx campaignEx2 = this.f29919b;
            if (campaignEx2 != null && campaignEx2.isDynamicView() && this.f29921d && !this.f29919b.isCampaignIsFiltered()) {
                this.f29927l = true;
                return;
            }
            if (!this.f29918a || (campaignEx = this.f29919b) == null || TextUtils.isEmpty(campaignEx.getOnlyImpressionURL()) || (map = com.mbridge.msdk.foundation.same.buffer.b.f25513l) == null || map.containsKey(this.f29919b.getOnlyImpressionURL()) || this.f29927l) {
                return;
            }
            com.mbridge.msdk.foundation.same.buffer.b.f25513l.put(this.f29919b.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
            String onlyImpressionURL = this.f29919b.getOnlyImpressionURL();
            if (this.f29919b.getSpareOfferFlag() == 1) {
                str = onlyImpressionURL + "&to=1&cbt=" + this.f29919b.getCbt() + "&tmorl=" + this.j;
            } else {
                str = onlyImpressionURL + "&to=0&cbt=" + this.f29919b.getCbt() + "&tmorl=" + this.j;
            }
            String str2 = str;
            if (!this.f29921d || this.f29919b.isCampaignIsFiltered()) {
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29919b, this.f29924g, str2, false, true, com.mbridge.msdk.click.retry.a.f24562n);
                b();
            }
            this.f29927l = true;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void j() {
        CampaignEx campaignEx;
        List<String> pv_urls;
        try {
            if (!this.f29918a || this.f29928m || (campaignEx = this.f29919b) == null) {
                return;
            }
            this.f29928m = true;
            if ((campaignEx.isDynamicView() && this.f29921d && !this.f29919b.isCampaignIsFiltered()) || (pv_urls = this.f29919b.getPv_urls()) == null || pv_urls.size() <= 0) {
                return;
            }
            Iterator<String> it = pv_urls.iterator();
            while (it.hasNext()) {
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29919b, this.f29924g, it.next(), false, true);
            }
        } catch (Throwable th) {
            p0.b("NotifyListener", th.getMessage());
        }
    }

    public void k() {
        CampaignEx campaignEx = this.f29919b;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getCampaignUnitId()) || this.f29919b.getNativeVideoTracking() == null || this.f29919b.getNativeVideoTracking().i() == null) {
            return;
        }
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        CampaignEx campaignEx2 = this.f29919b;
        com.mbridge.msdk.click.a.a(contextD, campaignEx2, campaignEx2.getCampaignUnitId(), this.f29919b.getNativeVideoTracking().i(), false, false);
    }

    public void l() {
        com.mbridge.msdk.videocommon.download.a aVar = this.f29922e;
        if (aVar != null) {
            aVar.d(true);
        }
    }

    public void a(List<CampaignEx> list) {
        this.f29920c = list;
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i7, Object obj) {
        super.a(i7, obj);
        this.f29926i.a(i7, obj);
    }

    public void b() {
        try {
            b bVar = new b();
            if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(bVar);
            } else {
                bVar.run();
            }
        } catch (Throwable th) {
            p0.b("NotifyListener", th.getMessage(), th);
        }
    }

    public void a(int i7, String str) {
        if (this.f29919b != null) {
            com.mbridge.msdk.foundation.same.report.g.c(new com.mbridge.msdk.foundation.entity.n("2000062", this.f29919b.getId(), this.f29919b.getRequestId(), this.f29919b.getRequestIdNotice(), this.f29924g, l0.s(com.mbridge.msdk.foundation.controller.c.m().d()), i7, str), com.mbridge.msdk.foundation.controller.c.m().d(), this.f29924g);
        }
    }

    public void b(String str) {
        try {
            if (this.f29919b != null) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("url", this.f29919b.getVideoUrlEncode());
                eVar.a("reason", str);
                String noticeUrl = this.f29919b.getNoticeUrl();
                String clickURL = this.f29919b.getClickURL();
                if (TextUtils.isEmpty(noticeUrl)) {
                    if (!TextUtils.isEmpty(clickURL)) {
                        eVar.a("offer_url", clickURL);
                    }
                } else {
                    eVar.a("offer_url", noticeUrl);
                }
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000021", this.f29919b, eVar);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(int i7) {
        CampaignEx campaignEx = this.f29919b;
        if (campaignEx != null) {
            String noticeUrl = campaignEx.getNoticeUrl();
            if (TextUtils.isEmpty(noticeUrl)) {
                return;
            }
            if (i7 == 1 || i7 == 2) {
                if (!noticeUrl.contains("endscreen_type")) {
                    StringBuilder sb2 = new StringBuilder(noticeUrl);
                    if (noticeUrl.contains("?")) {
                        sb2.append("&endscreen_type=");
                        sb2.append(i7);
                    } else {
                        sb2.append("?endscreen_type=");
                        sb2.append(i7);
                    }
                    noticeUrl = sb2.toString();
                } else if (i7 == 2) {
                    if (noticeUrl.contains("endscreen_type=1")) {
                        noticeUrl = noticeUrl.replace("endscreen_type=1", "endscreen_type=2");
                    }
                } else if (noticeUrl.contains("endscreen_type=2")) {
                    noticeUrl = noticeUrl.replace("endscreen_type=2", "endscreen_type=1");
                }
                this.f29919b.setNoticeUrl(noticeUrl);
            }
        }
    }

    public void a() {
        com.mbridge.msdk.videocommon.download.b.getInstance().a(false);
    }

    public void a(String str) {
        List<CampaignEx> list;
        if (this.f29919b == null || (list = this.f29920c) == null || list.size() == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("camp_position")) {
                this.f29919b = this.f29920c.get(jSONObject.getInt("camp_position"));
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("NotifyListener", e2.getMessage());
            }
        }
    }
}
