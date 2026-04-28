package com.mbridge.msdk.mbbanner.common.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.out.MBridgeIds;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f26225n = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f26226a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.data.b f26228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.util.a f26229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.listener.b f26230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.listener.d f26231f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26227b = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f26232g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Timer f26233h = new Timer();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile List<String> f26234i = new ArrayList();
    private volatile boolean j = false;
    private volatile boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile boolean f26235l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f26236m = "";

    public class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26238b;

        public a(String str, CampaignEx campaignEx) {
            this.f26237a = str;
            this.f26238b = campaignEx;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (b.this.f26232g) {
                return;
            }
            b.this.f26232g = true;
            b.this.a(this.f26237a, -1, "", false, this.f26238b);
        }
    }

    public class c extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f26244c;

        public c(String str, CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.f26242a = str;
            this.f26243b = campaignEx;
            this.f26244c = context;
        }

        @Override // com.mbridge.msdk.foundation.same.c.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f26242a);
            cVar.a(str, eVar);
            com.mbridge.msdk.mbbanner.common.report.a.a(str, cVar, this.f26243b, this.f26244c, null);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignUnit f26246a;

        public d(CampaignUnit campaignUnit) {
            this.f26246a = campaignUnit;
        }

        @Override // java.lang.Runnable
        public void run() {
            p0.c(b.f26225n, "在单独子线程保存数据库 开始");
            j.a(g.a(b.this.f26226a)).a();
            CampaignUnit campaignUnit = this.f26246a;
            if (campaignUnit != null && campaignUnit.getAds() != null && this.f26246a.getAds().size() > 0) {
                BannerUtils.uisList(b.this.f26226a, this.f26246a.getAds());
            }
            p0.c(b.f26225n, "在单独子线程保存数据库 完成");
        }
    }

    public static class e implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f26248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f26249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CampaignEx f26250c;

        public e(b bVar, String str, CampaignEx campaignEx) {
            this.f26248a = bVar;
            this.f26249b = str;
            this.f26250c = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                p0.c(b.f26225n, "DownloadImageListener campaign image fail");
            }
            b bVar = this.f26248a;
            if (bVar != null) {
                bVar.a(this.f26249b, 1, str2, false, this.f26250c);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f26249b, this.f26250c.getCurrentLocalRid());
                cVarA.a(this.f26250c);
                cVarA.e(10);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                cVarA.e(10);
                eVar.a("resource_type", 10);
                eVar.a("result", 3);
                eVar.a("url", str2);
                com.mbridge.msdk.mbbanner.common.report.a.a("m_download_end", cVarA, eVar);
            } catch (Throwable th) {
                p0.b(b.f26225n, th.getMessage());
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (MBridgeConstans.DEBUG) {
                p0.c(b.f26225n, "DownloadImageListener campaign image success");
            }
            b bVar = this.f26248a;
            if (bVar != null) {
                bVar.a(this.f26249b, 1, str, true, this.f26250c);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f26249b, this.f26250c.getCurrentLocalRid());
                cVarA.a(this.f26250c);
                cVarA.e(10);
                cVarA.e(10);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("resource_type", 10);
                eVar.a("result", 1);
                eVar.a("url", str);
                com.mbridge.msdk.mbbanner.common.report.a.a("m_download_end", cVarA, eVar);
            } catch (Throwable th) {
                p0.b(b.f26225n, th.getMessage());
            }
        }
    }

    public b(Context context, com.mbridge.msdk.mbbanner.common.data.b bVar, com.mbridge.msdk.mbbanner.common.listener.b bVar2, com.mbridge.msdk.mbbanner.common.util.a aVar) {
        this.f26226a = context.getApplicationContext();
        this.f26228c = bVar;
        this.f26230e = bVar2;
        this.f26229d = aVar;
    }

    private void b(String str, List<CampaignEx> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (CampaignEx campaignEx : list) {
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                this.f26234i.add(campaignEx.getImageUrl());
                com.mbridge.msdk.foundation.same.image.b.a(this.f26226a).a(campaignEx.getImageUrl(), new e(this, str, campaignEx));
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(str, campaignEx.getCurrentLocalRid());
                cVarA.a(campaignEx);
                cVarA.e(10);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("resource_type", 10);
                com.mbridge.msdk.mbbanner.common.report.a.a("m_download_start", cVarA, eVar);
            }
        }
    }

    private void a(String str, int i7) {
        if (this.f26235l) {
            return;
        }
        if ((this.j || this.k) && this.f26234i.size() == 0) {
            p0.c(f26225n, "在子线程处理业务逻辑 完成");
            this.f26232g = true;
            this.f26235l = true;
            this.f26233h.cancel();
            this.f26229d.a(this.f26230e, str, i7);
            this.f26231f.a(str);
        }
    }

    private void a(String str, CampaignEx campaignEx) {
        String str2 = f26225n;
        p0.c(str2, "在子线程处理业务逻辑 完成");
        p0.c(str2, "downloadResource--> Fail");
        this.f26232g = true;
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880027);
        MBridgeIds mBridgeIds = new MBridgeIds();
        mBridgeIds.setUnitId(str);
        bVar.a(mBridgeIds);
        bVar.b(this.f26228c.a());
        bVar.a(campaignEx);
        this.f26229d.b(this.f26230e, bVar);
        this.f26231f.a(str);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.manager.b$b, reason: collision with other inner class name */
    public class C0229b extends com.mbridge.msdk.mbbanner.common.response.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.data.a f26240c;

        public C0229b(com.mbridge.msdk.mbbanner.common.data.a aVar) {
            this.f26240c = aVar;
        }

        @Override // com.mbridge.msdk.mbbanner.common.response.a
        public void a(CampaignUnit campaignUnit) throws Throwable {
            try {
                p0.c(b.f26225n, "requestCampaign--> Succeed");
                campaignUnit.setLocalRequestId(this.f26240c.b());
                b.this.f26229d.a(b.this.f26230e, campaignUnit, this.unitId);
                b.this.a(this.unitId, this.f26240c.b(), campaignUnit);
            } catch (Exception e2) {
                p0.c(b.f26225n, "requestCampaign--> Fail with exception = " + e2.getMessage());
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880000);
                bVar.a(new MBridgeIds(this.placementId, this.unitId));
                bVar.b(this.f26240c.b());
                bVar.a((campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().isEmpty()) ? null : campaignUnit.getAds().get(0));
                bVar.a((Throwable) e2);
                b.this.f26229d.a(b.this.f26230e, bVar);
                b.this.f26231f.a(this.unitId);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.response.a
        public void a(int i7, String str) {
            p0.c(b.f26225n, "requestCampaign--> Fail errorCode:" + i7 + " msg:" + str);
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880003);
            bVar.c(i7 + "#" + str);
            bVar.a(new MBridgeIds(this.placementId, this.unitId));
            bVar.b(this.f26240c.b());
            b.this.f26229d.a(b.this.f26230e, bVar);
            b.this.f26231f.a(this.unitId);
        }
    }

    private void b(String str, String str2, CampaignEx campaignEx) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        a(str, 3, str2, true, campaignEx);
    }

    private String b() {
        return this.f26228c.d();
    }

    private void b(String str) {
        this.f26228c.b(str);
    }

    public void a(String str, int i7, String str2, boolean z3, CampaignEx campaignEx) {
        if (!z3) {
            if (i7 == -1) {
                p0.b(f26225n, " unitId =" + str + " --> time out!");
            }
            this.f26233h.cancel();
            a(str, campaignEx);
            return;
        }
        if (i7 == 1) {
            p0.c(f26225n, "downloadResource--> Success Image");
            synchronized (this) {
                try {
                    this.f26234i.remove(str2);
                    if (this.f26234i.size() == 0) {
                        a(str, i7);
                    }
                } finally {
                }
            }
            return;
        }
        if (i7 == 2) {
            p0.c(f26225n, "downloadResource--> Success banner_html");
            this.k = true;
            a(str, i7);
        } else if (i7 == 3) {
            p0.c(f26225n, "downloadResource--> Success banner_url");
            this.j = true;
            a(str, i7);
        }
    }

    private void a(String str, int i7, CampaignEx campaignEx) {
        this.f26233h.schedule(new a(str, campaignEx), i7);
    }

    public void a(String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.d dVar) {
        boolean z3;
        try {
            p0.c(f26225n, "requestCampaign--> started");
            this.f26231f = dVar;
            C0229b c0229b = new C0229b(aVar);
            c0229b.setUnitId(str2);
            c0229b.setPlacementId(str);
            c0229b.setAdType(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL);
            com.mbridge.msdk.mbbanner.common.request.a aVar2 = new com.mbridge.msdk.mbbanner.common.request.a(this.f26226a);
            this.f26227b = a(str2);
            com.mbridge.msdk.foundation.same.net.wrapper.e eVarA = com.mbridge.msdk.mbbanner.common.data.c.a(false, this.f26226a, str2, b(), this.f26227b, aVar);
            String strD = u0.d(str2);
            if (!TextUtils.isEmpty(strD)) {
                eVarA.a("j", strD);
            }
            String strA = aVar.a();
            if (TextUtils.isEmpty(strA)) {
                z3 = false;
            } else {
                c0229b.a(strA);
                z3 = true;
            }
            this.f26229d.a(z3);
            aVar2.choiceV3OrV5BySetting(1, eVarA, c0229b, strA, 30000L);
        } catch (Exception e2) {
            p0.b(f26225n, e2.getMessage());
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880002);
            bVar.a(new MBridgeIds(str, str2));
            this.f26229d.a(this.f26230e, bVar);
            this.f26231f.a(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, CampaignUnit campaignUnit) throws Throwable {
        com.mbridge.msdk.foundation.error.b bVar;
        CampaignEx campaignEx;
        if (campaignUnit == null) {
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880003);
            MBridgeIds mBridgeIds = new MBridgeIds();
            mBridgeIds.setUnitId(str);
            bVar2.a(mBridgeIds);
            bVar2.b(str2);
            this.f26229d.a(this.f26230e, bVar2);
            this.f26231f.a(str);
            return;
        }
        List<CampaignEx> listA = a(str, campaignUnit);
        a(campaignUnit);
        int i7 = 0;
        if (listA != null && listA.size() != 0) {
            p0.c(f26225n, "在子线程处理业务逻辑 开始");
            CampaignEx campaignEx2 = listA.get(0);
            a(str, 60000, campaignEx2);
            b(campaignUnit.getSessionId());
            a(str, listA);
            String strTrim = campaignEx2.getBannerUrl().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                b(str, strTrim, campaignEx2);
                if (listA.size() > 0) {
                    while (i7 < listA.size()) {
                        listA.get(i7).setBannerUrl(campaignEx2.getBannerUrl());
                        listA.get(i7).setHasMBTplMark(true);
                        i7++;
                    }
                }
            } else {
                String strTrim2 = campaignEx2.getBannerHtml().trim();
                if (!TextUtils.isEmpty(strTrim2)) {
                    String strA = a(str, strTrim2, campaignEx2);
                    if (listA.size() > 0) {
                        while (i7 < listA.size()) {
                            listA.get(i7).setBannerHtml(strA);
                            listA.get(i7).setHasMBTplMark(strTrim2.contains("<MBTPLMARK>"));
                            i7++;
                        }
                    }
                } else {
                    this.k = true;
                    this.j = true;
                }
            }
            b(str, listA);
            return;
        }
        p0.c(f26225n, "tryDownloadOnLoadSuccess 返回的campaign 没有符合下载规则的");
        if (this.f26236m.contains("INSTALLED")) {
            bVar = new com.mbridge.msdk.foundation.error.b(880021, "APP ALREADY INSTALLED");
        } else {
            bVar = new com.mbridge.msdk.foundation.error.b(880003);
        }
        MBridgeIds mBridgeIds2 = new MBridgeIds();
        mBridgeIds2.setUnitId(str);
        bVar.a(mBridgeIds2);
        bVar.b(str2);
        if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0 && (campaignEx = campaignUnit.getAds().get(0)) != null) {
            bVar.a(campaignEx);
        }
        this.f26229d.a(this.f26230e, bVar);
        this.f26231f.a(str);
    }

    private List<CampaignEx> a(String str, CampaignUnit campaignUnit) {
        ArrayList arrayList = new ArrayList();
        if (campaignUnit != null) {
            try {
                if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                    ArrayList<CampaignEx> ads = campaignUnit.getAds();
                    p0.c(f26225n, "getNeedShowList 总共返回的campaign有：" + ads.size());
                    x.a(ads);
                    for (int i7 = 0; i7 < ads.size(); i7++) {
                        CampaignEx campaignEx = ads.get(i7);
                        if (campaignEx != null && campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getBannerUrl()) || !TextUtils.isEmpty(campaignEx.getBannerHtml()) || !TextUtils.isEmpty(campaignEx.getImageUrl()))) {
                            if (u0.c(campaignEx)) {
                                campaignEx.setRtinsType(u0.c(this.f26226a, campaignEx.getPackageName()) ? 1 : 2);
                            }
                            if (com.mbridge.msdk.foundation.same.c.b(this.f26226a, campaignEx)) {
                                arrayList.add(campaignEx);
                            } else {
                                u0.a(str, campaignEx, com.mbridge.msdk.foundation.same.a.f25496x);
                                this.f26236m = "APP ALREADY INSTALLED";
                            }
                            a(campaignEx, this.f26226a, (com.mbridge.msdk.foundation.same.report.metrics.c) null, str, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
                        }
                    }
                    p0.c(f26225n, "getNeedShowList 返回有以下带有视频素材的campaign：" + arrayList.size());
                }
            } catch (Exception e2) {
                p0.b(f26225n, e2.getMessage());
            }
        }
        return arrayList;
    }

    private void a(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, context, cVar, new c(str, campaignEx, context, aVar));
        } catch (Exception e2) {
            p0.b(f26225n, e2.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(java.lang.String r14, java.lang.String r15, com.mbridge.msdk.foundation.entity.CampaignEx r16) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            java.lang.String r1 = ""
            if (r0 != 0) goto Lb7
            r2 = 0
            com.mbridge.msdk.foundation.same.directory.c r0 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_HTML     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            java.lang.String r0 = com.mbridge.msdk.foundation.same.directory.e.b(r0)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.b1.b(r15)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            if (r4 == 0) goto L2b
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            goto L2b
        L26:
            r0 = move-exception
            goto La3
        L29:
            r0 = move-exception
            goto L5d
        L2b:
            java.lang.String r4 = ".html"
            java.lang.String r3 = r3.concat(r4)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            android.net.Uri r0 = android.net.Uri.parse(r15)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            r0.getPath()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            byte[] r0 = r15.getBytes()     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L58
            r3.write(r0)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L58
            r3.flush()     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L58
            java.lang.String r1 = r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L58
            r3.close()     // Catch: java.lang.Exception -> L54
            goto L75
        L54:
            r0 = move-exception
            goto L6c
        L56:
            r0 = move-exception
            goto L5a
        L58:
            r0 = move-exception
            goto L5c
        L5a:
            r1 = r0
            goto La5
        L5c:
            r2 = r3
        L5d:
            java.lang.String r3 = com.mbridge.msdk.mbbanner.common.manager.b.f26225n     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L26
            com.mbridge.msdk.foundation.tools.p0.b(r3, r0)     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L75
            r2.close()     // Catch: java.lang.Exception -> L54
            goto L75
        L6c:
            java.lang.String r2 = com.mbridge.msdk.mbbanner.common.manager.b.f26225n
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.p0.b(r2, r0)
        L75:
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L98
            boolean r2 = r0.isFile()
            if (r2 == 0) goto L98
            boolean r0 = r0.canRead()
            if (r0 != 0) goto L8d
            goto L98
        L8d:
            r4 = 2
            r6 = 1
            r2 = r13
            r3 = r14
            r5 = r15
            r7 = r16
            r2.a(r3, r4, r5, r6, r7)
            goto Lb7
        L98:
            r9 = 2
            r11 = 0
            r7 = r13
            r8 = r14
            r10 = r15
            r12 = r16
            r7.a(r8, r9, r10, r11, r12)
            goto Lb7
        La3:
            r1 = r0
            r3 = r2
        La5:
            if (r3 == 0) goto Lb6
            r3.close()     // Catch: java.lang.Exception -> Lab
            goto Lb6
        Lab:
            r0 = move-exception
            r2 = r0
            java.lang.String r0 = com.mbridge.msdk.mbbanner.common.manager.b.f26225n
            java.lang.String r2 = r2.getMessage()
            com.mbridge.msdk.foundation.tools.p0.b(r0, r2)
        Lb6:
            throw r1
        Lb7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbanner.common.manager.b.a(java.lang.String, java.lang.String, com.mbridge.msdk.foundation.entity.CampaignEx):java.lang.String");
    }

    private void a(CampaignUnit campaignUnit) {
        new Thread(new d(campaignUnit)).start();
    }

    private int a(String str) {
        try {
            int iC = this.f26228c.c();
            if (iC > this.f26228c.b()) {
                return 0;
            }
            return iC;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    private void a(String str, List<CampaignEx> list) {
        int size = this.f26227b;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    size += list.size();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (size > this.f26228c.b()) {
            p0.c(f26225n, "saveNextOffset 重置offset为0");
            size = 0;
        }
        p0.c(f26225n, "saveNextOffset 算出 下次的offset是:" + size);
        if (z0.b(str)) {
            this.f26228c.a(size);
        }
    }
}
