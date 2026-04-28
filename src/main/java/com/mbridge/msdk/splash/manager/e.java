package com.mbridge.msdk.splash.manager;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.splash.common.c;
import com.mbridge.msdk.splash.manager.g;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static String f27741A = "SplashLoadManager";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f27743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f27744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f27745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.splash.middle.b f27746e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MBSplashView f27748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f27749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f27750i;
    private int j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f27751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f27752m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f27753n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f27754o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile boolean f27755p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f27756q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private H5DownLoadManager.ZipDownloadListener f27757r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f27758s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f27759t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f27761v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<CampaignEx> f27762w;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f27760u = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f27763x = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Handler f27764y = new c(Looper.getMainLooper());

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Runnable f27765z = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f27747f = com.mbridge.msdk.foundation.controller.c.m().d();

    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) throws Throwable {
            super.handleMessage(message);
            int i7 = message.what;
            if (i7 == 1) {
                Object obj = message.obj;
                int i9 = message.arg1;
                if (obj instanceof CampaignEx) {
                    CampaignEx campaignEx = (CampaignEx) obj;
                    e.this.a(H5DownLoadManager.getInstance().getH5ResAddress(campaignEx.getAdZip()), campaignEx, i9);
                    return;
                }
                return;
            }
            if (i7 != 2) {
                if (i7 != 3) {
                    return;
                }
                Object obj2 = message.obj;
                if (obj2 instanceof CampaignEx) {
                    e eVar = e.this;
                    eVar.h((CampaignEx) obj2, eVar.f27753n);
                    return;
                }
                return;
            }
            Object obj3 = message.obj;
            try {
                if (obj3 instanceof Bundle) {
                    int i10 = ((Bundle) obj3).getInt("type");
                    String string = ((Bundle) obj3).getString("msg");
                    CampaignEx campaignEx2 = (CampaignEx) ((Bundle) obj3).getSerializable("campaignex");
                    com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i10 == 1 ? 880004 : i10 == 2 ? 880006 : 880027);
                    bVar.c(string);
                    e eVar2 = e.this;
                    eVar2.a(bVar, eVar2.f27752m, e.this.f27753n, campaignEx2);
                }
            } catch (Exception e2) {
                com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880024);
                bVar2.a((Throwable) e2);
                e eVar3 = e.this;
                eVar3.a(bVar2, eVar3.f27752m, e.this.f27753n, (CampaignEx) null);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880010);
            e eVar = e.this;
            eVar.a(bVar, eVar.f27752m, e.this.f27753n, (CampaignEx) null);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.splash.manager.e$e, reason: collision with other inner class name */
    public class C0272e extends com.mbridge.msdk.splash.request.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f27773e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f27774f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0272e(int i7, String str, int i9) {
            super(i7);
            this.f27773e = str;
            this.f27774f = i9;
        }

        @Override // com.mbridge.msdk.splash.request.b
        public void a(CampaignUnit campaignUnit, int i7) throws Throwable {
            try {
                e eVar = e.this;
                eVar.a(campaignUnit, i7, eVar.f27742a, this.f27773e);
                e.this.f27760u = campaignUnit.getRequestId();
                e.this.f27762w = campaignUnit.getAds();
            } catch (Exception e2) {
                e2.printStackTrace();
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880003);
                bVar.a((Throwable) e2);
                e.this.a(bVar, this.f27773e, i7, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
                e.this.f();
            }
        }

        @Override // com.mbridge.msdk.splash.request.b
        public void b(int i7, String str) throws Throwable {
            p0.b(e.f27741A, str);
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880002);
            bVar.c(str);
            e.this.a(bVar, this.f27773e, this.f27774f, (CampaignEx) null);
            e.this.f();
        }
    }

    public class f extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27776a;

        public f(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.f27776a = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.c.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.splash.report.a.a(str, cVar, this.f27776a, e.this.f27747f, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27778a;

        public g(CampaignEx campaignEx) {
            this.f27778a = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(e.this.f27747f)).a();
            x.a(e.this.f27747f, this.f27778a);
        }
    }

    public class h implements com.mbridge.msdk.splash.view.nativeview.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27781b;

        public h(CampaignEx campaignEx, int i7) {
            this.f27780a = campaignEx;
            this.f27781b = i7;
        }

        @Override // com.mbridge.msdk.splash.view.nativeview.a
        public void a() {
            if (this.f27780a.isDynamicView() && e.this.f27748g != null) {
                e.this.f27748g.setImageReady(true);
                e.this.f(this.f27780a, this.f27781b);
            }
            e.this.h(this.f27780a, this.f27781b);
        }

        @Override // com.mbridge.msdk.splash.view.nativeview.a
        public void b() throws Throwable {
            if (!this.f27780a.isDynamicView() || e.this.f27748g == null) {
                return;
            }
            e.this.f27748g.setImageReady(false);
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880027);
            e eVar = e.this;
            eVar.a(bVar, eVar.f27752m, this.f27781b, this.f27780a);
        }
    }

    public class i implements y.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27783a;

        public i(CampaignEx campaignEx) {
            this.f27783a = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.tools.y.c
        public void a(String str, String str2, String str3, String str4, boolean z3) {
            if (z3) {
                return;
            }
            e.this.a(this.f27783a, str, true, "");
        }

        @Override // com.mbridge.msdk.foundation.tools.y.c
        public void a(String str, DownloadError downloadError) {
            String message = "";
            if (downloadError != null) {
                try {
                    if (downloadError.getException() != null) {
                        message = downloadError.getException().getMessage();
                    }
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            e.this.a(this.f27783a, str, false, message);
        }
    }

    public class j implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27786b;

        public j(CampaignEx campaignEx, int i7) {
            this.f27785a = campaignEx;
            this.f27786b = i7;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) throws Throwable {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880006);
            e eVar = e.this;
            eVar.a(bVar, eVar.f27752m, this.f27786b, this.f27785a);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.f27785a);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            messageObtain.obj = bundle;
            e.this.f27764y.sendMessage(messageObtain);
            e.this.a(this.f27785a, str2, false, str);
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z3) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = this.f27785a;
            messageObtain.arg1 = this.f27786b;
            e.this.f27764y.sendMessage(messageObtain);
            if (z3) {
                return;
            }
            CampaignEx campaignEx = this.f27785a;
            e.this.a(this.f27785a, campaignEx != null ? campaignEx.getAdZip() : "", true, "");
        }
    }

    public class k implements com.mbridge.msdk.splash.inter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27789b;

        public k(CampaignEx campaignEx, int i7) {
            this.f27788a = campaignEx;
            this.f27789b = i7;
        }

        @Override // com.mbridge.msdk.splash.inter.a
        public void a(View view) {
            if (e.this.f27748g != null) {
                e.this.f27748g.setDynamicView(true);
                e.this.f27748g.setSplashNativeView(view);
                e.this.h(this.f27788a, this.f27789b);
            }
        }

        @Override // com.mbridge.msdk.splash.inter.a
        public void onError(String str) throws Throwable {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880034);
            bVar.c(str);
            e eVar = e.this;
            eVar.a(bVar, eVar.f27752m, this.f27789b, this.f27788a);
        }
    }

    public e(String str, String str2, long j9) {
        this.f27743b = str;
        this.f27742a = str2;
        this.f27745d = j9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(CampaignEx campaignEx, int i7) {
        if (!com.mbridge.msdk.splash.manager.d.a(this.f27748g, campaignEx) || this.f27755p) {
            return;
        }
        b();
        if (this.f27754o) {
            com.mbridge.msdk.splash.manager.d.a(campaignEx, this.f27742a);
        }
        this.f27755p = true;
        com.mbridge.msdk.splash.middle.b bVar = this.f27746e;
        if (bVar != null) {
            bVar.a(campaignEx, i7);
        }
    }

    private void i(CampaignEx campaignEx, int i7) throws Throwable {
        MBSplashView mBSplashView = this.f27748g;
        if (mBSplashView != null) {
            mBSplashView.setDynamicView(false);
        }
        if (campaignEx.isDynamicView()) {
            c(campaignEx, i7);
        } else {
            MBSplashView mBSplashView2 = this.f27748g;
            if (mBSplashView2 != null) {
                mBSplashView2.setSplashWebView();
            }
        }
        if (com.mbridge.msdk.splash.manager.d.a(this.f27748g, campaignEx)) {
            h(campaignEx, i7);
        } else {
            a(campaignEx, i7);
        }
    }

    public class a implements g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27767b;

        public a(CampaignEx campaignEx, int i7) {
            this.f27766a = campaignEx;
            this.f27767b = i7;
        }

        @Override // com.mbridge.msdk.splash.manager.g.c
        public void a() {
            if (this.f27766a.isHasMBTplMark()) {
                return;
            }
            e.this.g(this.f27766a, this.f27767b);
        }

        @Override // com.mbridge.msdk.splash.manager.g.c
        public void onError(String str) throws Throwable {
            e.this.a(str, this.f27767b, this.f27766a);
        }

        @Override // com.mbridge.msdk.splash.manager.g.c
        public void a(int i7) throws Throwable {
            if (i7 == 1) {
                e.this.g(this.f27766a, this.f27767b);
            } else {
                e.this.a("readyState 2", this.f27767b, this.f27766a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f27759t = 0;
    }

    private void g() {
        try {
            int i7 = this.f27759t + 1;
            this.f27759t = i7;
            l lVar = this.f27749h;
            if (lVar != null && i7 <= lVar.y()) {
                return;
            }
            this.f27759t = 0;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String d() {
        return this.f27760u;
    }

    public void e() {
        if (this.f27746e != null) {
            this.f27746e = null;
        }
        if (this.f27756q != null) {
            this.f27756q = null;
        }
        if (this.f27757r != null) {
            this.f27757r = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd A[Catch: Exception -> 0x0110, TRY_ENTER, TryCatch #0 {Exception -> 0x0110, blocks: (B:54:0x010c, B:55:0x010f, B:42:0x00cd, B:44:0x00d1, B:46:0x00d7, B:48:0x00dd, B:50:0x00e3, B:51:0x00fe, B:33:0x00b0), top: B:58:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d(com.mbridge.msdk.foundation.entity.CampaignEx r12, int r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.manager.e.d(com.mbridge.msdk.foundation.entity.CampaignEx, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(CampaignEx campaignEx, int i7) {
        if (campaignEx.isDynamicView()) {
            c.a aVar = new c.a();
            aVar.b(this.f27742a).a(this.f27743b).a(this.f27750i).a(campaignEx).c(this.j).f(this.f27761v);
            try {
                if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
                    Uri uri = Uri.parse(campaignEx.getAdZip());
                    String queryParameter = uri.getQueryParameter("hdbtn");
                    String queryParameter2 = uri.getQueryParameter("alecfc");
                    String queryParameter3 = uri.getQueryParameter("hdinfo");
                    String queryParameter4 = uri.getQueryParameter("shake_show");
                    String queryParameter5 = uri.getQueryParameter("shake_strength");
                    String queryParameter6 = uri.getQueryParameter("shake_time");
                    String queryParameter7 = uri.getQueryParameter("n_logo");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        aVar.b(Integer.parseInt(queryParameter));
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        aVar.e(Integer.parseInt(queryParameter2));
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        aVar.a(Integer.parseInt(queryParameter3));
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        aVar.g(Integer.parseInt(queryParameter4));
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        aVar.h(Integer.parseInt(queryParameter5));
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        aVar.i(Integer.parseInt(queryParameter6));
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        aVar.d(Integer.parseInt(queryParameter7) == 0 ? 0 : 1);
                    }
                }
            } catch (Throwable th) {
                p0.b(f27741A, th.getMessage());
            }
            com.mbridge.msdk.splash.manager.c.a().a(this.f27748g, aVar.a(), new k(campaignEx, i7));
        }
    }

    public void b(int i7) {
        this.f27761v = i7;
    }

    public String c() {
        return com.mbridge.msdk.foundation.same.c.b(this.f27762w);
    }

    private void b() {
        this.f27764y.removeCallbacks(this.f27765z);
    }

    private void c(CampaignEx campaignEx, int i7) {
        com.mbridge.msdk.splash.manager.d.a(this.f27748g, campaignEx, new h(campaignEx, i7));
    }

    public class b implements com.mbridge.msdk.videocommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27769a;

        public b(CampaignEx campaignEx) {
            this.f27769a = campaignEx;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            e.this.f27748g.setVideoReady(true);
            Message messageObtain = Message.obtain();
            messageObtain.obj = this.f27769a;
            messageObtain.what = 3;
            e.this.f27764y.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) throws Throwable {
            e.this.f27748g.setVideoReady(false);
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880004);
            bVar.c(str);
            e eVar = e.this;
            eVar.a(bVar, eVar.f27752m, e.this.f27753n, this.f27769a);
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.f27769a);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            messageObtain.obj = bundle;
            messageObtain.what = 2;
            e.this.f27764y.sendMessage(messageObtain);
        }
    }

    private void b(CampaignEx campaignEx, int i7) {
        this.f27756q = new b(campaignEx);
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(campaignEx);
        com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.f27747f, this.f27742a, copyOnWriteArrayList, MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT, this.f27756q);
        if (!com.mbridge.msdk.videocommon.download.b.getInstance().b(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT, this.f27742a, campaignEx.isBidCampaign())) {
            com.mbridge.msdk.videocommon.download.b.getInstance().load(this.f27742a);
        } else {
            this.f27748g.setVideoReady(true);
            h(campaignEx, i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(CampaignEx campaignEx, int i7) {
        if (this.f27748g.isH5Ready()) {
            return;
        }
        this.f27748g.setH5Ready(true);
        h(campaignEx, i7);
    }

    private void e(CampaignEx campaignEx, int i7) {
        if (campaignEx.isDynamicView()) {
            y.a(5, "", campaignEx.getAdZip(), new i(campaignEx), campaignEx);
            return;
        }
        this.f27757r = new j(campaignEx, i7);
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT);
        cVar.e(2);
        cVar.a(campaignEx);
        cVar.f(campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, campaignEx.getAdZip(), this.f27757r);
    }

    public void a(l lVar) {
        this.f27749h = lVar;
    }

    public void a(MBSplashView mBSplashView) {
        this.f27748g = mBSplashView;
    }

    public void a(boolean z3) {
        this.f27750i = z3;
    }

    public void a(int i7) {
        this.j = i7;
    }

    public void a(int i7, int i9) {
        this.f27751l = i7;
        this.k = i9;
    }

    public void a(String str, int i7) {
        this.f27755p = false;
        this.f27752m = str;
        this.f27753n = i7;
        CampaignEx campaignExA = com.mbridge.msdk.splash.manager.d.a(this.f27748g, this.f27743b, this.f27742a, str, this.f27750i, this.j, false, false);
        long timestamp = campaignExA != null ? campaignExA.getTimestamp() : 0L;
        if (this.f27749h.t() == 1 && i7 != 1 && campaignExA != null) {
            i(campaignExA, i7);
            return;
        }
        this.f27754o = true;
        if (i7 == 1) {
            List<Integer> listC = this.f27749h.c();
            if (listC != null && listC.size() > 0) {
                this.f27744c = listC.get(0).intValue() * 1000;
            } else {
                this.f27744c = 30000L;
            }
        } else {
            long j9 = this.f27745d;
            if (j9 <= 0) {
                this.f27744c = this.f27749h.E();
            } else {
                this.f27744c = j9;
            }
        }
        if (this.f27749h == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
            a(this.f27744c);
            a(this.f27747f, str, i7);
            return;
        }
        if (System.currentTimeMillis() - timestamp > this.f27749h.v() * 1000) {
            a(this.f27744c);
            a(this.f27747f, str, i7);
        } else {
            i(campaignExA, i7);
        }
    }

    private void a(long j9) {
        this.f27764y.postDelayed(this.f27765z, j9);
    }

    private void a(Context context, String str, int i7) throws Throwable {
        try {
            if (context == null) {
                a(new com.mbridge.msdk.foundation.error.b(880025), str, i7, (CampaignEx) null);
                return;
            }
            if (z0.a(this.f27742a)) {
                a(new com.mbridge.msdk.foundation.error.b(880032), str, i7, (CampaignEx) null);
                return;
            }
            MBridgeIds mBridgeIds = new MBridgeIds(this.f27743b, this.f27742a);
            com.mbridge.msdk.splash.request.f fVar = new com.mbridge.msdk.splash.request.f();
            fVar.d(i7);
            fVar.c(this.f27759t);
            fVar.a(this.f27758s);
            fVar.b(this.f27751l);
            fVar.a(this.k);
            com.mbridge.msdk.foundation.same.net.wrapper.e eVarB = com.mbridge.msdk.splash.request.e.b(context, mBridgeIds, fVar);
            if (eVarB == null) {
                a(new com.mbridge.msdk.foundation.error.b(880001), str, i7, (CampaignEx) null);
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                eVarB.a(BidResponsed.KEY_TOKEN, str);
            }
            String strD = u0.d(this.f27742a);
            if (!TextUtils.isEmpty(strD)) {
                eVarB.a("j", strD);
            }
            com.mbridge.msdk.splash.request.c cVar = new com.mbridge.msdk.splash.request.c(context);
            C0272e c0272e = new C0272e(i7, str, i7);
            c0272e.a(str);
            c0272e.setUnitId(this.f27742a);
            c0272e.setPlacementId(this.f27743b);
            c0272e.setAdType(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT);
            cVar.choiceV3OrV5BySetting(1, eVarB, c0272e, str, com.mbridge.msdk.foundation.same.c.a(this.f27744c, 30000L));
        } catch (Exception e2) {
            p0.b(f27741A, e2.getMessage());
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880020);
            bVar.a((Throwable) e2);
            a(bVar, str, i7, (CampaignEx) null);
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignUnit campaignUnit, int i7, String str, String str2) throws Throwable {
        com.mbridge.msdk.foundation.error.b bVar;
        List<CampaignEx> listA = a(campaignUnit);
        if (listA != null && listA.size() > 0) {
            g();
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("adtp", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT));
            if (!TextUtils.isEmpty(str2)) {
                eVar.a(CampaignEx.JSON_KEY_HB, 1);
            } else {
                eVar.a(CampaignEx.JSON_KEY_HB, 0);
            }
            CampaignEx campaignEx = listA.get(0);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, str2, eVar, campaignEx, str);
            if (TextUtils.isEmpty(campaignEx.getAdZip()) && (TextUtils.isEmpty(campaignEx.getAdHtml()) || !campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
                campaignEx.setHasMBTplMark(false);
                campaignEx.setIsMraid(true);
            } else {
                campaignEx.setHasMBTplMark(true);
                campaignEx.setIsMraid(false);
            }
            i(campaignEx, i7);
            return;
        }
        if (this.f27763x.contains("INSTALLED")) {
            bVar = new com.mbridge.msdk.foundation.error.b(880021, "APP ALREADY INSTALLED");
        } else {
            bVar = new com.mbridge.msdk.foundation.error.b(880003);
        }
        a(bVar, str2, i7, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
    }

    private List<CampaignEx> a(CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = campaignUnit.getAds().get(0);
        campaignEx.setCampaignUnitId(this.f27742a);
        a(campaignEx);
        this.f27758s = campaignUnit.getSessionId();
        if (campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getAdZip()) || !TextUtils.isEmpty(campaignEx.getAdHtml()))) {
            if (u0.c(campaignEx)) {
                campaignEx.setRtinsType(u0.c(this.f27747f, campaignEx.getPackageName()) ? 1 : 2);
            }
            if (com.mbridge.msdk.foundation.same.c.b(this.f27747f, campaignEx)) {
                arrayList.add(campaignEx);
            } else {
                u0.a(this.f27742a, campaignEx, com.mbridge.msdk.foundation.same.a.f25496x);
                this.f27763x = "APP ALREADY INSTALLED";
            }
            a(campaignEx, (com.mbridge.msdk.foundation.same.report.metrics.c) null, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
        return arrayList;
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.f27747f, cVar, new f(campaignEx, aVar));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        new Thread(new g(campaignEx)).start();
    }

    public void a(com.mbridge.msdk.splash.middle.b bVar) {
        this.f27746e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar, String str, int i7, CampaignEx campaignEx) throws Throwable {
        if (this.f27754o) {
            this.f27754o = false;
            a(bVar, i7, str, campaignEx);
        } else {
            a(bVar, i7, campaignEx);
        }
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i7, String str, CampaignEx campaignEx) throws Throwable {
        CampaignEx campaignExA = com.mbridge.msdk.splash.manager.d.a(this.f27748g, this.f27743b, this.f27742a, str, this.f27750i, this.j, true, false);
        if (campaignExA != null) {
            i(campaignExA, i7);
        } else {
            a(bVar, i7, campaignEx);
        }
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i7, CampaignEx campaignEx) {
        if (this.f27755p) {
            return;
        }
        b();
        this.f27755p = true;
        if (bVar != null) {
            bVar.a(campaignEx);
        }
        com.mbridge.msdk.splash.middle.b bVar2 = this.f27746e;
        if (bVar2 != null) {
            bVar2.a(bVar, i7);
        }
    }

    private void a(CampaignEx campaignEx, int i7) throws Throwable {
        this.f27748g.clearResState();
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            e(campaignEx, i7);
        }
        if (campaignEx.isDynamicView()) {
            return;
        }
        if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
            d(campaignEx, i7);
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            b(campaignEx, i7);
        }
        if (TextUtils.isEmpty(campaignEx.getImageUrl())) {
            return;
        }
        c(campaignEx, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, CampaignEx campaignEx, int i7) {
        g.d dVar = new g.d();
        dVar.c(this.f27742a);
        dVar.b(this.f27743b);
        dVar.a(campaignEx);
        dVar.a(str);
        dVar.a(this.f27750i);
        dVar.a(this.j);
        com.mbridge.msdk.splash.manager.g.a().a(this.f27748g, dVar, new a(campaignEx, i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i7, CampaignEx campaignEx) throws Throwable {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880009);
        bVar.c(str);
        a(bVar, this.f27752m, i7, campaignEx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, boolean z3, String str2) {
        try {
            n nVar = new n();
            nVar.e(2);
            nVar.j("m_download_end");
            if (campaignEx != null) {
                nVar.b(campaignEx.isMraid() ? n.f25357N : n.f25358O);
                nVar.o(campaignEx.getRequestIdNotice());
            }
            nVar.b("url", str);
            nVar.b("scenes", "1");
            if (z3) {
                nVar.d(1);
            } else {
                nVar.d(3);
                nVar.m(str2);
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, campaignEx);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b(f27741A, e2.getMessage());
            }
        }
    }
}
