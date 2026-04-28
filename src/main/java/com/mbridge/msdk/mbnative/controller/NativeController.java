package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.j0;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.n0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.mbnative.controller.c;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import com.unity3d.services.core.fid.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;
import v7.AbstractC4530b;
import v7.C4529a;

/* JADX INFO: loaded from: classes3.dex */
public class NativeController extends com.mbridge.msdk.mbnative.controller.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f26391c0 = "NativeController";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static Map<String, Long> f26392d0 = new HashMap();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static boolean f26393e0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f26394A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f26395B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.task.b f26396C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private List<com.mbridge.msdk.mbnative.controller.c> f26397D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private List<c.d> f26398E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private CopyOnWriteArrayList<com.mbridge.msdk.foundation.same.task.a> f26399F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Hashtable<String, AbstractC4530b> f26400G;
    private int H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f26401I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private n f26402J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f26403K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f26404L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Timer f26405M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private String f26406N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private String f26407O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f26408P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private com.mbridge.msdk.setting.l f26409Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f26410R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f26411S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f26412T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f26413U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f26414V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f26415W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f26416X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private List<Campaign> f26417Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private String f26418Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private AbstractC4530b f26419a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<Integer> f26420b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private C4529a f26421b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<Integer> f26422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Map<String, Object> f26423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.setting.j f26424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.mbnative.listener.a f26425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private NativeListener.NativeTrackingListener f26426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f26427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f26428i;
    private String j;
    private Queue<Integer> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Queue<Long> f26429l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f26430m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.report.h f26431n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f26432o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.mbridge.msdk.click.a f26433p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f26434q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f26435r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f26436s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f26437t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f26438u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f26439v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f26440w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f26441x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f26442y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f26443z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f26444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NativeListener.NativeAdListener f26445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26446c;

        public a(List list, NativeListener.NativeAdListener nativeAdListener, int i7) {
            this.f26444a = list;
            this.f26445b = nativeAdListener;
            this.f26446c = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            List list = this.f26444a;
            if (list != null && list.size() > 0) {
                CampaignEx campaignEx = (CampaignEx) this.f26444a.get(0);
                NativeController.this.f26407O = campaignEx.getRequestId();
                NativeController.this.f26417Y = this.f26444a;
            }
            NativeController.this.f26439v = true;
            this.f26445b.onAdLoaded(this.f26444a, this.f26446c);
            com.mbridge.msdk.mbnative.report.a.a(NativeController.this.f26427h, (List<Campaign>) this.f26444a, NativeController.this.f26428i);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbnative.listener.a f26448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f26450c;

        public b(com.mbridge.msdk.mbnative.listener.a aVar, CampaignEx campaignEx, String str) {
            this.f26448a = aVar;
            this.f26449b = campaignEx;
            this.f26450c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26448a.a(this.f26449b, this.f26450c);
        }
    }

    public class c implements com.mbridge.msdk.foundation.same.image.c {
        public c() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
        }
    }

    public class d extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f26453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f26454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f26455c;

        public d(long j, o oVar, List list) {
            this.f26453a = j;
            this.f26454b = oVar;
            this.f26455c = list;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            boolean z3;
            if (System.currentTimeMillis() - this.f26453a >= 60000) {
                this.f26454b.a();
                NativeController.this.c();
                return;
            }
            int iS = l0.s(NativeController.this.f26427h);
            int iQ = NativeController.this.h().q();
            if (iS != 9 && iQ == 2) {
                this.f26454b.a();
                NativeController.this.c();
                return;
            }
            if (iQ == 3) {
                this.f26454b.a();
                NativeController.this.c();
                return;
            }
            loop0: while (true) {
                z3 = false;
                for (Campaign campaign : this.f26455c) {
                    String id = campaign.getId();
                    if (campaign instanceof CampaignEx) {
                        StringBuilder sbB = AbstractC4428f.b(id);
                        CampaignEx campaignEx = (CampaignEx) campaign;
                        sbB.append(campaignEx.getVideoUrlEncode());
                        sbB.append(campaignEx.getBidToken());
                        id = sbB.toString();
                    }
                    com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(NativeController.this.f26428i, id);
                    if (aVarA == null || !com.mbridge.msdk.videocommon.download.l.a(aVarA, NativeController.this.h().C())) {
                        break;
                    } else {
                        z3 = true;
                    }
                }
            }
            if (z3) {
                this.f26454b.a();
                NativeController.this.c();
            }
        }
    }

    public class e implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageView f26457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f26458b;

        public e(ImageView imageView, View view) {
            this.f26457a = imageView;
            this.f26458b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.f26457a != null) {
                this.f26457a.setLayoutParams(new FrameLayout.LayoutParams(this.f26458b.getWidth(), this.f26458b.getHeight()));
            }
        }
    }

    public class f extends com.mbridge.msdk.widget.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26460b;

        public f(CampaignEx campaignEx) {
            this.f26460b = campaignEx;
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            NativeController.this.b(view.getContext(), this.f26460b);
        }
    }

    public class g extends com.mbridge.msdk.widget.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26462b;

        public g(CampaignEx campaignEx) {
            this.f26462b = campaignEx;
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            NativeController.this.b(view.getContext(), this.f26462b);
        }
    }

    public class h implements com.mbridge.msdk.widget.dialog.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26464a;

        public h(CampaignEx campaignEx) {
            this.f26464a = campaignEx;
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void a() {
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void b() {
            NativeController.this.f26433p.a(this.f26464a, NativeController.this.f26425f);
            NativeController.this.b(this.f26464a);
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void c() {
        }
    }

    public class i extends com.mbridge.msdk.widget.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26466b;

        public i(CampaignEx campaignEx) {
            this.f26466b = campaignEx;
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            NativeController.this.b(view.getContext(), this.f26466b);
        }
    }

    public class j implements a.InterfaceC0221a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f26468a;

        public j(s sVar) {
            this.f26468a = sVar;
        }

        @Override // com.mbridge.msdk.foundation.same.task.a.InterfaceC0221a
        public void a(a.b bVar) {
            if (bVar != a.b.FINISH || NativeController.this.f26399F == null || NativeController.this.f26399F.size() <= 0 || !NativeController.this.f26399F.contains(this.f26468a)) {
                return;
            }
            NativeController.this.f26399F.remove(this.f26468a);
        }
    }

    public class k implements c.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26470a;

        public k(CampaignEx campaignEx) {
            this.f26470a = campaignEx;
        }

        @Override // com.mbridge.msdk.mbnative.controller.c.d
        public void a(ArrayList<View> arrayList, ArrayList<View> arrayList2) {
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            com.mbridge.msdk.mbnative.report.b.a(this.f26470a, NativeController.this.f26427h, NativeController.this.f26428i, NativeController.this.f26425f);
        }
    }

    public class l implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f26472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbnative.listener.a f26474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f26475d;

        public l(List list, int i7, com.mbridge.msdk.mbnative.listener.a aVar, List list2) {
            this.f26472a = list;
            this.f26473b = i7;
            this.f26474c = aVar;
            this.f26475d = list2;
        }

        @Override // com.mbridge.msdk.mbnative.controller.NativeController.o
        public void a() {
            List listA = NativeController.this.a((List<Campaign>) this.f26472a, true);
            if (listA == null || listA.size() <= 0) {
                NativeController.this.a(this.f26474c, "has no ads", (CampaignEx) this.f26475d.get(0));
            } else {
                NativeController.this.a((List<Campaign>) listA, this.f26473b, this.f26474c);
            }
        }
    }

    public class m implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f26477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbnative.listener.a f26479c;

        public m(List list, int i7, com.mbridge.msdk.mbnative.listener.a aVar) {
            this.f26477a = list;
            this.f26478b = i7;
            this.f26479c = aVar;
        }

        @Override // com.mbridge.msdk.mbnative.controller.NativeController.o
        public void a() {
            List listA = NativeController.this.a((List<Campaign>) this.f26477a, false);
            if (listA == null || listA.size() <= 0) {
                NativeController.this.a(this.f26479c, "has no ads", (CampaignEx) null);
            } else {
                NativeController.this.a((List<Campaign>) listA, this.f26478b, this.f26479c);
            }
        }
    }

    public class n extends com.mbridge.msdk.mbnative.service.net.b implements com.mbridge.msdk.foundation.same.task.d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Runnable f26482d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f26481c = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f26483e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<String> f26484f = null;

        public class a extends c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignEx f26486a;

            public a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
                this.f26486a = campaignEx;
            }

            @Override // com.mbridge.msdk.foundation.same.c.a
            public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
                com.mbridge.msdk.mbnative.report.a.a(str, cVar, this.f26486a, NativeController.this.f26427h, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
            }
        }

        public n() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.d
        public void a(boolean z3) {
            this.f26481c = z3;
        }

        public void b(boolean z3) {
            this.f26483e = z3;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<com.mbridge.msdk.tracker.network.g> list, CampaignUnit campaignUnit) {
            Integer num;
            boolean z3 = true;
            NativeController.this.f26413U = true;
            com.mbridge.msdk.foundation.db.j jVarA = com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(NativeController.this.f26427h));
            jVarA.a();
            Runnable runnable = this.f26482d;
            if (runnable != null) {
                NativeController.this.f26507a.removeCallbacks(runnable);
            }
            if (com.mbridge.msdk.util.b.a()) {
                NativeController.this.a(campaignUnit);
            }
            if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
                this.unitId = "0_" + this.unitId;
                com.mbridge.msdk.mbnative.controller.d.b(NativeController.this.f26436s, this.unitId);
                NativeController.this.f26437t = 0;
                return;
            }
            NativeController.this.f26432o = campaignUnit.getSessionId();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i7 = 2;
            if (NativeController.this.f26411S <= 0) {
                if (NativeController.this.f26411S == -3) {
                    NativeController.this.f26411S = campaignUnit.getAds().size();
                } else {
                    NativeController nativeController = NativeController.this;
                    nativeController.f26411S = nativeController.f26435r;
                }
                if (NativeController.this.f26414V != 0 && campaignUnit.getTemplate() == 2) {
                    NativeController nativeController2 = NativeController.this;
                    nativeController2.f26411S = nativeController2.f26414V;
                }
                if (NativeController.this.f26415W != 0 && campaignUnit.getTemplate() == 3) {
                    NativeController nativeController3 = NativeController.this;
                    nativeController3.f26411S = nativeController3.f26415W;
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("adtp", 42);
            if (TextUtils.isEmpty(b())) {
                eVar.a(CampaignEx.JSON_KEY_HB, 0);
            } else {
                eVar.a(CampaignEx.JSON_KEY_HB, 1);
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, b(), eVar, campaignUnit.getAds().get(0), this.unitId);
            int i9 = 0;
            while (i9 < campaignUnit.getAds().size()) {
                CampaignEx campaignEx = campaignUnit.getAds().get(i9);
                campaignEx.setLocalRequestId(cVarA.o());
                campaignEx.setCampaignUnitId(this.unitId);
                if (!TextUtils.isEmpty(NativeController.this.f26406N)) {
                    campaignEx.setBidToken(NativeController.this.f26406N);
                    campaignEx.setIsBidCampaign(z3);
                }
                if (NativeController.f26393e0) {
                    campaignEx.loadIconUrlAsyncWithBlock(null);
                    campaignEx.loadImageUrlAsyncWithBlock(null);
                }
                boolean zC = u0.c(NativeController.this.f26427h, campaignEx.getPackageName());
                NativeController nativeController4 = NativeController.this;
                nativeController4.a(nativeController4.f26427h, campaignEx);
                if (i9 < NativeController.this.f26435r && campaignEx.getOfferType() != 99) {
                    if (u0.c(campaignEx)) {
                        campaignEx.setRtinsType(zC ? 1 : i7);
                    }
                    if (com.mbridge.msdk.foundation.same.c.b(NativeController.this.f26427h, campaignEx)) {
                        arrayList.add(campaignEx);
                        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                            arrayList3.add(campaignEx);
                        }
                    } else {
                        u0.a(this.unitId, campaignEx, com.mbridge.msdk.foundation.same.a.f25496x);
                        NativeController.this.f26418Z = "APP ALREADY INSTALLED";
                    }
                    a(campaignEx, null, null);
                }
                if (i9 < NativeController.this.f26411S && campaignEx.getOfferType() != 99) {
                    if (u0.c(campaignEx)) {
                        campaignEx.setRtinsType(zC ? 1 : 2);
                    }
                    if (!zC || u0.c(campaignEx)) {
                        arrayList2.add(campaignEx);
                    }
                }
                if (!jVarA.a(campaignEx.getId())) {
                    com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                    gVar.a(campaignEx.getId());
                    gVar.b(campaignEx.getFca());
                    gVar.c(campaignEx.getFcb());
                    gVar.a(0);
                    gVar.d(0);
                    gVar.a(System.currentTimeMillis());
                    jVarA.b(gVar);
                }
                com.mbridge.msdk.click.c.a(NativeController.this.f26427h, campaignEx.getMaitve(), campaignEx.getMaitve_src());
                i9++;
                z3 = true;
                i7 = 2;
            }
            NativeController.this.d(arrayList3);
            int type = campaignUnit.getAds().get(0) != null ? campaignUnit.getAds().get(0).getType() : 1;
            com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA = com.mbridge.msdk.mbnative.cache.c.a(type);
            if (bVarA != null) {
                bVarA.a(this.unitId, arrayList2, NativeController.this.f26406N);
            }
            if (arrayList.size() == 0) {
                if (NativeController.this.f26418Z.contains("INSTALLED")) {
                    NativeController.this.a("APP ALREADY INSTALLED", a(), b(), campaignUnit.getAds().get(0));
                    new com.mbridge.msdk.foundation.error.b(880021, "APP ALREADY INSTALLED");
                    return;
                } else {
                    NativeController.this.a("v3 response error", a(), b(), campaignUnit.getAds().get(0));
                    new com.mbridge.msdk.foundation.error.b(880003);
                    return;
                }
            }
            NativeController nativeController5 = NativeController.this;
            nativeController5.c((List<Campaign>) nativeController5.a(type, (List<Campaign>) nativeController5.a(arrayList)));
            if (com.mbridge.msdk.mbnative.controller.d.g().containsKey(this.unitId) && Boolean.TRUE.equals(com.mbridge.msdk.mbnative.controller.d.g().get(this.unitId))) {
                com.mbridge.msdk.mbnative.controller.d.a(NativeController.this.f26436s, this.unitId);
                return;
            }
            int iIntValue = (!com.mbridge.msdk.mbnative.controller.d.d().containsKey(this.unitId) || (num = com.mbridge.msdk.mbnative.controller.d.d().get(this.unitId)) == null) ? 1 : num.intValue();
            int i10 = NativeController.this.f26437t + NativeController.this.f26435r;
            NativeController.this.f26437t = i10 <= iIntValue ? i10 : 0;
        }

        public void b(List<String> list) {
            this.f26484f = list;
        }

        private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            try {
                com.mbridge.msdk.foundation.same.c.a(campaignEx, NativeController.this.f26427h, cVar, new a(campaignEx, aVar));
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(int i7, String str) {
            NativeController.this.f26413U = true;
            if (this.f26481c) {
                if (NativeController.this.f26439v || !this.f26483e) {
                    return;
                }
                NativeController.this.a(str, a(), b(), (CampaignEx) null);
                return;
            }
            if (i7 == -1) {
                com.mbridge.msdk.mbnative.controller.d.b(NativeController.this.f26436s, this.unitId);
                NativeController.this.f26437t = 0;
            }
            Runnable runnable = this.f26482d;
            if (runnable != null) {
                NativeController.this.f26507a.removeCallbacks(runnable);
            }
            if (NativeController.this.f26439v) {
                return;
            }
            if (a() == 1 || this.f26483e) {
                NativeController.this.a(str, a(), b(), (CampaignEx) null);
            }
        }

        public void a(Runnable runnable) {
            this.f26482d = runnable;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<Frame> list) {
            if (this.f26481c) {
                return;
            }
            Runnable runnable = this.f26482d;
            if (runnable != null) {
                NativeController.this.f26507a.removeCallbacks(runnable);
            }
            if (list == null || list.size() == 0) {
                if (NativeController.this.f26425f != null) {
                    NativeController.this.f26439v = true;
                    NativeController.this.f26425f.onAdLoadError("frame is empty");
                    return;
                }
                return;
            }
            Iterator<Frame> it = list.iterator();
            while (it.hasNext()) {
                List<CampaignEx> campaigns = it.next().getCampaigns();
                if (campaigns == null || campaigns.size() == 0) {
                    if (NativeController.this.f26425f != null) {
                        NativeController.this.f26439v = true;
                        NativeController.this.f26425f.onAdLoadError("ads in frame is empty");
                        return;
                    }
                    return;
                }
                for (CampaignEx campaignEx : campaigns) {
                    if (NativeController.f26393e0) {
                        campaignEx.loadImageUrlAsyncWithBlock(null);
                        campaignEx.loadIconUrlAsyncWithBlock(null);
                    }
                }
            }
            if (NativeController.this.f26425f != null) {
                NativeController.this.f26425f.onAdFramesLoaded(list);
            }
        }
    }

    public interface o {
        void a();
    }

    public class p implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.task.d f26489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26490c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f26491d;

        public p(int i7, com.mbridge.msdk.foundation.same.task.d dVar, int i9, String str) {
            this.f26488a = i7;
            this.f26489b = dVar;
            this.f26490c = i9;
            this.f26491d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26489b.a(true);
            int i7 = this.f26488a;
            if (i7 == 1) {
                NativeController.this.f26413U = true;
                NativeController.this.a("REQUEST_TIMEOUT", this.f26490c, this.f26491d, (CampaignEx) null);
            } else {
                if (i7 != 2) {
                    return;
                }
                if (!NativeController.this.f26439v || this.f26490c == 1) {
                    NativeController.this.a("REQUEST_TIMEOUT", this.f26490c, this.f26491d, (CampaignEx) null);
                }
            }
        }
    }

    public static class q implements H5DownLoadManager.IH5SourceDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f26493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CampaignEx f26494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f26495c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26496d;

        public q(String str, CampaignEx campaignEx, boolean z3) {
            this.f26496d = true;
            this.f26493a = str;
            this.f26494b = campaignEx;
            this.f26496d = z3;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            try {
                if (this.f26496d) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f26495c;
                    com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("2000043", 3, jCurrentTimeMillis + "", str, this.f26494b.getId(), this.f26493a, str2, "2");
                    nVar.n(this.f26494b.getRequestId());
                    nVar.k(this.f26494b.getCurrentLocalRid());
                    nVar.o(this.f26494b.getRequestIdNotice());
                    CampaignEx campaignEx = this.f26494b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        nVar.b(this.f26494b.getId());
                    }
                    CampaignEx campaignEx2 = this.f26494b;
                    if (campaignEx2 != null) {
                        nVar.a(campaignEx2.getAdSpaceT());
                    }
                    nVar.a("1");
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, this.f26493a, this.f26494b);
                }
            } catch (Exception e2) {
                p0.b(NativeController.f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            }
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z3) {
            try {
                if (this.f26496d) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f26495c;
                    com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("2000043", 1, jCurrentTimeMillis + "", str, this.f26494b.getId(), this.f26493a, "", "2");
                    CampaignEx campaignEx = this.f26494b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        nVar.b(this.f26494b.getId());
                    }
                    CampaignEx campaignEx2 = this.f26494b;
                    if (campaignEx2 != null) {
                        nVar.n(campaignEx2.getRequestId());
                        nVar.o(this.f26494b.getRequestIdNotice());
                        nVar.k(this.f26494b.getCurrentLocalRid());
                        nVar.a(this.f26494b.getAdSpaceT());
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        nVar.q(str2);
                    }
                    nVar.a("1");
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, this.f26493a, this.f26494b);
                }
            } catch (Exception e2) {
                p0.b(NativeController.f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            }
        }
    }

    public static class r extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<NativeController> f26497a;

        public r(NativeController nativeController) {
            this.f26497a = new WeakReference<>(nativeController);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<NativeController> weakReference;
            NativeController nativeController;
            super.handleMessage(message);
            try {
                if (message.what == 0 && (weakReference = this.f26497a) != null && (nativeController = weakReference.get()) != null) {
                    nativeController.f26431n.a(message.arg1, (String) message.obj);
                }
                if (message.what == 1) {
                    WeakReference<NativeController> weakReference2 = this.f26497a;
                    NativeController nativeController2 = (weakReference2 == null || weakReference2.get() == null) ? null : this.f26497a.get();
                    if (nativeController2 != null) {
                        nativeController2.f26440w = true;
                        List<Campaign> listA = nativeController2.a(nativeController2.f26428i, nativeController2.f26435r, nativeController2.f26406N);
                        if (nativeController2.f26439v) {
                            return;
                        }
                        nativeController2.c(listA);
                    }
                }
            } catch (Exception e2) {
                p0.b(NativeController.f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            }
        }
    }

    public static class s extends com.mbridge.msdk.foundation.same.task.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CampaignEx f26498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference<View> f26499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference<List<View>> f26500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private WeakReference<NativeController> f26501d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private WeakReference<AbstractC4530b> f26502e;

        public s(CampaignEx campaignEx, View view, List<View> list, NativeController nativeController, AbstractC4530b abstractC4530b) {
            this.f26498a = campaignEx;
            this.f26499b = new WeakReference<>(view);
            this.f26500c = new WeakReference<>(list);
            this.f26501d = new WeakReference<>(nativeController);
            this.f26502e = new WeakReference<>(abstractC4530b);
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void pauseTask(boolean z3) {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void runTask() {
            WeakReference<View> weakReference;
            try {
                if (this.f26501d == null || (weakReference = this.f26499b) == null || this.f26500c == null) {
                    return;
                }
                View view = weakReference.get();
                List<View> list = this.f26500c.get();
                NativeController nativeController = this.f26501d.get();
                WeakReference<AbstractC4530b> weakReference2 = this.f26502e;
                AbstractC4530b abstractC4530b = weakReference2 != null ? weakReference2.get() : null;
                if (view == null || nativeController == null) {
                    return;
                }
                nativeController.a(this.f26498a, view, list, abstractC4530b);
            } catch (Exception e2) {
                p0.b(NativeController.f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            }
        }
    }

    public static final class t implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f26503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CampaignEx f26504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f26505c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26506d;

        public t(String str, CampaignEx campaignEx, boolean z3) {
            this.f26506d = true;
            this.f26503a = str;
            this.f26504b = campaignEx;
            this.f26506d = z3;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            try {
                if (this.f26506d) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f26505c;
                    com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("2000043", 3, jCurrentTimeMillis + "", str2, this.f26504b.getId(), this.f26503a, str, "1");
                    CampaignEx campaignEx = this.f26504b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        nVar.b(this.f26504b.getId());
                    }
                    CampaignEx campaignEx2 = this.f26504b;
                    if (campaignEx2 != null) {
                        nVar.n(campaignEx2.getRequestId());
                        nVar.k(this.f26504b.getCurrentLocalRid());
                        nVar.o(this.f26504b.getRequestIdNotice());
                        nVar.a(this.f26504b.getAdSpaceT());
                    }
                    nVar.a("2");
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, this.f26503a, this.f26504b);
                }
            } catch (Exception e2) {
                p0.b(NativeController.f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            }
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z3) {
            try {
                if (this.f26506d) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f26505c;
                    com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("2000043", 1, jCurrentTimeMillis + "", str, this.f26504b.getId(), this.f26503a, "", "1");
                    CampaignEx campaignEx = this.f26504b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        nVar.b(this.f26504b.getId());
                    }
                    CampaignEx campaignEx2 = this.f26504b;
                    if (campaignEx2 != null) {
                        nVar.n(campaignEx2.getRequestId());
                        nVar.k(this.f26504b.getCurrentLocalRid());
                        nVar.o(this.f26504b.getRequestIdNotice());
                        nVar.a(this.f26504b.getAdSpaceT());
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        nVar.q(str2);
                    }
                    nVar.a("2");
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, this.f26503a, this.f26504b);
                }
            } catch (Exception e2) {
                p0.b(NativeController.f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            }
        }
    }

    public NativeController(com.mbridge.msdk.mbnative.listener.a aVar, NativeListener.NativeTrackingListener nativeTrackingListener, Map<String, Object> map, Context context) {
        int iIntValue;
        Object obj;
        this.f26434q = 1;
        this.f26435r = 1;
        this.f26436s = -1;
        this.f26437t = 0;
        this.f26439v = false;
        this.f26440w = false;
        this.f26441x = false;
        this.f26442y = 0;
        this.f26443z = 0;
        this.f26394A = 0;
        this.f26395B = 0;
        this.f26399F = new CopyOnWriteArrayList<>();
        this.f26400G = new Hashtable<>();
        this.H = 1;
        this.f26401I = 2;
        this.f26406N = "";
        this.f26407O = "";
        this.f26418Z = "";
        this.f26427h = context;
        this.f26423d = map;
        this.f26424e = new com.mbridge.msdk.setting.j();
        this.f26425f = aVar;
        this.f26426g = nativeTrackingListener;
        this.f26397D = new ArrayList();
        this.f26398E = new ArrayList();
        String str = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
        this.f26428i = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!map.containsKey(MBridgeConstans.PLACEMENT_ID) || map.get(MBridgeConstans.PLACEMENT_ID) == null) {
            this.j = "";
        } else {
            this.j = (String) map.get(MBridgeConstans.PLACEMENT_ID);
        }
        if (map.containsKey(MBridgeConstans.PREIMAGE) && (obj = map.get(MBridgeConstans.PREIMAGE)) != null) {
            f26393e0 = ((Boolean) obj).booleanValue();
        }
        this.k = new LinkedList();
        this.f26429l = new LinkedList();
        this.f26396C = new com.mbridge.msdk.foundation.same.task.b(this.f26427h);
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.f26507a = new r(this);
        if (map.containsKey(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY)) {
            this.f26438u = (String) map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY);
        }
        try {
            boolean zEquals = com.mbridge.msdk.mbnative.controller.d.g().containsKey(this.f26428i) ? Boolean.TRUE.equals(com.mbridge.msdk.mbnative.controller.d.g().get(this.f26428i)) : false;
            Object obj2 = map.get("ad_num");
            Object obj3 = map.get(MBridgeConstans.PROPERTIES_AD_FRAME_NUM);
            if (!zEquals) {
                if (map.containsKey("ad_num") && obj2 != null) {
                    try {
                        iIntValue = ((Integer) obj2).intValue();
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            p0.b(f26391c0, e2.getMessage());
                        }
                        iIntValue = 1;
                    }
                    iIntValue = iIntValue < 1 ? 1 : iIntValue;
                    iIntValue = iIntValue > 10 ? 10 : iIntValue;
                    this.f26435r = iIntValue;
                    this.f26434q = iIntValue;
                }
                if (map.containsKey(MBridgeConstans.PROPERTIES_AD_FRAME_NUM) && obj3 != null) {
                    try {
                        this.f26394A = ((Integer) obj3).intValue();
                    } catch (Exception e10) {
                        if (MBridgeConstans.DEBUG) {
                            p0.b(f26391c0, e10.getMessage());
                        }
                    }
                }
            } else if (com.mbridge.msdk.mbnative.controller.d.c().containsKey(this.f26428i)) {
                Integer num = com.mbridge.msdk.mbnative.controller.d.c().get(this.f26428i);
                if (num != null) {
                    this.f26435r = num.intValue();
                }
                if (map.containsKey("ad_num") && obj2 != null) {
                    int iIntValue2 = ((Integer) obj2).intValue();
                    this.f26442y = iIntValue2;
                    this.f26434q = iIntValue2;
                }
                if (map.containsKey(MBridgeConstans.PROPERTIES_AD_FRAME_NUM) && obj3 != null) {
                    int iIntValue3 = ((Integer) obj3).intValue();
                    this.f26443z = iIntValue3;
                    this.f26394A = iIntValue3;
                }
            }
        } catch (Exception e11) {
            p0.b(f26391c0, com.mbridge.msdk.mbnative.common.a.a(e11));
        }
        this.f26431n = new com.mbridge.msdk.foundation.same.report.h(this.f26427h);
        this.f26433p = new com.mbridge.msdk.click.a(this.f26427h, this.f26428i);
        try {
            int i7 = MBMediaView.f26840p0;
            this.f26404L = true;
            Map<String, Object> map2 = this.f26423d;
            if (map2 != null && (map2.containsKey(MBridgeConstans.NATIVE_VIDEO_WIDTH) || this.f26423d.containsKey(MBridgeConstans.NATIVE_VIDEO_HEIGHT) || map.containsKey(MBridgeConstans.NATIVE_VIDEO_SUPPORT))) {
                this.f26403K = true;
            }
            com.mbridge.msdk.mbnative.controller.e.a(this.f26427h, this.f26428i);
            n0.a();
            if (TextUtils.isEmpty(this.f26428i)) {
                return;
            }
            com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(this.f26427h)).a();
            int iA = a(map.containsKey(MBridgeConstans.NATIVE_INFO) ? (String) map.get(MBridgeConstans.NATIVE_INFO) : null);
            List<Campaign> listA = a(this.f26428i, iA <= 0 ? this.f26434q : iA);
            if (listA != null) {
                ArrayList arrayList = new ArrayList();
                for (int i9 = 0; i9 < listA.size(); i9++) {
                    CampaignEx campaignEx = (CampaignEx) listA.get(i9);
                    if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                        arrayList.add(campaignEx);
                    }
                }
                if (arrayList.size() > 0) {
                    Object objInvoke = com.mbridge.msdk.videocommon.download.b.class.getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                    com.mbridge.msdk.videocommon.download.b.class.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class).invoke(objInvoke, context, this.f26428i, new CopyOnWriteArrayList(arrayList), 1, null);
                    com.mbridge.msdk.videocommon.download.b.class.getMethod("load", String.class).invoke(objInvoke, this.f26428i);
                }
            }
        } catch (Throwable unused) {
            p0.b(f26391c0, "please import the nativex aar");
        }
    }

    private List<Campaign> e(List<Campaign> list) {
        if (list != null) {
            CampaignEx campaignEx = null;
            for (int size = list.size() - 1; size >= 0; size--) {
                try {
                    campaignEx = (CampaignEx) list.get(size);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (campaignEx != null && TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                    Campaign campaignRemove = list.remove(size);
                    com.mbridge.msdk.mbnative.cache.c.a(campaignEx.getType()).a(this.f26428i, campaignRemove, this.f26406N);
                    p0.a(f26391c0, "remove no videoURL ads:" + campaignRemove);
                }
            }
        }
        return list;
    }

    private void f() {
        try {
            if (this.f26430m == null) {
                return;
            }
            JSONArray jSONArray = new JSONArray(this.f26430m);
            if (jSONArray.length() > 0) {
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i7);
                    int iOptInt = jSONObject.optInt("id", 0);
                    if (2 == iOptInt) {
                        this.f26414V = jSONObject.optInt("ad_num");
                        if (this.f26412T > 0) {
                            jSONObject.remove("ad_num");
                            jSONObject.put("ad_num", this.f26412T);
                        }
                    } else if (3 == iOptInt) {
                        this.f26415W = jSONObject.optInt("ad_num");
                        if (this.f26412T > 0) {
                            jSONObject.remove("ad_num");
                            jSONObject.put("ad_num", this.f26412T);
                        }
                    }
                }
            }
            this.H = Math.max(this.f26414V, this.f26415W);
            this.f26430m = jSONArray.toString();
        } catch (JSONException e2) {
            p0.b(f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.mbridge.msdk.setting.l h() {
        com.mbridge.msdk.setting.l lVarE = com.mbridge.msdk.setting.h.b().e("", this.f26428i);
        this.f26409Q = lVarE;
        if (lVarE == null) {
            this.f26409Q = com.mbridge.msdk.setting.l.i(this.f26428i);
        }
        return this.f26409Q;
    }

    public String g() {
        return this.f26407O;
    }

    public void i() {
        com.mbridge.msdk.foundation.same.task.a next;
        com.mbridge.msdk.foundation.same.task.b bVar = this.f26396C;
        if (bVar != null) {
            bVar.a();
            this.f26396C = null;
        }
        Hashtable<String, AbstractC4530b> hashtable = this.f26400G;
        if (hashtable != null) {
            for (AbstractC4530b abstractC4530b : hashtable.values()) {
                if (abstractC4530b != null) {
                    abstractC4530b.c();
                }
            }
            this.f26400G.clear();
        }
        Handler handler = this.f26507a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f26426g = null;
        this.f26433p.c();
        try {
            Context context = this.f26427h;
            if (context != null) {
                com.mbridge.msdk.foundation.same.image.b.a(context).b();
            }
            List<com.mbridge.msdk.mbnative.controller.c> list = this.f26397D;
            if (list != null && list.size() > 0) {
                Iterator<com.mbridge.msdk.mbnative.controller.c> it = this.f26397D.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
                this.f26397D.clear();
                this.f26397D = null;
            }
            List<c.d> list2 = this.f26398E;
            if (list2 != null && list2.size() > 0) {
                for (c.d dVar : this.f26398E) {
                }
                this.f26398E.clear();
                this.f26398E = null;
            }
            CopyOnWriteArrayList<com.mbridge.msdk.foundation.same.task.a> copyOnWriteArrayList = this.f26399F;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return;
            }
            Iterator<com.mbridge.msdk.foundation.same.task.a> it2 = this.f26399F.iterator();
            if (it2.hasNext() && (next = it2.next()) != null) {
                next.cancel();
                this.f26507a.removeCallbacks(next);
            }
            this.f26399F.clear();
        } catch (Exception unused) {
        }
    }

    public void j() {
        List<Integer> list = this.f26420b;
        if (list != null && list.size() > 0) {
            Queue<Integer> queue = this.k;
            if (queue != null && queue.size() > 0) {
                this.k.clear();
            }
            for (Integer num : this.f26420b) {
                Queue<Integer> queue2 = this.k;
                if (queue2 != null) {
                    queue2.add(num);
                }
            }
        }
        List<Integer> list2 = this.f26422c;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        Queue<Long> queue3 = this.f26429l;
        if (queue3 != null && queue3.size() > 0) {
            this.f26429l.clear();
        }
        for (Integer num2 : this.f26422c) {
            Queue<Long> queue4 = this.f26429l;
            if (queue4 != null) {
                queue4.add(Long.valueOf(num2.intValue() * 1000));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    try {
                        int i7 = MBMediaView.f26840p0;
                        Object objInvoke = com.mbridge.msdk.videocommon.download.b.class.getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                        if (objInvoke != null) {
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class).invoke(objInvoke, this.f26427h, this.f26428i, new CopyOnWriteArrayList(list), 1, null);
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("load", String.class).invoke(objInvoke, this.f26428i);
                        }
                        Iterator<CampaignEx> it = list.iterator();
                        while (it.hasNext()) {
                            CampaignEx next = it.next();
                            if (next != null && !TextUtils.isEmpty(next.getImageUrl())) {
                                com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(next.getImageUrl(), new c());
                            }
                            String str = "";
                            if (next != null) {
                                try {
                                    str = next.getendcard_url();
                                } catch (Exception unused) {
                                }
                            }
                            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            cVar.a(next);
                            if (!TextUtils.isEmpty(str)) {
                                cVar.f((next == null || next.getAabEntity() == null) ? 0 : next.getAabEntity().h3c);
                                if (str.contains(".zip") && str.contains(ResourceManager.KEY_MD5FILENAME)) {
                                    H5DownLoadManager.getInstance().downloadH5Res(cVar, str, new t(this.f26428i, next, TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(str))));
                                } else {
                                    H5DownLoadManager.getInstance().downloadH5Res(cVar, str, new q(this.f26428i, next, TextUtils.isEmpty(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str))));
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                        p0.b(f26391c0, "please import the videocommon and nativex aar");
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(List<Campaign> list) {
        if ((!TextUtils.isEmpty(this.f26406N) && list != null && list.size() == 0) || list == null || list.size() <= 0) {
            return false;
        }
        com.mbridge.msdk.mbnative.listener.a aVar = this.f26425f;
        if (aVar == null) {
            return true;
        }
        CampaignEx campaignEx = (CampaignEx) list.get(0);
        if (campaignEx != null && campaignEx.isActiveOm()) {
            AbstractC4530b abstractC4530bA = a(campaignEx);
            this.f26419a0 = abstractC4530bA;
            if (abstractC4530bA != null) {
                abstractC4530bA.f();
                C4529a c4529aA = C4529a.a(this.f26419a0);
                this.f26421b0 = c4529aA;
                c4529aA.c();
            }
        }
        int template = campaignEx != null ? campaignEx.getTemplate() : 2;
        com.mbridge.msdk.foundation.db.j jVarA = com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(this.f26427h));
        jVarA.a();
        for (int i7 = 0; i7 < list.size(); i7++) {
            CampaignEx campaignEx2 = (CampaignEx) list.get(i7);
            if (!jVarA.a(campaignEx2.getId())) {
                com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                gVar.a(campaignEx2.getId());
                gVar.b(campaignEx2.getFca());
                gVar.c(campaignEx2.getFcb());
                gVar.a(0);
                gVar.d(0);
                gVar.a(System.currentTimeMillis());
                jVarA.b(gVar);
            }
        }
        if (this.f26404L && this.f26403K) {
            if (h().m() == 3) {
                List<Campaign> listE = e(list);
                if (list.size() > 0) {
                    a(list, new l(listE, template, aVar, list));
                    return true;
                }
                a(aVar, "has no ads", (CampaignEx) null);
                return true;
            }
            List<Campaign> listB = b(list);
            if (listB != null && listB.size() > 0) {
                a(listB, new m(list, template, aVar));
                return true;
            }
            a(list, template, aVar);
            return true;
        }
        if (list.size() > 0) {
            Iterator<Campaign> it = list.iterator();
            while (it.hasNext()) {
                it.next().setVideoLength(0);
            }
            a(list, template, aVar);
            return true;
        }
        a(aVar, "has no ads", (CampaignEx) null);
        return true;
    }

    public static boolean b(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        try {
            if (map.containsKey(MBridgeConstans.APP_ID) && map.containsKey(MBridgeConstans.APP_KEY) && map.containsKey(MBridgeConstans.KEY_WORD)) {
                return map.get(MBridgeConstans.KEY_WORD) != null;
            }
            return false;
        } catch (Exception e2) {
            p0.b(f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            return false;
        }
    }

    public void b(int i7, String str) {
        com.mbridge.msdk.mbnative.listener.a aVar;
        Long lPoll;
        Queue<Integer> queue = this.k;
        if (queue != null && queue.size() > 0) {
            Integer numPoll = this.k.poll();
            int iIntValue = numPoll != null ? numPoll.intValue() : 1;
            this.f26410R = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.f26429l;
            if (queue2 != null && queue2.size() > 0 && (lPoll = this.f26429l.poll()) != null) {
                this.f26410R = lPoll.longValue();
            }
            b(iIntValue, this.f26410R, i7, str);
            return;
        }
        if (this.f26439v || (aVar = this.f26425f) == null) {
            return;
        }
        this.f26439v = true;
        aVar.onAdLoadError("no ad source");
    }

    public String e() {
        ArrayList arrayList = new ArrayList();
        List<Campaign> list = this.f26417Y;
        if (list != null) {
            for (Campaign campaign : list) {
                CampaignEx campaignEx = new CampaignEx();
                campaignEx.setCreativeId(campaign.getCreativeId());
                arrayList.add(campaignEx);
            }
        }
        return com.mbridge.msdk.foundation.same.c.b(arrayList);
    }

    public static List<String> a(Map<String, Object> map) {
        Exception e2;
        ArrayList arrayList = null;
        try {
            if (!(map.get(MBridgeConstans.KEY_WORD) instanceof String)) {
                return null;
            }
            String str = (String) map.get(MBridgeConstans.KEY_WORD);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("p");
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList2.add(strOptString);
                        }
                    }
                } catch (Exception e10) {
                    e2 = e10;
                    arrayList = arrayList2;
                }
            }
            return arrayList2;
        } catch (Exception e11) {
            e2 = e11;
        }
        p0.b(f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
        return arrayList;
    }

    public void b(int i7, long j9, int i9, String str) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        if (i9 == 0 && (bVarA = com.mbridge.msdk.mbnative.cache.c.a(i7)) != null) {
            if ((i7 == 1 || i7 == 2) && this.f26423d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                this.f26435r = this.H;
            } else {
                this.f26435r = this.f26434q;
            }
            if (c(a(i7, a(bVarA.a(this.f26428i, this.f26435r))))) {
                return;
            }
        }
        if (i7 == 1) {
            a(j9, i9, true, this.f26428i, str);
        } else if (i7 != 2) {
            a(i7, j9, i9, str);
        } else {
            a(2, j9, i9, str);
        }
    }

    public List<Campaign> a(String str, int i7) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        com.mbridge.msdk.setting.l lVarE = com.mbridge.msdk.setting.h.b().e("", str);
        this.f26409Q = lVarE;
        if (lVarE == null) {
            this.f26409Q = com.mbridge.msdk.setting.l.i(str);
        }
        List<Integer> listB = this.f26409Q.b();
        this.f26420b = listB;
        if (listB == null || listB.size() <= 0 || !this.f26420b.contains(1) || (bVarA = com.mbridge.msdk.mbnative.cache.c.a(1)) == null) {
            return null;
        }
        return bVarA.a(str, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.needShowIDialog() && com.mbridge.msdk.util.b.a()) {
                    h hVar = new h(campaignEx);
                    if (com.mbridge.msdk.click.c.a(campaignEx) && campaignEx.needShowIDialog()) {
                        if (a(this.f26433p, context, campaignEx, this.f26428i, hVar)) {
                            return;
                        }
                        b(campaignEx);
                        this.f26425f.onAdClick(campaignEx);
                        return;
                    }
                }
            } catch (Throwable th) {
                p0.a(f26391c0, th.getMessage());
            }
        }
        this.f26433p.a(campaignEx, this.f26425f);
        b(campaignEx);
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i7);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
        } catch (Exception e2) {
            p0.b(f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
        }
        return 0;
    }

    public void d() {
        n0.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.isReportClick()) {
            return;
        }
        campaignEx.setReportClick(true);
        if (campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().d() == null) {
            return;
        }
        com.mbridge.msdk.click.a.a(this.f26427h, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().d(), false, false);
    }

    public void a(String str, String str2) {
        this.f26424e.a(this.f26427h, str, str2, this.f26428i);
    }

    public void a(int i7, String str) {
        boolean zEquals = false;
        this.f26439v = false;
        this.f26440w = false;
        this.f26441x = false;
        this.f26413U = false;
        this.f26406N = str;
        this.f26425f.a(!TextUtils.isEmpty(str));
        this.f26402J = null;
        Map<String, Long> map = f26392d0;
        if (map != null && map.size() > 0) {
            f26392d0.clear();
        }
        if (com.mbridge.msdk.mbnative.controller.d.g() != null && com.mbridge.msdk.mbnative.controller.d.g().containsKey(this.f26428i)) {
            zEquals = Boolean.TRUE.equals(com.mbridge.msdk.mbnative.controller.d.g().get(this.f26428i));
        }
        a(zEquals, i7);
    }

    public void b(Campaign campaign, View view) {
        b(campaign, view, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Timer timer = this.f26405M;
        if (timer != null) {
            timer.cancel();
            this.f26405M = null;
        }
    }

    public void b(Campaign campaign, View view, List<View> list) {
        Class<MBMediaView> cls;
        if (view != null && this.f26408P != null) {
            try {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f26408P);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (campaign != null) {
            int type = campaign.getType();
            if (type == 1 || type == 2) {
                try {
                    cls = MBMediaView.class;
                    int i7 = MBMediaView.f26840p0;
                } catch (Throwable unused) {
                    cls = null;
                }
                if (list == null || list.size() <= 0) {
                    if (view != null) {
                        a(view, cls);
                    }
                } else {
                    Iterator<View> it = list.iterator();
                    while (it.hasNext()) {
                        a(it.next(), cls);
                    }
                }
            }
        }
    }

    private List<Campaign> b(List<Campaign> list) {
        ArrayList arrayList = null;
        if (list != null) {
            for (Campaign campaign : list) {
                if (campaign instanceof CampaignEx) {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    if (TextUtils.isEmpty(campaignEx.getImageUrl()) && !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(campaign);
                    }
                }
            }
        }
        return arrayList;
    }

    private void a(boolean z3, int i7) {
        boolean zB;
        if (z3 && i7 == 1 && a(i7)) {
            return;
        }
        String strB = com.mbridge.msdk.foundation.controller.c.m().b();
        String strC = com.mbridge.msdk.foundation.controller.c.m().c();
        if (this.f26423d.containsKey(MBridgeConstans.APP_ID) && this.f26423d.containsKey(MBridgeConstans.APP_KEY) && this.f26423d.containsKey(MBridgeConstans.KEY_WORD)) {
            strB = (String) this.f26423d.get(MBridgeConstans.APP_ID);
            strC = (String) this.f26423d.get(MBridgeConstans.APP_KEY);
        }
        a(strB, strC);
        com.mbridge.msdk.setting.l lVarE = com.mbridge.msdk.setting.h.b().e(strB, this.f26428i);
        this.f26409Q = lVarE;
        if (lVarE == null) {
            this.f26409Q = com.mbridge.msdk.setting.l.i(this.f26428i);
        }
        com.mbridge.msdk.mbnative.controller.d.d().put(this.f26428i, Integer.valueOf(this.f26409Q.y() * this.f26435r));
        this.f26420b = this.f26409Q.b();
        this.f26422c = this.f26409Q.c();
        this.f26412T = this.f26409Q.f();
        this.f26411S = this.f26409Q.e();
        this.f26435r = this.f26434q;
        List<Integer> list = this.f26420b;
        if (list != null && list.size() != 0) {
            try {
                zB = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.m().d());
            } catch (Exception unused) {
                zB = false;
            }
            if (!zB) {
                com.mbridge.msdk.mbnative.listener.a aVar = this.f26425f;
                if (aVar != null) {
                    aVar.onAdLoadError("webview is not available");
                    return;
                }
                return;
            }
            if (this.f26423d.containsKey(MBridgeConstans.NATIVE_INFO) && this.f26430m == null) {
                this.f26430m = (String) this.f26423d.get(MBridgeConstans.NATIVE_INFO);
                f();
            }
            if ((!this.f26420b.contains(1) || this.f26420b.get(0).intValue() == 1) && i7 == 0 && c(a(this.f26428i, this.f26435r, this.f26406N))) {
                return;
            }
            this.f26416X = true;
            if (this.f26420b.contains(1) && i7 == 0 && this.f26420b.get(0).intValue() != 1) {
                int iIntValue = this.f26420b.get(0).intValue();
                com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA = com.mbridge.msdk.mbnative.cache.c.a(iIntValue);
                if (iIntValue == 2 && this.f26423d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                    this.f26435r = this.H;
                } else {
                    this.f26435r = this.f26434q;
                }
                if (bVarA != null && c(a(iIntValue, a(bVarA.a(this.f26428i, this.f26435r))))) {
                    return;
                }
                this.f26416X = false;
                try {
                    a(this.f26422c.get(this.f26420b.indexOf(1)).intValue() * 1000, i7, false, this.f26428i, this.f26406N);
                } catch (Exception unused2) {
                }
            }
            this.f26507a.sendEmptyMessageDelayed(1, this.f26409Q.K() * 1000);
            j();
            b(i7, this.f26406N);
            return;
        }
        com.mbridge.msdk.mbnative.listener.a aVar2 = this.f26425f;
        if (aVar2 != null) {
            this.f26439v = true;
            aVar2.onAdLoadError("do not have sorceList");
        }
    }

    public NativeController() {
        this.f26434q = 1;
        this.f26435r = 1;
        this.f26436s = -1;
        this.f26437t = 0;
        this.f26439v = false;
        this.f26440w = false;
        this.f26441x = false;
        this.f26442y = 0;
        this.f26443z = 0;
        this.f26394A = 0;
        this.f26395B = 0;
        this.f26399F = new CopyOnWriteArrayList<>();
        this.f26400G = new Hashtable<>();
        this.H = 1;
        this.f26401I = 2;
        this.f26406N = "";
        this.f26407O = "";
        this.f26418Z = "";
    }

    public boolean a(int i7) {
        int iMin;
        int iOptInt;
        int iOptInt2;
        com.mbridge.msdk.mbnative.listener.a aVar;
        int i9 = 0;
        if (com.mbridge.msdk.mbnative.controller.d.g().containsKey(this.f26428i) && Boolean.TRUE.equals(com.mbridge.msdk.mbnative.controller.d.g().get(this.f26428i))) {
            Map<String, Map<Long, Object>> mapF = com.mbridge.msdk.mbnative.controller.d.f();
            Map<Long, Object> map = mapF.get(i7 + "_" + this.f26428i);
            Integer num = com.mbridge.msdk.mbnative.controller.d.c().get(this.f26428i);
            com.mbridge.msdk.setting.g gVarH = N.h(com.mbridge.msdk.setting.h.b());
            if (num != null) {
                this.f26435r = num.intValue();
            }
            if (map != null && map.size() > 0) {
                Long next = map.keySet().iterator().next();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (gVarH == null) {
                    gVarH = com.mbridge.msdk.setting.h.b().a();
                }
                if (jCurrentTimeMillis - next.longValue() >= gVarH.Z() * 1000) {
                    mapF.remove(i7 + "_" + this.f26428i);
                } else {
                    if (i7 == 1) {
                        List<Frame> list = (List) map.get(next);
                        if (list == null || list.size() <= 0 || (aVar = this.f26425f) == null) {
                            return false;
                        }
                        if (this.f26394A >= list.size()) {
                            mapF.remove(i7 + "_" + this.f26428i);
                            aVar.onAdFramesLoaded(list);
                            return true;
                        }
                        if (this.f26394A == 0) {
                            return false;
                        }
                        List<Frame> listSubList = list.subList(0, this.f26443z);
                        aVar.onAdFramesLoaded(list);
                        list.removeAll(listSubList);
                        map.put(next, listSubList);
                        ArrayList arrayList = new ArrayList();
                        for (Frame frame : list) {
                            if (i9 >= this.f26394A) {
                                arrayList.add(frame);
                            }
                            i9++;
                        }
                        map.put(next, arrayList);
                        mapF.put(i7 + "_" + this.f26428i, map);
                        aVar.onAdFramesLoaded(listSubList);
                        return true;
                    }
                    List list2 = (List) map.get(next);
                    if (list2 != null && list2.size() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        if (((CampaignEx) list2.get(0)).getType() == 1) {
                            if (TextUtils.isEmpty(this.f26430m)) {
                                iMin = Math.min(this.f26442y, list2.size());
                            } else {
                                try {
                                    JSONArray jSONArray = new JSONArray(this.f26430m);
                                    if (jSONArray.length() > 0) {
                                        iOptInt = 0;
                                        iOptInt2 = 0;
                                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                            JSONObject jSONObject = (JSONObject) jSONArray.opt(i10);
                                            int iOptInt3 = jSONObject.optInt("id", 0);
                                            if (2 == iOptInt3) {
                                                iOptInt = jSONObject.optInt("ad_num");
                                            } else if (3 == iOptInt3) {
                                                iOptInt2 = jSONObject.optInt("ad_num");
                                            }
                                        }
                                    } else {
                                        iOptInt = 0;
                                        iOptInt2 = 0;
                                    }
                                    if (3 == ((CampaignEx) list2.get(0)).getTemplate()) {
                                        iMin = Math.min(iOptInt2, list2.size());
                                    } else {
                                        iMin = Math.min(iOptInt, list2.size());
                                    }
                                } catch (Exception unused) {
                                    p0.b(f26391c0, "load from catch error in get nativeinfo adnum");
                                    iMin = 0;
                                }
                            }
                            if (iMin <= 0) {
                                return false;
                            }
                            Iterator it = list2.iterator();
                            while (it.hasNext() && i9 != iMin) {
                                CampaignEx campaignEx = (CampaignEx) it.next();
                                campaignEx.getTemplate();
                                arrayList2.add(campaignEx);
                                it.remove();
                                i9++;
                            }
                        } else {
                            int iMin2 = Math.min(this.f26442y, list2.size());
                            if (iMin2 > 0) {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext() && i9 != iMin2) {
                                    CampaignEx campaignEx2 = (CampaignEx) it2.next();
                                    campaignEx2.getTemplate();
                                    arrayList2.add(campaignEx2);
                                    it2.remove();
                                    i9++;
                                }
                            }
                        }
                        c(arrayList2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void a(String str, int i7, String str2, CampaignEx campaignEx) {
        Queue<Integer> queue = this.k;
        if ((queue != null && queue.size() <= 0) || this.k == null) {
            com.mbridge.msdk.mbnative.listener.a aVar = this.f26425f;
            if (aVar == null || this.f26439v) {
                return;
            }
            this.f26439v = true;
            aVar.a(campaignEx, str);
            return;
        }
        b(i7, str2);
    }

    @Override // com.mbridge.msdk.mbnative.controller.a
    public synchronized void a(int i7, long j9, int i9, String str) {
        n nVar;
        com.mbridge.msdk.foundation.same.net.wrapper.e eVar;
        com.mbridge.msdk.foundation.same.net.wrapper.c cVar;
        p pVar;
        int i10;
        com.mbridge.msdk.foundation.entity.k kVar;
        try {
            try {
                if (this.f26423d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                    this.f26435r = Math.max(this.f26414V, this.f26415W);
                }
                if (i9 == 0) {
                    com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA = com.mbridge.msdk.mbnative.cache.c.a(i7);
                    if (bVarA != null && c(a(1, a(bVarA.a(this.f26428i, this.f26435r))))) {
                        return;
                    }
                    n nVar2 = this.f26402J;
                    if (nVar2 != null && !this.f26413U) {
                        nVar2.b(true);
                    }
                    if (this.f26413U && !this.f26439v) {
                        a("mb load failed", i9, str, (CampaignEx) null);
                    }
                    if (!this.f26416X) {
                        return;
                    }
                }
                int i11 = this.f26436s;
                if (i11 == -1) {
                    this.f26436s = i7;
                } else if (i11 != i7) {
                    this.f26437t = 0;
                }
                com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(this.f26427h)).a();
                com.mbridge.msdk.foundation.same.net.wrapper.c aVar = new com.mbridge.msdk.mbnative.service.net.a(this.f26427h);
                com.mbridge.msdk.foundation.same.net.wrapper.e eVar2 = new com.mbridge.msdk.foundation.same.net.wrapper.e();
                String strB = com.mbridge.msdk.foundation.controller.c.m().b();
                String strC = com.mbridge.msdk.foundation.controller.c.m().c();
                Map<String, Object> map = this.f26423d;
                if (map != null && map.containsKey(MBridgeConstans.APP_ID) && this.f26423d.containsKey(MBridgeConstans.APP_KEY) && this.f26423d.containsKey(MBridgeConstans.KEY_WORD) && this.f26423d.get(MBridgeConstans.KEY_WORD) != null) {
                    if (this.f26423d.get(MBridgeConstans.APP_ID) instanceof String) {
                        strB = (String) this.f26423d.get(MBridgeConstans.APP_ID);
                    }
                    if (this.f26423d.get(MBridgeConstans.APP_KEY) instanceof String) {
                        strC = (String) this.f26423d.get(MBridgeConstans.APP_KEY);
                    }
                    String str2 = this.f26423d.get(MBridgeConstans.KEY_WORD) instanceof String ? (String) this.f26423d.get(MBridgeConstans.KEY_WORD) : null;
                    if (!TextUtils.isEmpty(str2)) {
                        eVar2.a(IPortraitService.FROM_SMART, j0.b(str2));
                    }
                }
                eVar2.a(MBridgeConstans.APP_ID, strB);
                eVar2.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f26428i);
                if (!TextUtils.isEmpty(this.j)) {
                    eVar2.a(MBridgeConstans.PLACEMENT_ID, this.j);
                }
                eVar2.a("req_type", "2");
                if (!TextUtils.isEmpty(this.f26438u)) {
                    eVar2.a("category", this.f26438u);
                }
                eVar2.a("sign", SameMD5.getMD5(strB + strC));
                if (this.f26412T > 0 && i9 == 0) {
                    eVar2.a("ad_num", this.f26412T + "");
                } else {
                    eVar2.a("ad_num", this.f26434q + "");
                }
                String strD = u0.d(this.f26428i);
                if (!TextUtils.isEmpty(strD)) {
                    eVar2.a("j", strD);
                }
                eVar2.a("only_impression", "1");
                eVar2.a("ping_mode", "1");
                if (this.f26394A != 0) {
                    eVar2.a("frame_num", this.f26394A + "");
                }
                if (!TextUtils.isEmpty(this.f26430m)) {
                    eVar2.a(MBridgeConstans.NATIVE_INFO, this.f26430m);
                    if (i7 == 1) {
                        eVar2.a("tnum", this.H + "");
                    }
                } else if (i7 == 1) {
                    eVar2.a("tnum", this.f26434q + "");
                }
                a(eVar2, i7);
                String strA = com.mbridge.msdk.foundation.same.buffer.b.a(this.f26428i, "native");
                if (!TextUtils.isEmpty(strA)) {
                    eVar2.a(com.mbridge.msdk.foundation.same.net.wrapper.e.f25663g, strA);
                }
                if (this.f26423d.containsKey(MBridgeConstans.NATIVE_VIDEO_WIDTH) && (this.f26423d.get(MBridgeConstans.NATIVE_VIDEO_WIDTH) instanceof Integer)) {
                    eVar2.a("video_width", ((Integer) this.f26423d.get(MBridgeConstans.NATIVE_VIDEO_WIDTH)).intValue() + "");
                }
                if (this.f26423d.containsKey(MBridgeConstans.NATIVE_VIDEO_HEIGHT) && (this.f26423d.get(MBridgeConstans.NATIVE_VIDEO_HEIGHT) instanceof Integer)) {
                    eVar2.a("video_height", ((Integer) this.f26423d.get(MBridgeConstans.NATIVE_VIDEO_HEIGHT)).intValue() + "");
                }
                if (this.f26423d.containsKey(MBridgeConstans.NATIVE_VIDEO_SUPPORT) && (this.f26423d.get(MBridgeConstans.NATIVE_VIDEO_SUPPORT) instanceof Boolean)) {
                    ((Boolean) this.f26423d.get(MBridgeConstans.NATIVE_VIDEO_SUPPORT)).getClass();
                }
                eVar2.a("video_version", MBridgeConstans.NATIVE_VIDEO_VERSION);
                if (com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b()) == null) {
                    com.mbridge.msdk.setting.h.b().a();
                }
                if (!b(this.f26423d)) {
                    JSONArray jSONArrayB = u0.b(this.f26427h, this.f26428i);
                    if (jSONArrayB.length() > 0) {
                        eVar2.a(com.mbridge.msdk.foundation.same.net.wrapper.e.f25664h, u0.a(jSONArrayB));
                    }
                }
                if (com.mbridge.msdk.mbnative.controller.d.g().containsKey(this.f26428i) && com.mbridge.msdk.mbnative.controller.d.g().get(this.f26428i).booleanValue() && com.mbridge.msdk.mbnative.controller.d.e().get(this.f26428i) != null && (kVar = com.mbridge.msdk.mbnative.controller.d.e().get(this.f26428i)) != null) {
                    if (i7 == 1) {
                        this.f26437t = kVar.a();
                    } else if (i7 == 2) {
                        this.f26437t = kVar.b();
                    }
                }
                eVar2.a("offset", this.f26437t + "");
                eVar2.a("ad_type", "42");
                eVar2.a(CampaignEx.JSON_KEY_AD_SOURCE_ID, i7 + "");
                if (!TextUtils.isEmpty(this.f26432o)) {
                    eVar2.a(com.mbridge.msdk.foundation.same.net.wrapper.e.f25665i, this.f26432o);
                }
                n nVar3 = new n();
                nVar3.b(a(this.f26423d));
                nVar3.setUnitId(this.f26428i);
                nVar3.setPlacementId(this.j);
                nVar3.setAdType(42);
                nVar3.b(true);
                p pVar2 = new p(1, nVar3, i9, str);
                nVar3.a(pVar2);
                nVar3.a(i9);
                nVar3.a(str);
                if (i9 == 0) {
                    if (!TextUtils.isEmpty(str)) {
                        eVar2.a(BidResponsed.KEY_TOKEN, str);
                    }
                    nVar = nVar3;
                    eVar = eVar2;
                    cVar = aVar;
                    pVar = pVar2;
                    i10 = 1;
                    aVar.choiceV3OrV5BySetting(1, eVar, nVar, str, com.mbridge.msdk.foundation.same.c.a(j9, 30000L));
                } else {
                    nVar = nVar3;
                    eVar = eVar2;
                    cVar = aVar;
                    pVar = pVar2;
                    i10 = 1;
                }
                if (i9 == i10) {
                    cVar.getLoadOrSetting(1, com.mbridge.msdk.foundation.same.net.utils.d.h().f25630b0, eVar, nVar, MBInterstitialActivity.INTENT_CAMAPIGN, com.mbridge.msdk.foundation.same.c.a(j9, 30000L));
                }
                this.f26507a.postDelayed(pVar, j9);
            } catch (Exception e2) {
                String str3 = f26391c0;
                p0.b(str3, com.mbridge.msdk.mbnative.common.a.a(e2));
                p0.b(str3, e2.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(View view, CampaignEx campaignEx) {
        BitmapDrawable bitmapDrawableA;
        ImageView imageView;
        if (!(view instanceof FrameLayout) || (bitmapDrawableA = com.mbridge.msdk.foundation.controller.c.m().a(this.f26428i, campaignEx.getAdType())) == null) {
            return;
        }
        try {
            int childCount = ((ViewGroup) view).getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 >= childCount) {
                    imageView = null;
                    break;
                }
                View childAt = ((ViewGroup) view).getChildAt(i7);
                if ((childAt instanceof ImageView) && childAt.getTag() != null && "mb_wm".equals((String) childAt.getTag())) {
                    ((ImageView) childAt).setLayoutParams(new FrameLayout.LayoutParams(view.getWidth(), view.getHeight()));
                    imageView = (ImageView) childAt;
                    break;
                }
                i7++;
            }
            if (imageView == null) {
                imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                imageView.setTag("mb_wm");
                u0.a(imageView, bitmapDrawableA, view.getResources().getDisplayMetrics());
                if (imageView.getParent() == null) {
                    ((FrameLayout) view).addView(imageView, new FrameLayout.LayoutParams(view.getWidth(), view.getHeight()));
                }
                AbstractC4530b abstractC4530b = this.f26419a0;
                if (abstractC4530b != null) {
                    abstractC4530b.a(imageView, v7.e.f38322d);
                }
            }
            this.f26408P = new e(imageView, view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.f26408P);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(Campaign campaign, View view, List<View> list) {
        Class<MBMediaView> cls;
        try {
            a(view, (CampaignEx) campaign);
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f26426g;
            if (nativeTrackingListener != null) {
                this.f26433p.a(nativeTrackingListener);
            }
            com.mbridge.msdk.mbnative.cache.c.a(campaign.getType()).a(this.f26428i, campaign, this.f26406N);
            CampaignEx campaignEx = (CampaignEx) campaign;
            try {
                cls = MBMediaView.class;
                int i7 = MBMediaView.f26840p0;
            } catch (Throwable unused) {
                cls = null;
            }
            com.mbridge.msdk.foundation.same.buffer.b.a(this.f26428i, campaignEx, "native");
            if (view != null) {
                if (cls != null && cls.isInstance(view)) {
                    return;
                }
                a1.a(view, campaignEx.getLocalRequestId(), campaignEx.getLocalAllowTrackClick());
                view.setOnClickListener(new f(campaignEx));
            }
            if (list != null && list.size() > 0) {
                for (View view2 : list) {
                    if (cls != null && cls.isInstance(view2)) {
                        break;
                    }
                    a1.a(view2, campaignEx.getLocalRequestId(), campaignEx.getLocalAllowTrackClick());
                    view2.setOnClickListener(new g(campaignEx));
                }
            }
            if (campaignEx.isReport()) {
                return;
            }
            a(campaignEx, view, list);
            Log.e(f26391c0, "sendImpression" + campaignEx);
        } catch (Exception unused2) {
            p0.b(f26391c0, "registerview exception!");
        }
    }

    public void a(Campaign campaign, View view) {
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f26426g;
            if (nativeTrackingListener != null) {
                this.f26433p.a(nativeTrackingListener);
            }
            com.mbridge.msdk.mbnative.cache.c.a(campaign.getType()).a(this.f26428i, campaign, this.f26406N);
            CampaignEx campaignEx = (CampaignEx) campaign;
            com.mbridge.msdk.foundation.same.buffer.b.a(this.f26428i, campaignEx, "native");
            a1.a(view, campaignEx.getLocalRequestId(), campaignEx.getLocalAllowTrackClick());
            View.OnClickListener iVar = new i(campaignEx);
            try {
                int i7 = MBMediaView.f26840p0;
                a(campaignEx, view, iVar, MBMediaView.class);
            } catch (Throwable unused) {
                a(campaignEx, view, iVar, (Class) null);
            }
            if (!com.mbridge.msdk.util.b.a()) {
                a(view, (CampaignEx) campaign);
            }
            if (campaignEx.isReport()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            a(campaignEx, view, (List<View>) arrayList);
            p0.c(f26391c0, "sendImpression" + campaignEx);
        } catch (Exception unused2) {
            p0.b(f26391c0, "registerview exception!");
        }
    }

    private AbstractC4530b a(CampaignEx campaignEx) {
        if (this.f26400G == null) {
            this.f26400G = new Hashtable<>();
        }
        String requestIdNotice = campaignEx.getRequestIdNotice();
        AbstractC4530b abstractC4530bA = this.f26400G.get(requestIdNotice);
        if (abstractC4530bA == null && campaignEx.isActiveOm() && TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            abstractC4530bA = com.mbridge.msdk.omsdk.b.a(this.f26427h, true, campaignEx.getOmid(), campaignEx.getRequestId(), campaignEx.getId(), this.f26428i, "", campaignEx.getRequestIdNotice());
        }
        if (abstractC4530bA != null) {
            this.f26400G.put(requestIdNotice, abstractC4530bA);
        }
        return abstractC4530bA;
    }

    private void a(CampaignEx campaignEx, View view, List<View> list) {
        AbstractC4530b abstractC4530bA;
        try {
            if (this.f26427h == null || campaignEx == null) {
                abstractC4530bA = null;
            } else {
                abstractC4530bA = a(campaignEx);
                if (abstractC4530bA != null) {
                    abstractC4530bA.d(view);
                    abstractC4530bA.f();
                }
            }
            AbstractC4530b abstractC4530b = abstractC4530bA;
            com.mbridge.msdk.setting.l lVar = this.f26409Q;
            int iS = lVar != null ? lVar.s() : 0;
            if (campaignEx != null && campaignEx.getImpReportType() == 1) {
                iS = 0;
            }
            s sVar = new s(campaignEx, view, list, this, abstractC4530b);
            if (this.f26399F == null) {
                this.f26399F = new CopyOnWriteArrayList<>();
            }
            this.f26399F.add(sVar);
            sVar.setOnStateChangeListener(new j(sVar));
            Handler handler = this.f26507a;
            if (handler != null) {
                handler.postDelayed(sVar, iS * 1000);
            }
        } catch (Exception e2) {
            p0.b(f26391c0, com.mbridge.msdk.mbnative.common.a.a(e2));
        }
    }

    private void a(CampaignEx campaignEx, View view, View.OnClickListener onClickListener, Class cls) {
        if (view == null || onClickListener == null) {
            return;
        }
        if (cls != null) {
            try {
                if (cls.isInstance(view)) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        view.setOnClickListener(onClickListener);
        a1.a(view, campaignEx.getLocalRequestId(), campaignEx.getLocalAllowTrackClick());
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                a(campaignEx, viewGroup.getChildAt(i7), onClickListener, cls);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, View view, List<View> list, AbstractC4530b abstractC4530b) {
        try {
            k kVar = new k(campaignEx);
            com.mbridge.msdk.mbnative.controller.c cVar = new com.mbridge.msdk.mbnative.controller.c(list, kVar, new Handler(Looper.getMainLooper()), campaignEx.getImpReportType());
            cVar.a(view);
            List<com.mbridge.msdk.mbnative.controller.c> list2 = this.f26397D;
            if (list2 != null) {
                list2.add(cVar);
            }
            List<c.d> list3 = this.f26398E;
            if (list3 != null) {
                list3.add(kVar);
            }
            C4529a c4529a = this.f26421b0;
            if (c4529a != null) {
                c4529a.b();
            }
        } catch (Exception unused) {
        }
    }

    private void a(View view, Class cls) {
        if (view == null) {
            return;
        }
        if (cls != null) {
            try {
                if (cls.isInstance(view)) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        view.setOnClickListener(null);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                a(viewGroup.getChildAt(i7), cls);
            }
        }
    }

    public List<Campaign> a(String str, int i7, String str2) {
        int i9;
        int i10;
        List<Campaign> listA = null;
        if (this.f26420b != null) {
            ArrayList arrayList = new ArrayList(this.f26420b);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA = com.mbridge.msdk.mbnative.cache.c.a(((Integer) arrayList.get(i11)).intValue());
                if (bVarA != null) {
                    if ((((Integer) arrayList.get(i11)).intValue() == 1 || ((Integer) arrayList.get(i11)).intValue() == 2) && this.f26423d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                        i10 = this.H;
                    } else {
                        i10 = this.f26434q;
                    }
                    listA = a(((Integer) arrayList.get(i11)).intValue(), bVarA.a(str, i10));
                    if (listA != null) {
                        break;
                    }
                }
            }
            if (listA == null) {
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA2 = com.mbridge.msdk.mbnative.cache.c.a(((Integer) arrayList.get(i12)).intValue());
                    if ((((Integer) arrayList.get(i12)).intValue() == 1 || ((Integer) arrayList.get(i12)).intValue() == 2) && this.f26423d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                        i9 = this.H;
                    } else {
                        i9 = this.f26434q;
                    }
                    listA = a(((Integer) arrayList.get(i12)).intValue(), bVarA2.b(str, i9));
                    if (listA != null) {
                        break;
                    }
                }
            }
        }
        return a(listA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Campaign> list, int i7, NativeListener.NativeAdListener nativeAdListener) {
        this.f26507a.post(new a(list, nativeAdListener, i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.mbnative.listener.a aVar, String str, CampaignEx campaignEx) {
        this.f26507a.post(new b(aVar, campaignEx, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Campaign> a(int i7, List<Campaign> list) {
        if (i7 != 1 || !this.f26423d.containsKey(MBridgeConstans.NATIVE_INFO) || list == null || list.size() <= 0) {
            return list;
        }
        CampaignEx campaignEx = (CampaignEx) list.get(0);
        int template = campaignEx != null ? campaignEx.getTemplate() : 1;
        if (template == 2) {
            int size = list.size();
            int i9 = this.f26414V;
            return size >= i9 ? list.subList(0, i9) : list;
        }
        if (template != 3) {
            return list;
        }
        int size2 = list.size();
        int i10 = this.f26415W;
        return size2 >= i10 ? list.subList(0, i10) : list;
    }

    private void a(List<Campaign> list, o oVar) {
        c();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Timer timer = new Timer();
        this.f26405M = timer;
        timer.schedule(new d(jCurrentTimeMillis, oVar, list), 0L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Campaign> a(List<Campaign> list, boolean z3) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                Campaign campaign = list.get(size);
                String id = campaign.getId();
                boolean z7 = campaign instanceof CampaignEx;
                if (z7) {
                    StringBuilder sbB = AbstractC4428f.b(id);
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    sbB.append(campaignEx.getVideoUrlEncode());
                    sbB.append(campaignEx.getBidToken());
                    id = sbB.toString();
                }
                com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f26428i, id);
                if (z3) {
                    if (aVarA == null || !com.mbridge.msdk.videocommon.download.l.a(aVarA, h().C())) {
                        com.mbridge.msdk.mbnative.cache.c.a(campaign.getType()).a(this.f26428i, list.remove(size), this.f26406N);
                    }
                } else if (z7) {
                    CampaignEx campaignEx2 = (CampaignEx) campaign;
                    if (TextUtils.isEmpty(campaignEx2.getImageUrl()) && !TextUtils.isEmpty(campaignEx2.getVideoUrlEncode()) && (aVarA == null || !com.mbridge.msdk.videocommon.download.l.a(aVarA, h().C()))) {
                        com.mbridge.msdk.mbnative.cache.c.a(campaign.getType()).a(this.f26428i, list.remove(size), this.f26406N);
                    }
                }
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Campaign> a(List<Campaign> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (Campaign campaign : list) {
            if (campaign instanceof CampaignEx) {
                CampaignEx campaignEx = (CampaignEx) campaign;
                if (TextUtils.isEmpty(this.f26406N) && TextUtils.isEmpty(campaignEx.getBidToken()) && !campaignEx.isBidCampaign()) {
                    arrayList2.add(campaignEx);
                } else if (!TextUtils.isEmpty(this.f26406N) && TextUtils.equals(campaignEx.getBidToken(), this.f26406N)) {
                    arrayList.add(campaign);
                }
            } else {
                arrayList2.add(campaign);
            }
        }
        return TextUtils.isEmpty(this.f26406N) ? arrayList2 : arrayList;
    }
}
