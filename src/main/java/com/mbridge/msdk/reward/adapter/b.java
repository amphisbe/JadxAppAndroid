package com.mbridge.msdk.reward.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.applovin.impl.N;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.videocommon.a;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ConcurrentHashMap<String, f> f26962g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f26963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f26966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f26967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile List<WindVaneWebView> f26968f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f26969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f26970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f26971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f26972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26973e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f26974f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f26975g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ n f26976h;

        public a(CopyOnWriteArrayList copyOnWriteArrayList, Context context, String str, int i7, String str2, String str3, String str4, n nVar) {
            this.f26969a = copyOnWriteArrayList;
            this.f26970b = context;
            this.f26971c = str;
            this.f26972d = i7;
            this.f26973e = str2;
            this.f26974f = str3;
            this.f26975g = str4;
            this.f26976h = nVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:156:0x0290 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:180:0x025c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x01df  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x023a  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x02bc  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 979
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a.run():void");
        }
    }

    public class c implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f26983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26984d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n f26985e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f26986f;

        public c(String str, String str2, String str3, CampaignEx campaignEx, n nVar, Context context) {
            this.f26981a = str;
            this.f26982b = str2;
            this.f26983c = str3;
            this.f26984d = campaignEx;
            this.f26985e = nVar;
            this.f26986f = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x015d  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onFailed(java.lang.String r23, java.lang.String r24) {
            /*
                Method dump skipped, instruction units count: 370
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.c.onFailed(java.lang.String, java.lang.String):void");
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z3) {
            String str3;
            String str4;
            String str5;
            try {
                p0.a("RewardCampaignsResourceManager", "zip btl template download success");
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
                Message messageObtain = Message.obtain();
                messageObtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f26981a);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f26982b);
                bundle.putString("request_id", this.f26983c);
                bundle.putString("key", this.f26981a + "_" + this.f26983c + "_" + this.f26984d.getSecondRequestIndex());
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                b.this.f26963a.sendMessage(messageObtain);
                n nVar = this.f26985e;
                if (nVar != null) {
                    nVar.a(this.f26982b, this.f26981a, this.f26983c, str);
                }
                if (z3) {
                    return;
                }
                str3 = "RewardCampaignsResourceManager";
                str4 = "_";
                try {
                    b.this.a(this.f26986f, 1, this.f26984d, str, "", this.f26981a, str2);
                    return;
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e10) {
                e = e10;
                str3 = "RewardCampaignsResourceManager";
                str4 = "_";
            }
            Exception exc = e;
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 205;
            Bundle bundle2 = new Bundle();
            bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f26981a);
            bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f26982b);
            bundle2.putString("request_id", this.f26983c);
            bundle2.putString("key", this.f26981a + str4 + this.f26983c + str4 + this.f26984d.getSecondRequestIndex());
            bundle2.putString("url", str);
            messageObtain2.setData(bundle2);
            b.this.f26963a.sendMessage(messageObtain2);
            if (this.f26985e != null) {
                try {
                    this.f26985e.a(str, this.f26983c, b.b(880005, new MBridgeIds(this.f26982b, this.f26981a, this.f26983c), "", exc, null));
                    str5 = str3;
                } catch (Exception e11) {
                    str5 = str3;
                    p0.b(str5, e11.getMessage());
                }
            } else {
                str5 = str3;
            }
            b.this.a(this.f26986f, 3, this.f26984d, str, exc.getLocalizedMessage(), this.f26981a, str2);
            if (MBridgeConstans.DEBUG) {
                p0.b(str5, exc.getLocalizedMessage());
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f26989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f26991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26992e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f26993f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f26994g;

        public d(CampaignEx campaignEx, Context context, int i7, String str, String str2, String str3, String str4) {
            this.f26988a = campaignEx;
            this.f26989b = context;
            this.f26990c = i7;
            this.f26991d = str;
            this.f26992e = str2;
            this.f26993f = str3;
            this.f26994g = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26988a == null || this.f26989b == null) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                nVar.j("m_download_end");
                Context context = this.f26989b;
                if (context != null) {
                    nVar.c(l0.s(context.getApplicationContext()));
                }
                nVar.d(this.f26990c);
                CampaignEx campaignEx = this.f26988a;
                if (campaignEx != null) {
                    nVar.b(campaignEx.getId());
                    nVar.n(this.f26988a.getRequestId());
                    nVar.k(this.f26988a.getCurrentLocalRid());
                    nVar.o(this.f26988a.getRequestIdNotice());
                }
                nVar.b("url", this.f26991d);
                nVar.t(this.f26991d);
                nVar.m(this.f26992e);
                nVar.u(this.f26993f);
                if (!TextUtils.isEmpty(this.f26994g)) {
                    nVar.q(this.f26994g);
                }
                nVar.e(1);
                nVar.b("scenes", "1");
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, this.f26988a);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                }
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f26996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WindVaneWebView f26997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26998c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f26999d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f27000e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.videocommon.setting.c f27001f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f27002g;

        public e(boolean z3, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str, com.mbridge.msdk.videocommon.setting.c cVar, String str2) {
            this.f26996a = z3;
            this.f26997b = windVaneWebView;
            this.f26998c = campaignEx;
            this.f26999d = copyOnWriteArrayList;
            this.f27000e = str;
            this.f27001f = cVar;
            this.f27002g = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f26996a, this.f26997b, this.f26998c.getRewardTemplateMode().e(), 0, this.f26998c, (CopyOnWriteArrayList<CampaignEx>) this.f26999d, H5DownLoadManager.getInstance().getH5ResAddress(this.f26998c.getRewardTemplateMode().e()), this.f27000e, this.f27001f, this.f27002g, b.this.f26964b);
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f27004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f27005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f27006c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f27007d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f27008e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f27009f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f27010g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        CopyOnWriteArrayList<CampaignEx> f27011h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        CopyOnWriteArrayList<CampaignEx> f27012i;

        public f(boolean z3, boolean z7, int i7, int i9, String str, String str2, int i10, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f27004a = z3;
            this.f27005b = z7;
            this.f27006c = i7;
            this.f27007d = i9;
            this.f27008e = str;
            this.f27009f = str2;
            this.f27010g = i10;
            this.f27011h = copyOnWriteArrayList;
            this.f27012i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    public interface h {
        void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList);

        void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar);
    }

    public static final class i implements H5DownLoadManager.IH5SourceDownloadListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f27032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f27033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f27034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f27035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CampaignEx f27036f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private n f27037g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Handler f27038h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f27039i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f27031a = false;
        private final long j = System.currentTimeMillis();

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f27040a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f27041b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27042c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f27043d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f27044e;

            public a(int i7, long j, String str, String str2, String str3) {
                this.f27040a = i7;
                this.f27041b = j;
                this.f27042c = str;
                this.f27043d = str2;
                this.f27044e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.this.f27036f == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("m_download_end", this.f27040a, this.f27041b + "", this.f27042c, i.this.f27036f.getId(), i.this.f27034d, this.f27043d, "2");
                    nVar.n(i.this.f27036f.getRequestId());
                    nVar.k(i.this.f27036f.getCurrentLocalRid());
                    nVar.o(i.this.f27036f.getRequestIdNotice());
                    nVar.b(i.this.f27036f.getId());
                    nVar.a(i.this.f27036f.getAdSpaceT());
                    nVar.b("scenes", "1");
                    nVar.b("url", this.f27042c);
                    if (i.this.f27036f.getAdType() == 287) {
                        nVar.a("3");
                    } else if (i.this.f27036f.getAdType() == 94) {
                        nVar.a("1");
                    }
                    if (!TextUtils.isEmpty(this.f27044e)) {
                        nVar.q(this.f27044e);
                    }
                    b.b(nVar, i.this.f27036f);
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, i.this.f27034d, i.this.f27036f);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    }
                }
            }
        }

        public i(int i7, String str, String str2, String str3, CampaignEx campaignEx, n nVar, Handler handler, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f27032b = i7;
            this.f27033c = str;
            this.f27034d = str2;
            this.f27035e = str3;
            this.f27036f = campaignEx;
            this.f27037g = nVar;
            this.f27038h = handler;
            this.f27039i = copyOnWriteArrayList;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
            int i7 = this.f27032b;
            if (i7 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 201;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27034d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f27033c);
                bundle.putString("request_id", this.f27035e);
                bundle.putString("key", this.f27034d + "_" + this.f27035e + "_" + this.f27036f.getSecondRequestIndex());
                bundle.putString("url", str);
                bundle.putString(PglCryptUtils.KEY_MESSAGE, str2);
                messageObtain.setData(bundle);
                this.f27038h.sendMessage(messageObtain);
                return;
            }
            if (i7 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27034d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f27033c);
                bundle2.putString("request_id", this.f27035e);
                bundle2.putString("key", this.f27034d + "_" + this.f27035e + "_" + this.f27036f.getSecondRequestIndex());
                bundle2.putString("url", str);
                bundle2.putString(PglCryptUtils.KEY_MESSAGE, str2);
                messageObtain2.setData(bundle2);
                this.f27038h.sendMessage(messageObtain2);
                if (this.f27031a) {
                    a(3, System.currentTimeMillis() - this.j, str, "url download failed", "");
                    return;
                }
                return;
            }
            if (i7 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 205;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27034d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f27033c);
            bundle3.putString("request_id", this.f27035e);
            bundle3.putString("key", this.f27034d + "_" + this.f27035e + "_" + this.f27036f.getSecondRequestIndex());
            bundle3.putString(PglCryptUtils.KEY_MESSAGE, str2);
            messageObtain3.setData(bundle3);
            this.f27038h.sendMessage(messageObtain3);
            if (this.f27037g != null) {
                try {
                    this.f27037g.a(str, this.f27035e, b.b(880006, new MBridgeIds(this.f27033c, this.f27034d, this.f27035e), str2, null, null));
                } catch (Exception e2) {
                    p0.b("RewardCampaignsResourceManager", e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z3) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            int i7 = this.f27032b;
            if (i7 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27034d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f27033c);
                bundle.putString("request_id", this.f27035e);
                bundle.putString("key", this.f27034d + "_" + this.f27035e + "_" + this.f27036f.getSecondRequestIndex());
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.f27038h.sendMessage(messageObtain);
                return;
            }
            if (i7 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27034d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f27033c);
                bundle2.putString("request_id", this.f27035e);
                bundle2.putString("key", this.f27034d + "_" + this.f27035e + "_" + this.f27036f.getSecondRequestIndex());
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.f27038h.sendMessage(messageObtain2);
                if (this.f27031a) {
                    a(1, System.currentTimeMillis() - this.j, str, "", str2);
                    return;
                }
                return;
            }
            if (i7 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 105;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27034d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f27033c);
            bundle3.putString("request_id", this.f27035e);
            bundle3.putString("key", this.f27034d + "_" + this.f27035e + "_" + this.f27036f.getSecondRequestIndex());
            messageObtain3.setData(bundle3);
            this.f27038h.sendMessage(messageObtain3);
            n nVar = this.f27037g;
            if (nVar != null) {
                nVar.a(this.f27033c, this.f27034d, this.f27035e, str);
            }
        }

        public void a(boolean z3) {
            this.f27031a = z3;
        }

        private void a(int i7, long j, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i7, j, str, str2, str3));
        }
    }

    public static final class j implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f27046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f27047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f27048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f27049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f27050e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CampaignEx f27051f;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f27052a;

            public a(String str) {
                this.f27052a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.this.f27051f != null) {
                    try {
                        com.mbridge.msdk.foundation.db.n nVarA = com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                        p0.a("RewardCampaignsResourceManager", "campaign is null");
                        com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                        nVar.j("2000044");
                        nVar.c(l0.s(com.mbridge.msdk.foundation.controller.c.m().d()));
                        nVar.b(j.this.f27051f.getId());
                        nVar.i(j.this.f27051f.getImageUrl());
                        nVar.n(j.this.f27051f.getRequestId());
                        nVar.k(j.this.f27051f.getCurrentLocalRid());
                        nVar.o(j.this.f27051f.getRequestIdNotice());
                        nVar.u(j.this.f27048c);
                        nVar.m(this.f27052a);
                        nVar.b("scenes", "1");
                        nVarA.a(nVar);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            p0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            }
        }

        public j(Handler handler, int i7, String str, String str2, String str3, CampaignEx campaignEx) {
            this.f27046a = handler;
            this.f27047b = i7;
            this.f27049d = str;
            this.f27048c = str2;
            this.f27050e = str3;
            this.f27051f = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            Message messageObtain = Message.obtain();
            messageObtain.what = this.f27047b == 0 ? 202 : 204;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27048c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f27049d);
            bundle.putString("request_id", this.f27050e);
            bundle.putString("key", this.f27048c + "_" + this.f27050e + "_" + this.f27051f.getSecondRequestIndex());
            messageObtain.setData(bundle);
            this.f27046a.sendMessage(messageObtain);
            a aVar = new a(str);
            if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
            } else {
                aVar.run();
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            ResDownloadCheckManager.getInstance().setImageDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = this.f27047b == 0 ? 102 : 104;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27048c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f27049d);
            bundle.putString("request_id", this.f27050e);
            bundle.putString("key", this.f27048c + "_" + this.f27050e + "_" + this.f27051f.getSecondRequestIndex());
            messageObtain.setData(bundle);
            this.f27046a.sendMessage(messageObtain);
        }
    }

    public static final class l implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f27060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f27061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f27062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f27063e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CampaignEx f27064f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f27065g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Handler f27066h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private n f27067i;
        private CopyOnWriteArrayList<CampaignEx> j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f27059a = false;
        private long k = System.currentTimeMillis();

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f27068a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f27069b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27070c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f27071d;

            public a(int i7, String str, String str2, String str3) {
                this.f27068a = i7;
                this.f27069b = str;
                this.f27070c = str2;
                this.f27071d = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (l.this.f27064f == null || l.this.f27060b == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                    nVar.j("m_download_end");
                    if (l.this.f27060b != null) {
                        nVar.c(l0.s(l.this.f27060b.getApplicationContext()));
                    }
                    nVar.d(this.f27068a);
                    if (l.this.f27064f != null) {
                        nVar.b(l.this.f27064f.getId());
                        nVar.n(l.this.f27064f.getRequestId());
                        nVar.k(l.this.f27064f.getCurrentLocalRid());
                        nVar.o(l.this.f27064f.getRequestIdNotice());
                    }
                    nVar.t(this.f27069b);
                    nVar.m(this.f27070c);
                    nVar.u(l.this.f27061c);
                    if (!TextUtils.isEmpty(this.f27071d)) {
                        nVar.q(this.f27071d);
                    }
                    nVar.e(2);
                    nVar.b("scenes", "1");
                    nVar.b("url", this.f27069b);
                    b.b(nVar, l.this.f27064f);
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, l.this.f27064f);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$l$b, reason: collision with other inner class name */
        public class RunnableC0250b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f27073a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f27074b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27075c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f27076d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f27077e;

            public RunnableC0250b(int i7, long j, String str, String str2, String str3) {
                this.f27073a = i7;
                this.f27074b = j;
                this.f27075c = str;
                this.f27076d = str2;
                this.f27077e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (l.this.f27064f == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("m_download_end", this.f27073a, this.f27074b + "", this.f27075c, l.this.f27064f.getId(), l.this.f27061c, this.f27076d, "1");
                    nVar.n(l.this.f27064f.getRequestId());
                    nVar.k(l.this.f27064f.getCurrentLocalRid());
                    nVar.o(l.this.f27064f.getRequestIdNotice());
                    nVar.b(l.this.f27064f.getId());
                    nVar.a(l.this.f27064f.getAdSpaceT());
                    nVar.q(this.f27077e);
                    nVar.b("scenes", "1");
                    if (l.this.f27064f.getAdType() == 287) {
                        nVar.a("3");
                    } else if (l.this.f27064f.getAdType() == 94) {
                        nVar.a("1");
                    }
                    nVar.b("url", this.f27075c);
                    nVar.e(3);
                    b.b(nVar, l.this.f27064f);
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, l.this.f27061c, l.this.f27064f);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    }
                }
            }
        }

        public l(Context context, String str, String str2, String str3, CampaignEx campaignEx, int i7, Handler handler, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f27060b = context;
            this.f27062d = str;
            this.f27061c = str2;
            this.f27063e = str3;
            this.f27064f = campaignEx;
            this.f27065g = i7;
            this.f27066h = handler;
            this.f27067i = nVar;
            this.j = copyOnWriteArrayList;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            int i7 = this.f27065g;
            if (i7 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27061c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f27062d);
                bundle.putString("request_id", this.f27063e);
                bundle.putString("key", this.f27061c + "_" + this.f27063e + "_" + this.f27064f.getSecondRequestIndex());
                bundle.putString("url", str2);
                bundle.putString(PglCryptUtils.KEY_MESSAGE, str);
                messageObtain.setData(bundle);
                this.f27066h.sendMessage(messageObtain);
                return;
            }
            if (i7 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27061c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f27062d);
                bundle2.putString("request_id", this.f27063e);
                bundle2.putString("url", str2);
                bundle2.putString("key", this.f27061c + "_" + this.f27063e + "_" + this.f27064f.getSecondRequestIndex());
                bundle2.putString(PglCryptUtils.KEY_MESSAGE, str);
                messageObtain2.setData(bundle2);
                this.f27066h.sendMessage(messageObtain2);
                if (this.f27059a) {
                    a(3, jCurrentTimeMillis, str2, "zip download failed", "");
                    return;
                }
                return;
            }
            if (i7 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 203;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27061c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f27062d);
            bundle3.putString("request_id", this.f27063e);
            bundle3.putString("url", str2);
            bundle3.putString("key", this.f27061c + "_" + this.f27063e + "_" + this.f27064f.getSecondRequestIndex());
            bundle3.putString(PglCryptUtils.KEY_MESSAGE, str);
            messageObtain3.setData(bundle3);
            this.f27066h.sendMessage(messageObtain3);
            if (this.f27067i != null) {
                try {
                    this.f27067i.a(str2, this.f27063e, b.b(880006, new MBridgeIds(this.f27062d, this.f27061c, this.f27063e), "", null, null));
                } catch (Exception e2) {
                    p0.b("RewardCampaignsResourceManager", e2.getMessage());
                }
            }
            a(3, str2, str, "");
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z3) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            int i7 = this.f27065g;
            if (i7 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27061c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f27062d);
                bundle.putString("request_id", this.f27063e);
                bundle.putString("key", this.f27061c + "_" + this.f27063e + "_" + this.f27064f.getSecondRequestIndex());
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.f27066h.sendMessage(messageObtain);
                return;
            }
            if (i7 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27061c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f27062d);
                bundle2.putString("request_id", this.f27063e);
                bundle2.putString("key", this.f27061c + "_" + this.f27063e + "_" + this.f27064f.getSecondRequestIndex());
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.f27066h.sendMessage(messageObtain2);
                if (this.f27059a) {
                    a(1, jCurrentTimeMillis, str, "", str2);
                    return;
                }
                return;
            }
            if (i7 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 103;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27061c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f27062d);
            bundle3.putString("request_id", this.f27063e);
            bundle3.putString("key", this.f27061c + "_" + this.f27063e + "_" + this.f27064f.getSecondRequestIndex());
            messageObtain3.setData(bundle3);
            this.f27066h.sendMessage(messageObtain3);
            n nVar = this.f27067i;
            if (nVar != null) {
                nVar.a(this.f27062d, this.f27061c, this.f27063e, str);
            }
            if (z3) {
                return;
            }
            a(1, str, "", str2);
        }

        public void a(boolean z3) {
            this.f27059a = z3;
        }

        private void a(int i7, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i7, str, str2, str3));
        }

        private void a(int i7, long j, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new RunnableC0250b(i7, j, str, str2, str3));
        }
    }

    public static final class m extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f27079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ConcurrentHashMap<String, h> f27080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f27081c;

        public m(Looper looper) {
            super(looper);
            this.f27080b = new ConcurrentHashMap<>();
            this.f27081c = new ConcurrentHashMap<>();
        }

        public void a(String str, h hVar) {
            this.f27080b.put(str, hVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:175:0x0365 A[Catch: Exception -> 0x0353, TRY_LEAVE, TryCatch #9 {Exception -> 0x0353, blocks: (B:165:0x0339, B:175:0x0365), top: B:249:0x00a0 }] */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v26 */
        /* JADX WARN: Type inference failed for: r10v27 */
        /* JADX WARN: Type inference failed for: r10v28 */
        /* JADX WARN: Type inference failed for: r10v33 */
        /* JADX WARN: Type inference failed for: r10v37 */
        /* JADX WARN: Type inference failed for: r10v38 */
        /* JADX WARN: Type inference failed for: r10v39 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v44 */
        /* JADX WARN: Type inference failed for: r10v5, types: [com.mbridge.msdk.foundation.entity.CampaignEx] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r12v1, types: [int] */
        /* JADX WARN: Type inference failed for: r12v11 */
        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r12v3 */
        /* JADX WARN: Type inference failed for: r12v4 */
        /* JADX WARN: Type inference failed for: r12v5 */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* JADX WARN: Type inference failed for: r12v8 */
        /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r15v10 */
        /* JADX WARN: Type inference failed for: r15v14 */
        /* JADX WARN: Type inference failed for: r15v15 */
        /* JADX WARN: Type inference failed for: r15v2 */
        /* JADX WARN: Type inference failed for: r15v3 */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r15v5 */
        /* JADX WARN: Type inference failed for: r15v6 */
        /* JADX WARN: Type inference failed for: r15v8 */
        /* JADX WARN: Type inference failed for: r15v9 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v4 */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v6, types: [int] */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r6v8 */
        /* JADX WARN: Type inference failed for: r6v9 */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(android.os.Message r30) {
            /*
                Method dump skipped, instruction units count: 1198
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.m.handleMessage(android.os.Message):void");
        }

        public void a(Context context) {
            this.f27079a = context;
        }

        public void a(String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f27081c.put(str, copyOnWriteArrayList);
        }
    }

    public interface n {
        void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4);
    }

    public interface o {
        void a(String str, String str2, String str3, a.C0301a c0301a, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4, String str5, a.C0301a c0301a);
    }

    public static final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f27121a = new b(null);
    }

    public /* synthetic */ b(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i7) {
        if (i7 == 200) {
            return 880004;
        }
        if (i7 == 201) {
            return 880007;
        }
        if (i7 != 203) {
            return i7 != 205 ? 880024 : 880005;
        }
        return 880006;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized String d(int i7) {
        return i7 != 200 ? i7 != 201 ? i7 != 203 ? i7 != 205 ? "unknown" : "tpl" : "temp" : "zip/html" : "video";
    }

    private b() {
        this.f26965c = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;
        this.f26966d = "down_type";
        this.f26967e = "h3c";
        this.f26968f = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        f26962g = new ConcurrentHashMap<>();
        handlerThread.start();
        this.f26963a = new m(handlerThread.getLooper());
    }

    public void c() {
    }

    public static b b() {
        return r.f27121a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.mbridge.msdk.foundation.entity.n nVar, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), campaignEx.getCampaignUnitId());
            if (cVarC != null) {
                nVar.s(cVarC.x());
            }
            com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (aVarC != null) {
                nVar.r(aVarC.f());
            }
        } catch (Exception e2) {
            p0.b("RewardCampaignsResourceManager", e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.mbridge.msdk.foundation.error.b b(int i7, MBridgeIds mBridgeIds, String str, Throwable th, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i7);
        bVar.a(mBridgeIds);
        bVar.a(th);
        bVar.c(str);
        bVar.a(campaignEx);
        return bVar;
    }

    public static final class k implements com.mbridge.msdk.videocommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f27054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f27055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f27056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f27057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f27058e;

        public k(Handler handler, String str, String str2, String str3, String str4) {
            this.f27054a = handler;
            this.f27056c = str;
            this.f27055b = str2;
            this.f27057d = str3;
            this.f27058e = str4;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27055b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f27056c);
            bundle.putString("request_id", this.f27057d);
            bundle.putString("key", this.f27058e);
            bundle.putString("url", str);
            messageObtain.setData(bundle);
            this.f27054a.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str2, false);
            Message messageObtain = Message.obtain();
            messageObtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27055b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f27056c);
            bundle.putString("request_id", this.f27057d);
            bundle.putString("url", str2);
            bundle.putString("key", this.f27058e);
            bundle.putString(PglCryptUtils.KEY_MESSAGE, str);
            messageObtain.setData(bundle);
            this.f27054a.sendMessage(messageObtain);
        }
    }

    public synchronized void a(Context context, boolean z3, int i7, boolean z7, int i9, String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, h hVar, n nVar) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        String str4 = str2 + "_" + str3 + "_" + copyOnWriteArrayList2.get(0).getSecondRequestIndex();
        f26962g.put(str4, new f(z3, z7, i7, copyOnWriteArrayList2.size(), str2, str3, i9, copyOnWriteArrayList2));
        this.f26963a.a(str4, hVar);
        this.f26963a.a(context);
        this.f26963a.a(str4, copyOnWriteArrayList2);
        this.f26963a.post(new a(copyOnWriteArrayList2, context, str2, i9, str, str3, str4, nVar));
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$b, reason: collision with other inner class name */
    public class C0249b implements y.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26979b;

        public C0249b(int i7, CampaignEx campaignEx) {
            this.f26978a = i7;
            this.f26979b = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.tools.y.c
        public void a(String str, String str2, String str3, String str4, boolean z3) {
            if (z3) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                int i7 = this.f26978a;
                if (i7 == 0) {
                    nVar.e(1);
                    nVar.d(1);
                    nVar.j("m_download_end");
                } else if (i7 == 1) {
                    nVar.e(2);
                    nVar.d(1);
                    nVar.j("m_download_end");
                } else if (i7 == 2) {
                    nVar.e(3);
                    nVar.d(1);
                    nVar.j("m_download_end");
                    nVar.b(this.f26979b.isMraid() ? com.mbridge.msdk.foundation.entity.n.f25357N : com.mbridge.msdk.foundation.entity.n.f25358O);
                    nVar.f("1");
                }
                nVar.o(this.f26979b.getRequestIdNotice());
                nVar.b("url", str);
                nVar.b("scenes", "1");
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, this.f26979b);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardCampaignsResourceManager", e2.getMessage());
                }
            }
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
            com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
            int i7 = this.f26978a;
            if (i7 == 0) {
                nVar.e(1);
                nVar.d(3);
                nVar.j("m_download_end");
            } else if (i7 == 1) {
                nVar.e(2);
                nVar.d(3);
                nVar.j("m_download_end");
            } else if (i7 == 2) {
                nVar.e(3);
                nVar.d(3);
                nVar.j("m_download_end");
                nVar.b(this.f26979b.isMraid() ? com.mbridge.msdk.foundation.entity.n.f25357N : com.mbridge.msdk.foundation.entity.n.f25358O);
                nVar.f("1");
            }
            b.b(nVar, this.f26979b);
            nVar.o(this.f26979b.getRequestIdNotice());
            nVar.m(message);
            nVar.b("scenes", "1");
            nVar.b("url", str);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, this.f26979b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7, CampaignEx campaignEx, String str, String str2) {
        y.a(i7, str, str2, new C0249b(i7, campaignEx), campaignEx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2, String str3, CampaignEx campaignEx, String str4, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || campaignEx.isMraid()) {
            return;
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = a(campaignEx, 3);
        if (str4.contains(".zip") && str4.contains(ResourceManager.KEY_MD5FILENAME)) {
            boolean zIsEmpty = TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(str4));
            try {
                l lVar = new l(context, str, str2, str3, campaignEx, TTVideoEngineInterface.PLAYER_OPTION_SET_FIRST_FRAME_MILLISECOND, this.f26963a, nVar, copyOnWriteArrayList);
                lVar.a(zIsEmpty);
                H5DownLoadManager.getInstance().downloadH5Res(cVarA, str4, lVar);
                return;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    return;
                }
                return;
            }
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str4));
        try {
            i iVar = new i(TTVideoEngineInterface.PLAYER_OPTION_SET_FIRST_FRAME_MILLISECOND, str, str2, str3, campaignEx, nVar, this.f26963a, copyOnWriteArrayList);
            iVar.a(zIsEmpty2);
            H5DownLoadManager.getInstance().downloadH5Res(cVarA, str4, iVar);
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
            }
        }
    }

    public static class q extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f27113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WindVaneWebView f27114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f27115d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f27116e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final a.C0301a f27117f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final CampaignEx f27118g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f27119h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f27120i;
        private boolean j;
        private boolean k;

        public q(String str, boolean z3, WindVaneWebView windVaneWebView, String str2, String str3, a.C0301a c0301a, CampaignEx campaignEx, boolean z7, String str4) {
            this.f27113b = z3;
            this.f27114c = windVaneWebView;
            this.f27115d = str2;
            this.f27116e = str3;
            this.f27117f = c0301a;
            this.f27118g = campaignEx;
            this.f27112a = str;
            this.f27119h = z7;
            this.f27120i = str4;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                eVar.a("result", Integer.valueOf(i7));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.f27118g, eVar);
            } catch (Throwable th) {
                p0.b("WindVaneWebView", th.getMessage());
            }
            if (this.k) {
                return;
            }
            if (this.f27114c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f27112a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i7);
                    jSONObject2.put("error", "");
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f27114c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("WindVaneWebView", e2.getLocalizedMessage());
                    }
                }
            }
            String str = this.f27116e + "_" + this.f27118g.getId() + "_" + this.f27118g.getRequestId() + "_" + this.f27115d;
            if (i7 == 1) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27116e + "_" + this.f27120i + "_" + this.f27115d, true);
                a.C0301a c0301a = this.f27117f;
                if (c0301a != null) {
                    c0301a.a(true);
                }
                if (this.f27113b) {
                    if (this.f27118g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(str, this.f27117f, false, this.f27119h);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str, this.f27117f, false, this.f27119h);
                    }
                } else if (this.f27118g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(str, this.f27117f, false, this.f27119h);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str, this.f27117f, false, this.f27119h);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27116e + "_" + this.f27120i + "_" + this.f27115d, false);
                a.C0301a c0301a2 = this.f27117f;
                if (c0301a2 != null) {
                    c0301a2.a(false);
                }
            }
            this.k = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) {
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27116e + "_" + this.f27120i + "_" + this.f27115d, false);
            a.C0301a c0301a = this.f27117f;
            if (c0301a != null) {
                c0301a.a(false);
            }
            if (this.f27114c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f27112a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f27114c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("WindVaneWebView", e2.getLocalizedMessage());
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            if (this.j) {
                return;
            }
            if (!str.contains("wfr=1")) {
                if (this.f27114c != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.f27112a);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f27114c, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            p0.b("WindVaneWebView", e2.getLocalizedMessage());
                        }
                    }
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27116e + "_" + this.f27120i + "_" + this.f27115d, true);
                a.C0301a c0301a = this.f27117f;
                if (c0301a != null) {
                    c0301a.a(true);
                }
                String str2 = this.f27116e + "_" + this.f27118g.getId() + "_" + this.f27118g.getRequestId() + "_" + this.f27115d;
                if (this.f27113b) {
                    if (this.f27118g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(287, this.f27118g.getRequestIdNotice(), this.f27117f);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str2, this.f27117f, false, this.f27119h);
                    }
                } else if (this.f27118g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.f27118g.getRequestIdNotice(), this.f27117f);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str2, this.f27117f, false, this.f27119h);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.j = true;
        }
    }

    public static class g extends com.mbridge.msdk.mbsignalcommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f27013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f27014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f27015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f27016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f27018f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f27019g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f27020h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f27021i;
        private a.C0301a j;
        private CampaignEx k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f27022l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private com.mbridge.msdk.videocommon.setting.c f27023m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final o f27024n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f27025o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f27026p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f27027q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f27028r = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f27029s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f27030t;

        public g(boolean z3, Handler handler, Runnable runnable, boolean z7, boolean z10, int i7, String str, String str2, String str3, String str4, a.C0301a c0301a, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, o oVar, boolean z11, long j) {
            this.f27013a = handler;
            this.f27014b = runnable;
            this.f27015c = z7;
            this.f27016d = z10;
            this.f27017e = i7;
            this.f27018f = str;
            this.f27020h = str2;
            this.f27019g = str3;
            this.f27021i = str4;
            this.j = c0301a;
            this.k = campaignEx;
            this.f27022l = copyOnWriteArrayList;
            this.f27023m = cVar;
            this.f27024n = oVar;
            this.f27025o = z11;
            this.f27029s = z3;
            this.f27030t = j;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7) {
            Runnable runnable;
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 1);
                eVar.a("result", Integer.valueOf(i7));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.k, eVar);
            } catch (Throwable th) {
                p0.b("RVWindVaneWebView", th.getMessage());
            }
            if (this.f27027q) {
                return;
            }
            String str = this.f27019g + "_" + this.f27018f;
            if (i7 == 1) {
                if (this.f27025o) {
                    com.mbridge.msdk.videocommon.a.d(this.f27019g + "_" + this.f27021i);
                } else {
                    com.mbridge.msdk.videocommon.a.c(this.f27019g + "_" + this.f27021i);
                }
                com.mbridge.msdk.videocommon.a.a(this.f27019g + "_" + this.f27021i + "_" + this.f27018f, this.j, true, this.f27025o);
                Handler handler = this.f27013a;
                if (handler != null && (runnable = this.f27014b) != null) {
                    handler.removeCallbacks(runnable);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27019g + "_" + this.f27021i + "_" + this.f27018f, true);
                a.C0301a c0301a = this.j;
                if (c0301a != null) {
                    c0301a.a(true);
                }
                o oVar = this.f27024n;
                if (oVar != null) {
                    oVar.a(str, this.f27020h, this.f27019g, this.f27021i, this.f27018f, this.j);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27019g + "_" + this.f27021i + "_" + this.f27018f, false);
                a.C0301a c0301a2 = this.j;
                if (c0301a2 != null) {
                    c0301a2.a(false);
                }
                if (this.f27024n != null) {
                    this.f27024n.a(str, this.f27021i, this.f27018f, this.j, b.b(880008, new MBridgeIds(this.f27020h, this.f27019g, this.f27021i), AbstractC3879d.k(i7, "readyState:"), null, this.k));
                }
            }
            this.f27027q = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a
        public void a(WebView webView, String str, String str2, int i7, int i9) {
            boolean z3 = true;
            if (i7 == 1) {
                try {
                    com.mbridge.msdk.reward.controller.a aVar = new com.mbridge.msdk.reward.controller.a();
                    aVar.e(false);
                    if (i9 != 2) {
                        z3 = false;
                    }
                    aVar.d(z3);
                    aVar.c(str, str2);
                    aVar.a(new com.mbridge.msdk.video.bt.module.orglistener.a(null));
                    aVar.a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, i9, str2, true, 1));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RVWindVaneWebView", e2.getMessage());
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a
        public void a(Object obj, String str) {
            if (obj != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    String strOptString = new JSONObject(str).optString("id");
                    com.mbridge.msdk.video.bt.component.d.c().b(obj, strOptString);
                    String strF = com.mbridge.msdk.video.bt.component.d.c().f(strOptString);
                    CampaignEx campaignExC = com.mbridge.msdk.video.bt.component.d.c().c(strOptString);
                    com.mbridge.msdk.videocommon.setting.c cVarD = com.mbridge.msdk.video.bt.component.d.c().d(strOptString);
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(campaignExC);
                    WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f26708b;
                    if (windVaneWebView != null) {
                        b.b().a(this.f27029s, windVaneWebView, campaignExC, (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList, cVarD, strF, strOptString, this.f27028r == 0 ? 3 : 6);
                        this.f27028r++;
                    }
                } catch (Throwable th) {
                    p0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            Runnable runnable;
            super.a(webView, str);
            if (this.f27026p) {
                return;
            }
            String str2 = this.f27019g + "_" + this.f27018f;
            if (!str.contains("wfr=1")) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27019g + "_" + this.f27021i + "_" + this.f27018f, true);
                Handler handler = this.f27013a;
                if (handler != null && (runnable = this.f27014b) != null) {
                    handler.removeCallbacks(runnable);
                }
                a.C0301a c0301a = this.j;
                if (c0301a != null) {
                    c0301a.a(true);
                }
                o oVar = this.f27024n;
                if (oVar != null) {
                    oVar.a(str2, this.f27020h, this.f27019g, this.f27021i, this.f27018f, this.j);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.f27026p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) {
            super.a(webView, i7, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27019g + "_" + this.f27021i + "_" + this.f27018f, false);
            if (this.f27024n != null) {
                String str3 = this.f27019g + "_" + this.f27018f;
                a.C0301a c0301a = this.j;
                if (c0301a != null) {
                    c0301a.a(false);
                }
                this.f27024n.a(str3, this.f27021i, this.f27018f, this.j, b.b(880008, new MBridgeIds(this.f27020h, this.f27019g, this.f27021i), N.j(i7, "onReceivedError： ", "  ", str), null, this.k));
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView) {
            if (webView != null) {
                try {
                    com.mbridge.msdk.video.bt.component.d.c().c(this.f27019g, this.f27021i);
                } catch (Throwable th) {
                    p0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }
    }

    public static class p extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f27082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f27083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f27084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f27085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f27086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final o f27087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final WindVaneWebView f27088g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f27089h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f27090i;
        private final String j;
        private final a.C0301a k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final CampaignEx f27091l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f27092m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f27093n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f27094o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f27095p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Runnable f27096q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Runnable f27097r;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f27098a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a.C0301a f27099b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27100c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f27101d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f27102e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f27103f;

            public a(o oVar, a.C0301a c0301a, String str, String str2, String str3, String str4) {
                this.f27098a = oVar;
                this.f27099b = c0301a;
                this.f27100c = str;
                this.f27101d = str2;
                this.f27102e = str3;
                this.f27103f = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                a.C0301a c0301a;
                if (this.f27098a != null && (c0301a = this.f27099b) != null) {
                    c0301a.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27100c + "_" + this.f27101d + "_" + this.f27102e, true);
                    o oVar = this.f27098a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.f27100c);
                    sb2.append("_");
                    sb2.append(this.f27102e);
                    oVar.a(sb2.toString(), this.f27103f, this.f27100c, this.f27101d, this.f27102e, this.f27099b);
                }
                a.C0301a c0301a2 = this.f27099b;
                if (c0301a2 == null || (windVaneWebViewB = c0301a2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("WindVaneWebView", e2.getMessage());
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$p$b, reason: collision with other inner class name */
        public class RunnableC0251b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f27105a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a.C0301a f27106b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27107c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f27108d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f27109e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f27110f;

            public RunnableC0251b(o oVar, a.C0301a c0301a, String str, String str2, String str3, String str4) {
                this.f27105a = oVar;
                this.f27106b = c0301a;
                this.f27107c = str;
                this.f27108d = str2;
                this.f27109e = str3;
                this.f27110f = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                a.C0301a c0301a;
                if (this.f27105a != null && (c0301a = this.f27106b) != null) {
                    c0301a.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27107c + "_" + this.f27108d + "_" + this.f27109e, true);
                    o oVar = this.f27105a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.f27107c);
                    sb2.append("_");
                    sb2.append(this.f27109e);
                    oVar.a(sb2.toString(), this.f27110f, this.f27107c, this.f27108d, this.f27109e, this.f27106b);
                }
                a.C0301a c0301a2 = this.f27106b;
                if (c0301a2 == null || (windVaneWebViewB = c0301a2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("WindVaneWebView", e2.getMessage());
                    }
                }
            }
        }

        public p(Handler handler, Runnable runnable, boolean z3, boolean z7, String str, o oVar, WindVaneWebView windVaneWebView, String str2, String str3, String str4, a.C0301a c0301a, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, long j) {
            this.f27082a = handler;
            this.f27083b = runnable;
            this.f27084c = z3;
            this.f27085d = z7;
            this.f27086e = str;
            this.f27087f = oVar;
            this.f27088g = windVaneWebView;
            this.f27089h = str2;
            this.f27090i = str4;
            this.j = str3;
            this.k = c0301a;
            this.f27091l = campaignEx;
            this.f27092m = copyOnWriteArrayList;
            this.f27093n = j;
            a aVar = new a(oVar, c0301a, str4, str, str2, str3);
            this.f27097r = aVar;
            this.f27096q = new RunnableC0251b(oVar, c0301a, str4, str, str2, str3);
            if (handler != null) {
                handler.postDelayed(aVar, 5000L);
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.a(webView, i7);
            Handler handler2 = this.f27082a;
            if (handler2 != null && (runnable2 = this.f27096q) != null) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.f27082a;
            if (handler3 != null && (runnable = this.f27097r) != null) {
                handler3.removeCallbacks(runnable);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                eVar.a("result", Integer.valueOf(i7));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.f27091l, eVar);
            } catch (Throwable th) {
                p0.b("WindVaneWebView", th.getMessage());
            }
            if (this.f27095p) {
                return;
            }
            String str = this.f27090i + "_" + this.f27089h;
            if (i7 == 1) {
                Runnable runnable3 = this.f27083b;
                if (runnable3 != null && (handler = this.f27082a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27090i + "_" + this.f27086e + "_" + this.f27089h, true);
                a.C0301a c0301a = this.k;
                if (c0301a != null) {
                    c0301a.a(true);
                }
                if (this.f27084c) {
                    if (this.f27085d) {
                        com.mbridge.msdk.videocommon.a.a(287, this.f27091l.getRequestIdNotice(), this.k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(287, this.f27091l.getRequestIdNotice(), this.k);
                    }
                } else if (this.f27085d) {
                    com.mbridge.msdk.videocommon.a.a(94, this.f27091l.getRequestIdNotice(), this.k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.f27091l.getRequestIdNotice(), this.k);
                }
                o oVar = this.f27087f;
                if (oVar != null) {
                    oVar.a(str, this.j, this.f27090i, this.f27086e, this.f27089h, this.k);
                }
            } else if (this.f27087f != null) {
                this.f27087f.a(str, this.f27086e, this.f27089h, this.k, b.b(880009, new MBridgeIds(this.j, this.f27090i, this.f27086e), AbstractC3879d.k(i7, "readyState:"), null, this.f27091l));
            }
            this.f27095p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) {
            super.a(webView, i7, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27090i + "_" + this.f27086e + "_" + this.f27089h, false);
            Handler handler = this.f27082a;
            if (handler != null) {
                if (this.f27096q != null) {
                    handler.removeCallbacks(this.f27097r);
                }
                Runnable runnable = this.f27096q;
                if (runnable != null) {
                    this.f27082a.removeCallbacks(runnable);
                }
            }
            try {
                String str3 = this.f27090i + "_" + this.f27089h;
                a.C0301a c0301a = this.k;
                if (c0301a != null) {
                    c0301a.a(false);
                }
                if (this.f27087f != null) {
                    this.f27087f.a(str3, this.f27086e, str2, this.k, b.b(880009, new MBridgeIds(this.j, this.f27090i, this.f27086e), i7 + "#" + str, null, this.f27091l));
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("WindVaneWebView", e2.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27090i + "_" + this.f27086e + "_" + this.f27089h, false);
            Handler handler = this.f27082a;
            if (handler != null) {
                if (this.f27096q != null) {
                    handler.removeCallbacks(this.f27097r);
                }
                Runnable runnable = this.f27096q;
                if (runnable != null) {
                    this.f27082a.removeCallbacks(runnable);
                }
            }
            try {
                String str = this.f27090i + "_" + this.f27089h;
                a.C0301a c0301a = this.k;
                if (c0301a != null) {
                    c0301a.a(false);
                }
                if (this.f27087f != null) {
                    MBridgeIds mBridgeIds = new MBridgeIds(this.j, this.f27090i, this.f27086e);
                    StringBuilder sb2 = new StringBuilder("onReceivedSslError:");
                    sb2.append(sslError == null ? "" : Integer.valueOf(sslError.getPrimaryError()));
                    this.f27087f.a(str, this.f27086e, this.f27089h, this.k, b.b(880009, mBridgeIds, sb2.toString(), null, this.f27091l));
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("WindVaneWebView", e2.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.a(webView, str);
            Handler handler2 = this.f27082a;
            if (handler2 != null && (runnable2 = this.f27097r) != null) {
                handler2.removeCallbacks(runnable2);
            }
            if (this.f27094o) {
                return;
            }
            if (!str.contains("wfr=1")) {
                String str2 = this.f27090i + "_" + this.f27089h;
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f27090i + "_" + this.f27086e + "_" + this.f27089h, true);
                Runnable runnable3 = this.f27083b;
                if (runnable3 != null && (handler = this.f27082a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                a.C0301a c0301a = this.k;
                if (c0301a != null) {
                    c0301a.a(true);
                }
                if (this.f27084c) {
                    if (this.f27091l.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(287, this.f27091l.getRequestIdNotice(), this.k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(287, this.f27091l.getRequestIdNotice(), this.k);
                    }
                } else if (this.f27091l.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.f27091l.getRequestIdNotice(), this.k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.f27091l.getRequestIdNotice(), this.k);
                }
                o oVar = this.f27087f;
                if (oVar != null) {
                    oVar.a(str2, this.j, this.f27090i, this.f27086e, this.f27089h, this.k);
                }
            } else {
                Handler handler3 = this.f27082a;
                if (handler3 != null && (runnable = this.f27096q) != null) {
                    handler3.postDelayed(runnable, 5000L);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.f27094o = true;
        }
    }

    public synchronized void a(Context context, CampaignEx campaignEx, String str, String str2, String str3, n nVar) {
        try {
            this.f26963a.a(context);
            if (campaignEx != null) {
                String cMPTEntryUrl = campaignEx.getCMPTEntryUrl();
                if (campaignEx.isDynamicView()) {
                    if (u0.a(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, cMPTEntryUrl)) {
                        a(0, campaignEx, campaignEx.getMof_tplid() + "", cMPTEntryUrl);
                    }
                    ResDownloadCheckManager.getInstance().setZipDownloadDone(cMPTEntryUrl, true);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 105;
                    Bundle bundle = new Bundle();
                    bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                    bundle.putString("request_id", str3);
                    bundle.putString("key", str2 + "_" + str3 + "_" + campaignEx.getSecondRequestIndex());
                    bundle.putString("url", cMPTEntryUrl);
                    messageObtain.setData(bundle);
                    this.f26963a.sendMessage(messageObtain);
                    if (nVar != null) {
                        nVar.a(str, str2, str3, cMPTEntryUrl);
                    }
                    return;
                }
            }
            if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.c cVarB = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(campaignEx.getCurrentLocalRid());
                    if (cVarB == null) {
                        cVarB = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    com.mbridge.msdk.foundation.same.report.metrics.c cVar = cVarB;
                    cVar.a(campaignEx);
                    cVar.e(1);
                    cVar.f(a(campaignEx));
                    H5DownLoadManager.getInstance().downloadH5Res(cVar, campaignEx.getCMPTEntryUrl(), new c(str2, str, str3, campaignEx, nVar, context));
                } catch (Exception e2) {
                    p0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, int i7, CampaignEx campaignEx, String str, String str2, String str3, String str4) {
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new d(campaignEx, context, i7, str, str2, str3, str4));
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01b4 A[Catch: all -> 0x003c, TryCatch #7 {, blocks: (B:4:0x000b, B:5:0x0023, B:8:0x002b, B:16:0x0047, B:26:0x008a, B:29:0x0090, B:31:0x0096, B:34:0x00a5, B:36:0x00db, B:38:0x00f1, B:63:0x01b0, B:65:0x01b4, B:67:0x01bf, B:33:0x009f, B:60:0x0166, B:47:0x010d, B:49:0x011d, B:51:0x012f), top: B:81:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01bf A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #7 {, blocks: (B:4:0x000b, B:5:0x0023, B:8:0x002b, B:16:0x0047, B:26:0x008a, B:29:0x0090, B:31:0x0096, B:34:0x00a5, B:36:0x00db, B:38:0x00f1, B:63:0x01b0, B:65:0x01b4, B:67:0x01bf, B:33:0x009f, B:60:0x0166, B:47:0x010d, B:49:0x011d, B:51:0x012f), top: B:81:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(boolean r24, android.os.Handler r25, boolean r26, boolean r27, com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r28, java.lang.String r29, int r30, com.mbridge.msdk.foundation.entity.CampaignEx r31, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, com.mbridge.msdk.videocommon.setting.c r38, com.mbridge.msdk.reward.adapter.b.o r39) {
        /*
            Method dump skipped, instruction units count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a(boolean, android.os.Handler, boolean, boolean, com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView, java.lang.String, int, com.mbridge.msdk.foundation.entity.CampaignEx, java.util.concurrent.CopyOnWriteArrayList, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mbridge.msdk.videocommon.setting.c, com.mbridge.msdk.reward.adapter.b$o):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01db A[Catch: all -> 0x0046, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:13:0x004b, B:15:0x007e, B:18:0x008b, B:20:0x00a6, B:22:0x00ac, B:24:0x00b6, B:27:0x00bd, B:29:0x00c3, B:30:0x00cd, B:32:0x00d3, B:34:0x00e7, B:36:0x00f5, B:38:0x00fe, B:39:0x0102, B:42:0x0113, B:44:0x0161, B:46:0x0175, B:48:0x0195, B:57:0x01db, B:58:0x01fd, B:60:0x0201, B:41:0x010c), top: B:67:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0201 A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:13:0x004b, B:15:0x007e, B:18:0x008b, B:20:0x00a6, B:22:0x00ac, B:24:0x00b6, B:27:0x00bd, B:29:0x00c3, B:30:0x00cd, B:32:0x00d3, B:34:0x00e7, B:36:0x00f5, B:38:0x00fe, B:39:0x0102, B:42:0x0113, B:44:0x0161, B:46:0x0175, B:48:0x0195, B:57:0x01db, B:58:0x01fd, B:60:0x0201, B:41:0x010c), top: B:67:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(boolean r27, android.os.Handler r28, boolean r29, boolean r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, int r36, com.mbridge.msdk.foundation.entity.CampaignEx r37, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r38, java.lang.String r39, java.lang.String r40, com.mbridge.msdk.videocommon.setting.c r41, com.mbridge.msdk.reward.adapter.b.o r42, boolean r43) {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a(boolean, android.os.Handler, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, com.mbridge.msdk.foundation.entity.CampaignEx, java.util.concurrent.CopyOnWriteArrayList, java.lang.String, java.lang.String, com.mbridge.msdk.videocommon.setting.c, com.mbridge.msdk.reward.adapter.b$o, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z3, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, String str, String str2, int i7) {
        if (windVaneWebView != null) {
            if (campaignEx != null && cVar != null && campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", str2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "data is null");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        return;
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            p0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                            return;
                        }
                        return;
                    }
                }
                if (!TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e()) && campaignEx.getRewardTemplateMode().e().contains(CampaignEx.KEY_IS_CMPT_ENTRY)) {
                    p0.a("RewardCampaignsResourceManager", "getTeamplateUrl contains cmpt=1");
                    return;
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new e(z3, windVaneWebView, campaignEx, copyOnWriteArrayList, str, cVar, str2), i7 * 1000);
                    return;
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", str2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("result", 2);
                jSONObject4.put("error", "data is null");
                jSONObject3.put("data", jSONObject4);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z3, WindVaneWebView windVaneWebView, String str, int i7, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, com.mbridge.msdk.videocommon.setting.c cVar, String str4, boolean z7) {
        com.mbridge.msdk.video.signal.impl.k kVar;
        String requestId;
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", campaignEx, eVar);
            a.C0301a c0301a = new a.C0301a();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.c.m().d());
            if (campaignEx != null) {
                windVaneWebView2.setLocalRequestId(campaignEx.getCurrentLocalRid());
            }
            windVaneWebView2.setTempTypeForMetrics(2);
            c0301a.a(windVaneWebView2);
            String requestId2 = "";
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(str3);
                if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
                    for (int i9 = 0; i9 < copyOnWriteArrayList.size(); i9++) {
                        CampaignEx campaignEx2 = copyOnWriteArrayList.get(i9);
                        for (CampaignEx campaignEx3 : copyOnWriteArrayListB) {
                            if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                campaignEx2.setReady(true);
                                copyOnWriteArrayList.set(i9, campaignEx2);
                            }
                        }
                    }
                }
                com.mbridge.msdk.video.signal.impl.k kVar2 = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx, copyOnWriteArrayList);
                requestId = copyOnWriteArrayList.get(0).getRequestId();
                kVar = kVar2;
            } else {
                com.mbridge.msdk.video.signal.impl.k kVar3 = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx);
                if (campaignEx != null) {
                    requestId2 = campaignEx.getRequestId();
                }
                kVar = kVar3;
                requestId = requestId2;
            }
            kVar.g(i7);
            kVar.setUnitId(str3);
            kVar.c(str4);
            kVar.setRewardUnitSetting(cVar);
            kVar.d(z3);
            windVaneWebView2.setWebViewListener(new q(str4, false, windVaneWebView, str, str3, c0301a, campaignEx, z7, requestId));
            windVaneWebView2.setObject(kVar);
            windVaneWebView2.loadUrl(str2);
            windVaneWebView2.setRid(requestId);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
            }
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAabEntity() != null) {
                    return campaignEx.getAabEntity().h3c;
                }
            } catch (Throwable th) {
                p0.b("RewardCampaignsResourceManager", th.getMessage());
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(CampaignEx campaignEx, int i7) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVarB = campaignEx != null ? com.mbridge.msdk.foundation.same.report.metrics.d.b().b(campaignEx.getCurrentLocalRid()) : null;
        if (cVarB == null) {
            cVarB = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        cVarB.a(campaignEx);
        cVarB.f(a(campaignEx));
        cVarB.e(i7);
        return cVarB;
    }
}
