package com.mbridge.msdk.advanced.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.out.MBridgeIds;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static String f24240z = "NativeAdvancedLoadManager";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f24243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.advanced.middle.b f24244d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MBNativeAdvancedView f24246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.setting.l f24247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<CampaignEx> f24248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CampaignEx f24249i;
    private int j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f24250l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f24251m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f24252n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f24253o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24254p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f24255q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f24256r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private H5DownLoadManager.ZipDownloadListener f24257s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private H5DownLoadManager.ZipDownloadListener f24258t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f24259u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f24260v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f24261w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Handler f24262x = new e(Looper.getMainLooper());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Runnable f24263y = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f24245e = com.mbridge.msdk.foundation.controller.c.m().d();

    public class a implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24265b;

        public a(CampaignEx campaignEx, int i7) {
            this.f24264a = campaignEx;
            this.f24265b = i7;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            p0.a(b.f24240z, "zip 下载失败： " + str2 + " " + str);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.f24264a);
            bundle.putString("msg", str);
            bundle.putInt("type", 3);
            messageObtain.obj = bundle;
            b.this.f24262x.sendMessage(messageObtain);
            b.this.a(this.f24264a, str2, false, str);
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z3) {
            p0.a(b.f24240z, "zip 下载成功： " + str);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = this.f24264a;
            messageObtain.arg1 = this.f24265b;
            b.this.f24262x.sendMessage(messageObtain);
            if (z3) {
                return;
            }
            b.this.a(this.f24264a, str, true, "");
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MBNativeAdvancedWebview f24271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24272b;

        public c(MBNativeAdvancedWebview mBNativeAdvancedWebview, String str) {
            this.f24271a = mBNativeAdvancedWebview;
            this.f24272b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f24271a.loadUrl(this.f24272b);
        }
    }

    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) throws Throwable {
            Object obj;
            super.handleMessage(message);
            int i7 = message.what;
            if (i7 == 1) {
                Object obj2 = message.obj;
                int i9 = message.arg1;
                if (obj2 == null || !(obj2 instanceof CampaignEx)) {
                    return;
                }
                CampaignEx campaignEx = (CampaignEx) obj2;
                b.this.a(H5DownLoadManager.getInstance().getH5ResAddress(campaignEx.getAdZip()), campaignEx, i9);
                return;
            }
            if (i7 == 2) {
                Object obj3 = message.obj;
                try {
                    if (obj3 instanceof Bundle) {
                        int i10 = ((Bundle) obj3).getInt("type");
                        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i10 == 1 ? 880004 : i10 == 2 ? 880007 : i10 == 3 ? 880006 : 880024);
                        String string = ((Bundle) obj3).getString("msg");
                        CampaignEx campaignEx2 = (CampaignEx) ((Bundle) obj3).getSerializable("campaignex");
                        bVar.c(string);
                        bVar.a(campaignEx2);
                        b bVar2 = b.this;
                        bVar2.a(bVar, bVar2.f24252n, b.this.f24253o, campaignEx2);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    com.mbridge.msdk.foundation.error.b bVar3 = new com.mbridge.msdk.foundation.error.b(880000);
                    bVar3.a((Throwable) e2);
                    b bVar4 = b.this;
                    bVar4.a(bVar3, bVar4.f24252n, b.this.f24253o, (CampaignEx) null);
                    return;
                }
            }
            if (i7 == 3) {
                Object obj4 = message.obj;
                if (obj4 == null || !(obj4 instanceof CampaignEx)) {
                    return;
                }
                b bVar5 = b.this;
                bVar5.i((CampaignEx) obj4, bVar5.f24253o);
                return;
            }
            if (i7 != 4) {
                if (i7 == 5 && (obj = message.obj) != null && (obj instanceof CampaignEx)) {
                    if (b.this.f24246f != null) {
                        b.this.f24246f.setVideoReady(true);
                    }
                    b bVar6 = b.this;
                    bVar6.i((CampaignEx) obj, bVar6.f24253o);
                    return;
                }
                return;
            }
            Object obj5 = message.obj;
            if (obj5 == null || !(obj5 instanceof CampaignEx)) {
                return;
            }
            if (b.this.f24246f != null) {
                b.this.f24246f.setEndCardReady(true);
            }
            b bVar7 = b.this;
            bVar7.i((CampaignEx) obj5, bVar7.f24253o);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880010);
            b bVar2 = b.this;
            bVar2.a(bVar, bVar2.f24252n, b.this.f24253o, (CampaignEx) null);
        }
    }

    public class g extends com.mbridge.msdk.advanced.request.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f24278e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f24279f;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Exception f24281a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f24282b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f24283c;

            public a(Exception exc, int i7, CampaignUnit campaignUnit) {
                this.f24281a = exc;
                this.f24282b = i7;
                this.f24283c = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880003);
                bVar.a((Throwable) this.f24281a);
                g gVar = g.this;
                b bVar2 = b.this;
                String str = gVar.f24278e;
                int i7 = this.f24282b;
                CampaignUnit campaignUnit = this.f24283c;
                bVar2.a(bVar, str, i7, (campaignUnit == null || campaignUnit.getAds() == null || this.f24283c.getAds().size() == 0) ? null : this.f24283c.getAds().get(0));
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$g$b, reason: collision with other inner class name */
        public class RunnableC0197b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f24285a;

            public RunnableC0197b(String str) {
                this.f24285a = str;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880002);
                bVar.c(this.f24285a);
                g gVar = g.this;
                b.this.a(bVar, gVar.f24278e, gVar.f24279f, (CampaignEx) null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i7, String str, int i9) {
            super(i7);
            this.f24278e = str;
            this.f24279f = i9;
        }

        @Override // com.mbridge.msdk.advanced.request.b
        public void a(CampaignUnit campaignUnit, int i7) throws Throwable {
            try {
                b bVar = b.this;
                bVar.a(campaignUnit, i7, bVar.f24241a, this.f24278e);
                b.this.f24261w = campaignUnit.getRequestId();
                b.this.f24248h = campaignUnit.getAds();
            } catch (Exception e2) {
                p0.b(b.f24240z, e2.getMessage());
                p0.c(b.f24240z, "onLoadCompaginSuccess 数据刚请求失败");
                if (b.this.f24262x != null) {
                    b.this.f24262x.post(new a(e2, i7, campaignUnit));
                }
                b.this.f();
            }
        }

        @Override // com.mbridge.msdk.advanced.request.b
        public void b(int i7, String str) {
            p0.b(b.f24240z, str);
            p0.c(b.f24240z, "onLoadCompaginFailed load failed errorCode:" + i7 + " msg:" + str);
            if (b.this.f24262x != null) {
                b.this.f24262x.post(new RunnableC0197b(str));
            }
            b.this.f();
        }
    }

    public class h extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24287a;

        public h(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.f24287a = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.c.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.advanced.report.a.a(str, cVar, this.f24287a, b.this.f24245e, null);
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24289a;

        public i(CampaignEx campaignEx) {
            this.f24289a = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(b.this.f24245e)).a();
            x.a(b.this.f24245e, this.f24289a);
        }
    }

    public class j implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24292b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j jVar = j.this;
                b.this.i(jVar.f24291a, jVar.f24292b);
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$j$b, reason: collision with other inner class name */
        public class RunnableC0198b implements Runnable {
            public RunnableC0198b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j jVar = j.this;
                b.this.i(jVar.f24291a, jVar.f24292b);
            }
        }

        public j(CampaignEx campaignEx, int i7) {
            this.f24291a = campaignEx;
            this.f24292b = i7;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            N.C("gifurl 下载失败： ", str2, b.f24240z);
            if (b.this.f24262x != null) {
                b.this.f24262x.post(new RunnableC0198b());
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            N.C("giturl 下载成功： ", str, b.f24240z);
            if (b.this.f24262x != null) {
                b.this.f24262x.post(new a());
            }
        }
    }

    public class k implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24297b;

        public k(CampaignEx campaignEx, int i7) {
            this.f24296a = campaignEx;
            this.f24297b = i7;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            N.C("endcard 下载失败： ", str2, b.f24240z);
            if (b.this.f24246f != null) {
                b.this.f24246f.setEndCardReady(false);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.f24296a);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            messageObtain.obj = bundle;
            b.this.f24262x.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z3) {
            N.C("endcard 下载成功： ", str, b.f24240z);
            if (b.this.f24262x != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = this.f24296a;
                messageObtain.arg1 = this.f24297b;
                b.this.f24262x.sendMessage(messageObtain);
            }
        }
    }

    public class l implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24300b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l lVar = l.this;
                b.this.i(lVar.f24299a, lVar.f24300b);
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$l$b, reason: collision with other inner class name */
        public class RunnableC0199b implements Runnable {
            public RunnableC0199b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l lVar = l.this;
                b.this.i(lVar.f24299a, lVar.f24300b);
            }
        }

        public l(CampaignEx campaignEx, int i7) {
            this.f24299a = campaignEx;
            this.f24300b = i7;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            N.C("image 下载失败： ", str2, b.f24240z);
            if (b.this.f24262x != null) {
                b.this.f24262x.post(new RunnableC0199b());
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            N.C("image 下载成功： ", str, b.f24240z);
            if (b.this.f24262x != null) {
                b.this.f24262x.post(new a());
            }
        }
    }

    public class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f24304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f24306c;

        public m(File file, CampaignEx campaignEx, int i7) {
            this.f24304a = file;
            this.f24305b = campaignEx;
            this.f24306c = i7;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            b.this.a("file:////" + this.f24304a.getAbsolutePath(), this.f24305b, this.f24306c);
        }
    }

    public b(String str, String str2, long j9) {
        this.f24242b = str;
        this.f24241a = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(CampaignEx campaignEx, int i7) {
        if (!com.mbridge.msdk.advanced.manager.d.a(this.f24246f, campaignEx, this.f24242b, this.f24241a) || this.f24255q) {
            return;
        }
        b();
        com.mbridge.msdk.advanced.manager.d.a(campaignEx, this.f24241a);
        this.f24255q = true;
        com.mbridge.msdk.advanced.middle.b bVar = this.f24244d;
        if (bVar != null) {
            bVar.a(campaignEx, i7);
        }
    }

    private void j(CampaignEx campaignEx, int i7) throws Throwable {
        this.f24249i = campaignEx;
        if (com.mbridge.msdk.advanced.manager.d.a(this.f24246f, campaignEx, this.f24242b, this.f24241a)) {
            i(campaignEx, i7);
        } else {
            e(campaignEx, i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f24260v = 0;
    }

    private void g() {
        try {
            int i7 = this.f24260v + 1;
            this.f24260v = i7;
            com.mbridge.msdk.setting.l lVar = this.f24247g;
            if (lVar == null || i7 > lVar.y()) {
                p0.c(f24240z, "onload 重置offset为0");
                this.f24260v = 0;
            }
            p0.c(f24240z, "onload 算出 下次的offset是:" + this.f24260v);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(CampaignEx campaignEx, int i7) {
        if (this.f24246f.isH5Ready()) {
            i(campaignEx, i7);
            com.mbridge.msdk.advanced.report.a.a(1, "", this.f24241a, campaignEx);
        }
    }

    public String c() {
        return com.mbridge.msdk.foundation.same.c.b(this.f24248h);
    }

    public String d() {
        return this.f24261w;
    }

    public void e() {
        if (this.f24244d != null) {
            this.f24244d = null;
        }
        if (this.f24256r != null) {
            this.f24256r = null;
        }
        if (this.f24257s != null) {
            this.f24257s = null;
        }
    }

    private void c(CampaignEx campaignEx, int i7) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getImageUrl(), new l(campaignEx, i7));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce A[Catch: all -> 0x00b2, Exception -> 0x0129, TRY_ENTER, TryCatch #2 {Exception -> 0x0129, blocks: (B:44:0x00ce, B:46:0x00d2, B:48:0x00d8, B:50:0x00de, B:52:0x00e4, B:54:0x00f6, B:55:0x00ff, B:33:0x00ae), top: B:82:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0145 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d(com.mbridge.msdk.foundation.entity.CampaignEx r11, int r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.manager.b.d(com.mbridge.msdk.foundation.entity.CampaignEx, int):void");
    }

    private void f(CampaignEx campaignEx, int i7) {
        this.f24256r = new d(campaignEx);
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(campaignEx);
        com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.f24245e, this.f24241a, copyOnWriteArrayList, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, this.f24256r);
        if (!com.mbridge.msdk.videocommon.download.b.getInstance().b(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, this.f24241a, campaignEx.isBidCampaign())) {
            p0.a(f24240z, " load Video");
            com.mbridge.msdk.videocommon.download.b.getInstance().load(this.f24241a);
        } else {
            p0.a(f24240z, " load Video isReady true");
            this.f24246f.setVideoReady(true);
            i(campaignEx, i7);
        }
    }

    public void b(String str, int i7) throws Throwable {
        CampaignEx campaignExA;
        List<Integer> listC;
        this.f24255q = false;
        this.f24252n = str;
        this.f24253o = i7;
        this.f24249i = null;
        if (this.f24246f == null) {
            a(new com.mbridge.msdk.foundation.error.b(880030), str, i7, (CampaignEx) null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f24246f, this.f24242b, this.f24241a, str, this.j, false, false);
        } else {
            campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f24246f, this.f24242b, this.f24241a, str, this.j, false, true);
        }
        long timestamp = campaignExA != null ? campaignExA.getTimestamp() : 0L;
        com.mbridge.msdk.setting.l lVar = this.f24247g;
        if (lVar != null && lVar.t() == 1 && this.f24246f != null && campaignExA != null) {
            j(campaignExA, i7);
            return;
        }
        this.f24254p = false;
        com.mbridge.msdk.setting.l lVar2 = this.f24247g;
        if (lVar2 != null && (listC = lVar2.c()) != null && listC.size() > 0) {
            this.f24243c = listC.get(0).intValue() * 1000;
        } else {
            this.f24243c = 30000L;
        }
        p0.a(f24240z, "开始从V3请求新的 offer，超时 ：" + this.f24243c);
        if (this.f24247g == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
            a(this.f24243c);
            a(this.f24245e, str, i7);
        } else if (System.currentTimeMillis() - timestamp > this.f24247g.v() * 1000) {
            a(this.f24243c);
            a(this.f24245e, str, i7);
        } else {
            j(campaignExA, i7);
        }
    }

    public class d implements com.mbridge.msdk.videocommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24274a;

        public d(CampaignEx campaignEx) {
            this.f24274a = campaignEx;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            p0.a(b.f24240z, "Video 下载成功： " + str);
            Message messageObtain = Message.obtain();
            messageObtain.obj = this.f24274a;
            messageObtain.what = 5;
            b.this.f24262x.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            p0.a(b.f24240z, "Video 下载失败： " + str);
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.f24274a);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            messageObtain.obj = bundle;
            messageObtain.what = 2;
            b.this.f24262x.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.advanced.manager.b$b, reason: collision with other inner class name */
    public class C0196b extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f24269c;

        public C0196b(CampaignEx campaignEx, int i7, long j) {
            this.f24267a = campaignEx;
            this.f24268b = i7;
            this.f24269c = j;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7) throws Throwable {
            super.a(webView, i7);
            p0.b("NativeAdvancedLoadManager", "=========readyState: " + i7);
            if (i7 != 1) {
                b.this.a(this.f24267a, "readyState 2", this.f24268b);
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24267a, b.this.f24241a, "readyState 2", this.f24269c, 3);
                return;
            }
            b.this.f24246f.setH5Ready(true);
            com.mbridge.msdk.advanced.common.c.a(b.this.f24242b + b.this.f24241a + this.f24267a.getRequestId(), true);
            b.this.h(this.f24267a, this.f24268b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24267a, b.this.f24241a, "", this.f24269c, 1);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) throws Throwable {
            super.a(webView, i7, str, str2);
            StringBuilder sbP = Z1.a.p(i7, "onReceivedError： ", "  ", str, "  ");
            sbP.append(str2);
            p0.b("NativeAdvancedLoadManager", sbP.toString());
            b.this.a(this.f24267a, str, this.f24268b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24267a, b.this.f24241a, AbstractC4549a.e(i7, "error code:", str), this.f24269c, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) throws Throwable {
            super.a(webView, sslErrorHandler, sslError);
            p0.b("NativeAdvancedLoadManager", "onReceivedSslError: " + sslError.getPrimaryError());
            b.this.a(this.f24267a, "onReceivedSslError:" + sslError.getUrl(), this.f24268b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24267a, b.this.f24241a, "error url:" + sslError.getUrl(), this.f24269c, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            super.a(webView, str);
            p0.b("NativeAdvancedLoadManager", "onPageFinished");
            if (!this.f24267a.isHasMBTplMark()) {
                b.this.f24246f.setH5Ready(true);
                p0.b("NativeAdvancedLoadManager", "=======onPageFinished OK");
                com.mbridge.msdk.advanced.common.c.a(b.this.f24242b + b.this.f24241a + this.f24267a.getRequestId(), true);
                b.this.h(this.f24267a, this.f24268b);
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24267a, b.this.f24241a, "", this.f24269c, 1);
            }
            com.mbridge.msdk.advanced.signal.a.a(webView);
        }
    }

    private void e(CampaignEx campaignEx, int i7) throws Throwable {
        MBNativeAdvancedView mBNativeAdvancedView = this.f24246f;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.clearResState();
        }
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            p0.a(f24240z, "开始下载zip： " + campaignEx.getAdZip());
            g(campaignEx, i7);
        }
        if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
            p0.a(f24240z, "开始下载HTML： " + campaignEx.getAdHtml());
            d(campaignEx, i7);
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            p0.a(f24240z, "开始下载Video： " + campaignEx.getVideoUrlEncode());
            f(campaignEx, i7);
        }
        if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
            p0.a(f24240z, "开始下载image： " + campaignEx.getImageUrl());
            c(campaignEx, i7);
        }
        if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
            p0.a(f24240z, "开始下载EndCard： " + campaignEx.getendcard_url());
            a(campaignEx, i7);
        }
        if (TextUtils.isEmpty(campaignEx.getGifUrl())) {
            return;
        }
        p0.a(f24240z, "开始下载gitUrl： " + campaignEx.getGifUrl());
        b(campaignEx, i7);
    }

    private void g(CampaignEx campaignEx, int i7) {
        String adZip;
        this.f24257s = new a(campaignEx, i7);
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(campaignEx);
        if (campaignEx != null) {
            i = campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0;
            adZip = campaignEx.getAdZip();
        } else {
            adZip = "";
        }
        cVar.f(i);
        cVar.e(2);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, adZip, this.f24257s);
    }

    public void a(com.mbridge.msdk.setting.l lVar) {
        this.f24247g = lVar;
    }

    public void a(MBNativeAdvancedView mBNativeAdvancedView) {
        this.f24246f = mBNativeAdvancedView;
    }

    public void a(int i7) {
        this.j = i7;
    }

    public void a(int i7, int i9) {
        this.f24251m = i7;
        this.f24250l = i9;
    }

    private void a(long j9) {
        this.f24262x.postDelayed(this.f24263y, j9);
    }

    private void a(Context context, String str, int i7) throws Throwable {
        try {
            if (context == null) {
                a(new com.mbridge.msdk.foundation.error.b(880025), str, i7, (CampaignEx) null);
                return;
            }
            if (z0.a(this.f24241a)) {
                a(new com.mbridge.msdk.foundation.error.b(880032), str, i7, (CampaignEx) null);
                return;
            }
            try {
                com.mbridge.msdk.advanced.manager.d.b(this.f24241a);
            } catch (Throwable th) {
                p0.b(f24240z, th.getMessage());
            }
            p0.c(f24240z, "load 开始准备请求参数");
            MBridgeIds mBridgeIds = new MBridgeIds(this.f24242b, this.f24241a);
            com.mbridge.msdk.advanced.request.f fVar = new com.mbridge.msdk.advanced.request.f();
            fVar.d(i7);
            fVar.c(this.f24260v);
            fVar.a(this.f24259u);
            fVar.b(this.f24251m);
            fVar.a(this.f24250l);
            com.mbridge.msdk.foundation.same.net.wrapper.e eVarB = com.mbridge.msdk.advanced.request.e.b(context, mBridgeIds, fVar);
            if (eVarB == null) {
                p0.c(f24240z, "load 请求参数为空 load失败");
                a(new com.mbridge.msdk.foundation.error.b(880001), str, i7, (CampaignEx) null);
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                eVarB.a(BidResponsed.KEY_TOKEN, str);
            }
            String strD = u0.d(this.f24241a);
            if (!TextUtils.isEmpty(strD)) {
                eVarB.a("j", strD);
            }
            new com.mbridge.msdk.advanced.request.c(context).choiceV3OrV5BySetting(1, eVarB, a(str, i7), str, com.mbridge.msdk.foundation.same.c.a(this.f24243c, 30000L));
        } catch (Exception e2) {
            p0.b(f24240z, e2.getMessage());
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880020);
            bVar.a((Throwable) e2);
            a(bVar, str, i7, (CampaignEx) null);
            f();
        }
    }

    private void b() {
        this.f24262x.removeCallbacks(this.f24263y);
    }

    private void b(CampaignEx campaignEx, int i7) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getGifUrl(), new j(campaignEx, i7));
    }

    @NonNull
    private com.mbridge.msdk.advanced.request.b a(String str, int i7) {
        g gVar = new g(i7, str, i7);
        gVar.a(str);
        gVar.setUnitId(this.f24241a);
        gVar.setPlacementId(this.f24242b);
        gVar.setAdType(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignUnit campaignUnit, int i7, String str, String str2) throws Throwable {
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX));
        if (!TextUtils.isEmpty(str2)) {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        }
        if (campaignUnit != null && campaignUnit.getAds() != null) {
            campaignUnit.setLocalRequestId(com.mbridge.msdk.foundation.same.report.metrics.d.b().a(i7 == 1, str2, eVar, campaignUnit.getAds().get(0), str).o());
        }
        List<CampaignEx> listA = a(campaignUnit);
        if (listA != null && listA.size() > 0) {
            g();
            p0.c(f24240z, "onload load成功 size:" + listA.size());
            CampaignEx campaignEx = listA.get(0);
            if (TextUtils.isEmpty(campaignEx.getAdZip()) && (TextUtils.isEmpty(campaignEx.getAdHtml()) || !campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
                campaignEx.setHasMBTplMark(false);
                campaignEx.setIsMraid(true);
            } else {
                campaignEx.setHasMBTplMark(true);
                campaignEx.setIsMraid(false);
            }
            j(campaignEx, i7);
            return;
        }
        p0.c(f24240z, "onload load失败 返回的compaign没有可以用的");
        a(new com.mbridge.msdk.foundation.error.b(880033), str2, i7, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
    }

    private List<CampaignEx> a(CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = campaignUnit.getAds().get(0);
        campaignEx.setLocalRequestId(campaignUnit.getLocalRequestId());
        campaignEx.setCampaignUnitId(this.f24241a);
        a(campaignEx);
        this.f24259u = campaignUnit.getSessionId();
        if (campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getAdZip()) || !TextUtils.isEmpty(campaignEx.getAdHtml()))) {
            if (u0.c(campaignEx)) {
                campaignEx.setRtinsType(u0.c(this.f24245e, campaignEx.getPackageName()) ? 1 : 2);
            }
            if (com.mbridge.msdk.foundation.same.c.b(this.f24245e, campaignEx)) {
                arrayList.add(campaignEx);
            } else {
                u0.a(this.f24241a, campaignEx, com.mbridge.msdk.foundation.same.a.f25496x);
            }
            a(campaignEx, (com.mbridge.msdk.foundation.same.report.metrics.c) null, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
        return arrayList;
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.f24245e, cVar, new h(campaignEx, aVar));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        new Thread(new i(campaignEx)).start();
    }

    public void a(com.mbridge.msdk.advanced.middle.b bVar) {
        this.f24244d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar, String str, int i7, CampaignEx campaignEx) throws Throwable {
        if (this.f24254p) {
            this.f24254p = false;
            a(bVar, i7, str);
        } else {
            if (bVar != null) {
                bVar.a(campaignEx);
            }
            a(bVar, i7, campaignEx);
        }
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i7, String str) throws Throwable {
        CampaignEx campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f24246f, this.f24242b, this.f24241a, str, this.j, true, true);
        if (campaignExA != null) {
            p0.b(f24240z, "load failed cache ");
            j(campaignExA, i7);
        } else {
            a(bVar, i7, campaignExA);
        }
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i7, CampaignEx campaignEx) {
        if (this.f24255q) {
            return;
        }
        b();
        if (bVar != null) {
            p0.b(f24240z, "real failed: " + bVar.g());
        }
        this.f24255q = true;
        com.mbridge.msdk.advanced.middle.b bVar2 = this.f24244d;
        if (bVar2 != null) {
            bVar2.a(bVar, i7);
        }
    }

    private void a(CampaignEx campaignEx, int i7) {
        String str;
        this.f24258t = new k(campaignEx, i7);
        if (campaignEx != null) {
            i = campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0;
            str = campaignEx.getendcard_url();
        } else {
            str = "";
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(campaignEx);
        cVar.f(i);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, str, this.f24258t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, CampaignEx campaignEx, int i7) throws Throwable {
        MBNativeAdvancedView mBNativeAdvancedView = this.f24246f;
        if (mBNativeAdvancedView == null || mBNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        com.mbridge.msdk.advanced.report.a.b(this.f24241a, campaignEx);
        com.mbridge.msdk.advanced.signal.b bVar = new com.mbridge.msdk.advanced.signal.b(this.f24246f.getContext(), this.f24242b, this.f24241a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        bVar.a(arrayList);
        bVar.a(this.j);
        bVar.b(this.k);
        this.f24246f.setAdvancedNativeSignalCommunicationImpl(bVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MBNativeAdvancedWebview advancedNativeWebview = this.f24246f.getAdvancedNativeWebview();
        if (advancedNativeWebview == null) {
            a(campaignEx, "webview is null", i7);
            return;
        }
        if (advancedNativeWebview.isDestoryed()) {
            a(campaignEx, "webview is destroyed", i7);
            return;
        }
        advancedNativeWebview.setWebViewListener(new C0196b(campaignEx, i7, jCurrentTimeMillis));
        if (!advancedNativeWebview.isDestoryed()) {
            N.B("=======开始渲染: ", str, f24240z);
            Handler handler = this.f24262x;
            if (handler != null) {
                handler.post(new c(advancedNativeWebview, str));
                return;
            }
            return;
        }
        a(new com.mbridge.msdk.foundation.error.b(880031), this.f24252n, i7, campaignEx);
        com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, this.f24241a, "webview had destory", jCurrentTimeMillis, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, int i7) throws Throwable {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880009);
        bVar.c(str);
        a(bVar, this.f24252n, i7, campaignEx);
        com.mbridge.msdk.advanced.report.a.a(2, str, this.f24241a, campaignEx);
    }

    public String a(String str) {
        int iJ;
        if (this.f24249i != null) {
            try {
                com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f24241a, this.f24249i.getId() + this.f24249i.getVideoUrlEncode() + this.f24249i.getBidToken());
                if (aVarA == null || (iJ = aVarA.j()) != 5) {
                    return str;
                }
                String strK = aVarA.k();
                if (!new File(strK).exists()) {
                    return str;
                }
                p0.b(f24240z, "本地已下载完 拿本地播放地址：" + strK + " state：" + iJ);
                return strK;
            } catch (Exception e2) {
                p0.b(f24240z, e2.getMessage());
                return str;
            }
        }
        return "";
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
                p0.b(f24240z, e2.getMessage());
            }
        }
    }
}
