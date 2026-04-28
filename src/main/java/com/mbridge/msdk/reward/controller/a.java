package com.mbridge.msdk.reward.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.cache.a;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.n0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.x0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.reward.adapter.b;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static String f27239b0 = "";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static String f27240c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static ConcurrentHashMap<String, Integer> f27241d0 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static ConcurrentHashMap<String, String> f27242e0 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static ConcurrentHashMap<String, i> f27243f0 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Queue<Integer> f27251I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private String f27252J;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f27261S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private List<CampaignEx> f27262T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f27269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.reward.adapter.c f27271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.setting.c f27272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.setting.a f27273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile InterVideoOutListener f27274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile h f27275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f27276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f27277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MBridgeIds f27278i;
    g j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile String f27279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f27280m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f27284q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f27285r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f27286s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f27291x;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f27281n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f27283p = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f27287t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f27288u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f27289v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f27290w = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f27292y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f27293z = "";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f27244A = "";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ArrayList<Integer> f27245B = new ArrayList<>(7);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f27246C = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Object f27247D = new Object();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f27248E = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int f27249F = 25;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    int f27250G = 1;
    private List<CampaignEx> H = new ArrayList();

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private com.mbridge.msdk.foundation.db.g f27253K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private volatile boolean f27254L = true;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private volatile boolean f27255M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private volatile boolean f27256N = false;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private volatile boolean f27257O = false;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private volatile boolean f27258P = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private volatile boolean f27259Q = false;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private volatile boolean f27260R = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    volatile boolean f27263U = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    volatile boolean f27264V = false;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    volatile boolean f27265W = false;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    volatile boolean f27266X = false;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    volatile boolean f27267Y = false;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private JSONArray f27268Z = new JSONArray();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f27270a0 = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Handler f27282o = new com.mbridge.msdk.reward.controller.b(this);

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$a, reason: collision with other inner class name */
    public class C0256a implements com.mbridge.msdk.videocommon.net.c {
        public C0256a() {
        }

        @Override // com.mbridge.msdk.videocommon.net.c
        public void a(String str) {
        }

        @Override // com.mbridge.msdk.videocommon.net.c
        public void onFailed(String str) {
        }
    }

    public class c implements b.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.mbridge.msdk.foundation.same.report.metrics.c f27314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f27316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f27317d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f27318e;

        public c(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, boolean z3, int i7) {
            this.f27315b = campaignEx;
            this.f27316c = copyOnWriteArrayList;
            this.f27317d = z3;
            this.f27318e = i7;
            this.f27314a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, String str3, String str4) {
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            String unitId = bVar == null ? "" : bVar.e().getUnitId();
            a aVar = a.this;
            aVar.c(unitId, (List<CampaignEx>) aVar.f27262T);
            if (bVar != null) {
                bVar.c("errorCode: 3202 errorMessage: temp resource download failed");
            }
            if (this.f27314a == null) {
                this.f27314a = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.f27314a.b(this.f27316c);
            this.f27314a.a(bVar);
            if (!this.f27317d && a.this.f27275f != null) {
                if (a.this.f27266X) {
                    return;
                }
                a.this.f27266X = true;
                a.this.f27275f.b(bVar, this.f27314a);
                return;
            }
            if (this.f27318e != 1 || a.this.f27266X || a.this.f27275f == null) {
                return;
            }
            a.this.f27266X = true;
            a.this.f27275f.b(bVar, this.f27314a);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (a.this.f27253K == null) {
                    a.this.f27253K = com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d());
                }
                com.mbridge.msdk.foundation.db.h hVarA = com.mbridge.msdk.foundation.db.h.a(a.this.f27253K);
                if (hVarA != null) {
                    hVarA.b(a.this.f27277h);
                }
            } catch (Throwable unused) {
                p0.b("RewardVideoController", "can't find DailyPlayCapDao");
            }
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.mbridge.msdk.reward.adapter.c f27333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f27334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f27335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f27336d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27337e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f27338f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.report.metrics.c f27339g;

        public f(com.mbridge.msdk.reward.adapter.c cVar, int i7, boolean z3, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar2) {
            this.f27333a = cVar;
            this.f27334b = i7;
            this.f27335c = z3;
            if (cVar != null) {
                cVar.c(false);
            }
            this.f27338f = str;
            this.f27339g = cVar2;
        }

        public void a() {
            this.f27336d = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f27336d) {
                return;
            }
            com.mbridge.msdk.reward.adapter.c cVar = this.f27333a;
            if (cVar != null) {
                cVar.c(true);
            }
            p0.b("RewardVideoController", "adSource=" + this.f27334b + " CommonCancelTimeTask mIsDevCall：" + this.f27335c);
            a.this.a(com.mbridge.msdk.foundation.error.a.a(880023, "v3 is timeout"), this.f27339g);
        }

        public void a(int i7) {
            this.f27337e = i7;
        }
    }

    public class g implements com.mbridge.msdk.reward.adapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.reward.adapter.c f27341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f27342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f f27343c;

        public g(com.mbridge.msdk.reward.adapter.c cVar, boolean z3) {
            this.f27341a = cVar;
            this.f27342b = z3;
        }

        public void a(f fVar) {
            this.f27343c = fVar;
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            f fVar = this.f27343c;
            if (fVar != null) {
                fVar.a();
                a.this.f27282o.removeCallbacks(this.f27343c);
            }
            if (a.this.f27275f != null) {
                a.this.f27275f.a(a.this.f27279l, a.this.f27277h, cVar);
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            f fVar = this.f27343c;
            if (fVar != null) {
                fVar.a();
                a.this.f27282o.removeCallbacks(this.f27343c);
            }
            a.this.a(list);
            if (a.this.f27275f != null) {
                if (list != null && list.size() == 1) {
                    CampaignEx campaignEx = list.get(0);
                    if (!com.mbridge.msdk.foundation.same.c.a(a.this.f27269a, campaignEx) && campaignEx.getFilterAdsVideoCallState() == 0) {
                        if (a.this.f27270a0 <= 1) {
                            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, "load exception second");
                            if (cVar != null) {
                                cVar.a(bVarA);
                                cVar.b(true);
                            }
                            a.this.f27275f.a(bVarA, cVar);
                            return;
                        }
                        a.m(a.this);
                        return;
                    }
                }
                a.this.f27275f.c(a.this.f27279l, a.this.f27277h, cVar);
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            f fVar = this.f27343c;
            if (fVar != null) {
                fVar.a();
                a.this.f27282o.removeCallbacks(this.f27343c);
            }
            com.mbridge.msdk.reward.adapter.c cVar2 = this.f27341a;
            if (cVar2 != null) {
                cVar2.a((com.mbridge.msdk.reward.adapter.a) null);
                this.f27341a = null;
            }
            a.this.a(list);
            if (a.this.f27275f != null) {
                a.this.f27275f.a(bVar, cVar);
            }
        }
    }

    public final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<InterVideoOutListener> f27345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile AtomicInteger f27346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f27347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f27348d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f27349e;

        public /* synthetic */ h(a aVar, InterVideoOutListener interVideoOutListener, Handler handler, String str, C0256a c0256a) {
            this(interVideoOutListener, handler, str);
        }

        public void c(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            Handler handler = this.f27347c;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.f27345a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f27346b.get() == 2 || this.f27347c == null) {
                return;
            }
            a.m(a.this);
            this.f27346b.set(2);
            if (a.this.f27257O) {
                return;
            }
            a.this.f27257O = true;
            if (cVar == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            cVar.b(a.this.H);
            a.this.a("2000048", cVar, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putString("metrics_data_lrid", cVar.o());
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 9;
                this.f27347c.sendMessage(messageObtain);
            }
        }

        public void d(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            Handler handler = this.f27347c;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.f27345a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f27346b.get() == 2 || this.f27347c == null) {
                return;
            }
            if (this.f27346b.get() == 1) {
                this.f27346b.set(3);
            }
            if (a.this.f27257O) {
                return;
            }
            a.this.f27257O = true;
            if (cVar == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            cVar.a(true);
            cVar.b(a.this.H);
            a.this.a("2000048", cVar, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putSerializable("metrics_data_lrid", cVar.o());
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 9;
                this.f27347c.sendMessage(messageObtain);
            }
            if (a.this.f27258P) {
                this.f27346b.set(2);
            }
        }

        private h(InterVideoOutListener interVideoOutListener, Handler handler, String str) {
            this.f27345a = new WeakReference<>(interVideoOutListener);
            this.f27346b = new AtomicInteger(0);
            this.f27347c = handler;
            this.f27348d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            WeakReference<InterVideoOutListener> weakReference = this.f27345a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f27347c == null || a.this.f27256N) {
                return;
            }
            a.this.f27256N = true;
            a.this.a("2000127", cVar, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, true);
                if (cVar != null) {
                    bundle.putString("metrics_data_lrid", cVar.o());
                }
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 17;
                this.f27347c.sendMessage(messageObtain);
                if (r0.a().a("l_s_i_l_v_s", false)) {
                    d(str, str2, cVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a() {
            return this.f27346b.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i7) {
            this.f27346b.set(i7);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            WeakReference<InterVideoOutListener> weakReference = this.f27345a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if ((this.f27346b.get() != 1 && this.f27346b.get() != 3) || this.f27347c == null || a.this.f27256N) {
                return;
            }
            a.this.f27256N = true;
            a.this.a("2000127", cVar, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, false);
                if (cVar != null) {
                    bundle.putString("metrics_data_lrid", cVar.o());
                }
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 17;
                this.f27347c.sendMessage(messageObtain);
                if (r0.a().a("l_s_i_l_v_s", false)) {
                    c(str, str2, cVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            WeakReference<InterVideoOutListener> weakReference = this.f27345a;
            a.this.a("2000047", cVar, weakReference != null ? weakReference.get() : null);
            if (this.f27347c != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 18;
                if (cVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("metrics_data_lrid", cVar.o());
                    messageObtain.setData(bundle);
                }
                this.f27347c.sendMessage(messageObtain);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0077 A[ADDED_TO_REGION] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(com.mbridge.msdk.foundation.error.b r12, com.mbridge.msdk.foundation.same.report.metrics.c r13) {
            /*
                Method dump skipped, instruction units count: 338
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.h.a(com.mbridge.msdk.foundation.error.b, com.mbridge.msdk.foundation.same.report.metrics.c):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            String strG;
            WeakReference<InterVideoOutListener> weakReference = this.f27345a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f27346b.get() == 2 || this.f27347c == null) {
                return;
            }
            a.this.f27259Q = true;
            if (bVar != null) {
                strG = bVar.g();
            } else {
                strG = "";
            }
            if (strG.contains("resource load timeout")) {
                a.this.f27258P = true;
            }
            if (a.this.f27259Q && a.this.f27258P && !a.this.f27257O) {
                this.f27346b.set(2);
                if (interVideoOutListener != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = strG;
                    messageObtain.what = 16;
                    if (cVar != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("metrics_data_lrid", cVar.o());
                        messageObtain.setData(bundle);
                    }
                    this.f27347c.sendMessage(messageObtain);
                }
                if (cVar == null) {
                    cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                }
                cVar.a(true);
                a.this.a("2000047", cVar, interVideoOutListener);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            this.f27346b.set(2);
            b(str, cVar);
        }

        public void a(boolean z3) {
            this.f27349e = z3;
        }
    }

    public final class i extends com.mbridge.msdk.video.bt.module.orglistener.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f27351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Handler f27352d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27353e;

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$i$a, reason: collision with other inner class name */
        public class RunnableC0263a implements Runnable {
            public RunnableC0263a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.this.f27351c != null) {
                    i.this.f27351c.a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, a.this.f27287t ? 287 : 94, a.this.f27277h, true, 1));
                }
            }
        }

        public /* synthetic */ i(a aVar, a aVar2, Handler handler, C0256a c0256a) {
            this(aVar2, handler);
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void b(String str, String str2) {
            try {
                a aVar = this.f27351c;
                if (aVar == null || aVar.f27274e == null) {
                    return;
                }
                try {
                    this.f27351c.f27274e.onVideoComplete(a.this.f27278i);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RewardVideoController", e2.getMessage());
                    }
                }
                this.f27353e = 5;
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e10.getMessage());
                }
            }
        }

        public void e() {
            a.this.f27245B.clear();
            this.f27351c = null;
        }

        private i(a aVar, Handler handler) {
            this.f27353e = 0;
            this.f27351c = aVar;
            this.f27352d = handler;
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a aVar = a.this;
            aVar.f27248E = false;
            try {
                com.mbridge.msdk.reward.candidate.a aVar2 = new com.mbridge.msdk.reward.candidate.a(aVar.f27277h, a.this.f27287t);
                a aVar3 = this.f27351c;
                aVar2.a(cVar.o(), (aVar3 == null || aVar3.f27271b == null) ? "" : this.f27351c.f27271b.H, 3, a.f27239b0);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e2.getMessage());
                }
            }
            try {
                a aVar4 = this.f27351c;
                if (aVar4 != null) {
                    aVar4.f27246C = true;
                    if (this.f27351c.f27271b != null) {
                        this.f27351c.f27271b.H = "";
                    }
                    this.f27351c.q();
                    if (a.this.f27288u) {
                        a.this.a();
                    }
                    a aVar5 = a.this;
                    aVar5.a("2000130", cVar, aVar5.f27274e, "");
                    b();
                    if (this.f27351c.f27274e != null) {
                        this.f27351c.f27274e.onAdShow(a.this.f27278i);
                        this.f27353e = 2;
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", th.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, boolean z3, com.mbridge.msdk.videocommon.entity.c cVar2) {
            try {
                a aVar = this.f27351c;
                if (aVar != null && aVar.f27274e != null) {
                    if (cVar2 == null) {
                        cVar2 = com.mbridge.msdk.videocommon.entity.c.a(this.f27351c.f27280m);
                    }
                    if (a.this.f27288u) {
                        a.this.a();
                        a.this.v();
                        com.mbridge.msdk.foundation.same.buffer.b.d(a.this.f27277h, a.this.m());
                    }
                    this.f27351c.f27274e.onAdClose(a.this.f27278i, new RewardInfo(z3, cVar2.c(), String.valueOf(cVar2.a())));
                    this.f27353e = 7;
                    this.f27351c.f27246C = false;
                    e();
                }
                com.mbridge.msdk.foundation.same.report.metrics.d.b().b("2000152", cVar, null);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str) {
            try {
                a aVar = a.this;
                aVar.f27248E = false;
                if (this.f27351c != null) {
                    if (aVar.f27288u) {
                        a.this.a();
                    }
                    this.f27351c.f27246C = false;
                    a.this.a("2000131", cVar, this.f27351c.f27274e, str);
                    a();
                    if (this.f27351c.f27274e != null) {
                        try {
                            this.f27351c.f27274e.onShowFail(cVar, a.this.f27278i, str);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                p0.b("RewardVideoController", e2.getMessage());
                            }
                        }
                        this.f27353e = 4;
                    }
                }
            } catch (Exception e10) {
                this.f27353e = 0;
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e10.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(boolean z3, String str, String str2) {
            try {
                a aVar = this.f27351c;
                if (aVar == null || aVar.f27274e == null) {
                    return;
                }
                if (a.this.f27288u) {
                    a.this.a();
                }
                this.f27351c.f27246C = false;
                try {
                    this.f27351c.f27274e.onVideoAdClicked(z3, a.this.f27278i);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RewardVideoController", e2.getMessage());
                    }
                }
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e10.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(boolean z3, int i7) {
            try {
                a aVar = this.f27351c;
                if (aVar != null && aVar.f27274e != null) {
                    try {
                        this.f27351c.f27274e.onAdCloseWithIVReward(a.this.f27278i, new RewardInfo(z3, i7));
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            p0.b("RewardVideoController", e2.getMessage());
                        }
                    }
                }
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e10.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(String str, String str2) {
            try {
                a aVar = this.f27351c;
                if (aVar == null || aVar.f27274e == null) {
                    return;
                }
                try {
                    this.f27351c.f27274e.onEndcardShow(a.this.f27278i);
                    com.mbridge.msdk.foundation.feedback.b.b().a(str2 + "_2", 2);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RewardVideoController", e2.getMessage());
                    }
                }
                this.f27353e = 6;
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e10.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(int i7, String str, String str2) {
            this.f27353e = i7;
            a aVar = this.f27351c;
            if (aVar == null || aVar.f27288u || this.f27351c.f27287t || this.f27351c.f27272c == null || !this.f27351c.f27272c.a(this.f27353e) || this.f27351c.f27275f == null || this.f27351c.f27275f.a() == 1 || this.f27351c.f27275f.a() == 3 || a.this.f27245B.contains(Integer.valueOf(this.f27353e))) {
                return;
            }
            a.this.f27245B.add(Integer.valueOf(this.f27353e));
            int iF = this.f27351c.f27272c.f() * 1000;
            if (this.f27353e == 4) {
                iF = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
            }
            Handler handler = this.f27352d;
            if (handler != null) {
                handler.removeMessages(1001001);
                this.f27352d.sendEmptyMessageDelayed(1001001, iF);
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0263a(), iF);
            }
        }
    }

    public class j {
        public j() {
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a.this.f27270a0++;
            a aVar = a.this;
            aVar.b(aVar.f27291x, str, cVar);
        }
    }

    public static /* synthetic */ int m(a aVar) {
        int i7 = aVar.f27270a0;
        aVar.f27270a0 = i7 - 1;
        return i7;
    }

    private void w() {
        com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(this.f27269a)).b(this.f27277h);
    }

    private void x() {
        try {
            List<CampaignEx> listC = com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(this.f27269a)).c(this.f27277h);
            if (listC == null || listC.size() <= 0) {
                return;
            }
            for (CampaignEx campaignEx : listC) {
                if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                    com.mbridge.msdk.videocommon.a.b(campaignEx.getAdType(), campaignEx);
                } else {
                    com.mbridge.msdk.videocommon.a.e(this.f27277h + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl());
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        com.mbridge.msdk.videocommon.a.e(this.f27277h + "_" + campaignEx.getId() + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e());
                    }
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoController", e2.getMessage());
            }
        }
    }

    public void f(boolean z3) {
        this.f27292y = z3;
    }

    public MBridgeIds g() {
        return this.f27278i;
    }

    public List<CampaignEx> h() {
        return this.f27262T;
    }

    public CopyOnWriteArrayList<CampaignEx> i() {
        return this.f27261S;
    }

    public String j() {
        com.mbridge.msdk.reward.adapter.c cVar = this.f27271b;
        return cVar != null ? cVar.g() : "";
    }

    public h k() {
        return this.f27275f;
    }

    public String l() {
        return this.f27279l;
    }

    public String m() {
        com.mbridge.msdk.reward.adapter.c cVar = this.f27271b;
        return cVar != null ? cVar.a(this.f27246C) : "";
    }

    public com.mbridge.msdk.reward.adapter.c n() {
        return this.f27271b;
    }

    public InterVideoOutListener o() {
        return this.f27274e;
    }

    public String p() {
        return this.f27277h;
    }

    public void q() {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e());
    }

    public boolean r() {
        return this.f27288u;
    }

    public boolean s() {
        return this.f27291x;
    }

    public boolean t() {
        return this.f27287t;
    }

    public boolean u() {
        return (this.f27274e == null || this.f27275f == null) ? false : true;
    }

    public void v() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (!this.f27246C || (concurrentHashMap = f27242e0) == null || concurrentHashMap.containsKey(m())) {
            return;
        }
        f27242e0.remove(m());
    }

    private com.mbridge.msdk.foundation.same.report.metrics.c b(boolean z3, String str, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar;
        String strA;
        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
        try {
            b(z3);
            if (TextUtils.isEmpty(str)) {
                strA = SameMD5.getMD5(u0.d());
            } else {
                strA = a(str);
            }
            this.f27244A = strA;
            cVar2 = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(strA);
            if (cVar2 == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().c().put(strA, cVar);
                    cVar.d(true);
                    cVar2 = cVar;
                } catch (Exception e2) {
                    e = e2;
                }
            }
            cVar2.i(strA);
            cVar2.n(this.f27277h);
            if (eVar != null) {
                if (eVar.a("adtp")) {
                    cVar2.a(Integer.parseInt((String) eVar.b("adtp")));
                }
                if (eVar.a(CampaignEx.JSON_KEY_HB)) {
                    String str2 = (String) eVar.b(CampaignEx.JSON_KEY_HB);
                    cVar2.h(str2);
                    if (str2.equals("1")) {
                        cVar2.g(str);
                    }
                }
            }
            cVar2.f(z3 ? "2" : "1");
            if (!z3) {
                return cVar2;
            }
            com.mbridge.msdk.reward.report.metrics.a.a().a("2000123", cVar2);
            return cVar2;
        } catch (Exception e10) {
            e = e10;
            cVar = cVar2;
        }
        if (MBridgeConstans.DEBUG) {
            p0.b("RewardVideoController", e.getMessage());
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() <= 0 || this.f27257O) {
                    return;
                }
                com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).b(list, str);
            } catch (Throwable th) {
                p0.b("RewardVideoController", th.getMessage());
            }
        }
    }

    private void f() {
        com.mbridge.msdk.reward.adapter.c cVar = new com.mbridge.msdk.reward.adapter.c(this.f27269a, this.f27279l, this.f27277h);
        this.f27271b = cVar;
        cVar.d(this.f27287t);
        this.f27271b.e(this.f27288u);
        if (this.f27287t) {
            this.f27271b.a(this.f27284q, this.f27285r, this.f27286s);
        }
        this.f27271b.a(this.f27272c);
    }

    public void d(boolean z3) {
        this.f27287t = z3;
        if (z3) {
            this.f27283p = com.mbridge.msdk.foundation.same.a.f25474X;
        } else {
            this.f27283p = com.mbridge.msdk.foundation.same.a.f25473W;
        }
    }

    public void e(boolean z3) {
        this.f27288u = z3;
    }

    public class d implements b.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.mbridge.msdk.foundation.same.report.metrics.c f27320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f27322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c f27323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f27324e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f27325f;

        public d(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, com.mbridge.msdk.reward.adapter.c cVar, boolean z3, int i7) {
            this.f27321b = campaignEx;
            this.f27322c = copyOnWriteArrayList;
            this.f27323d = cVar;
            this.f27324e = z3;
            this.f27325f = i7;
            this.f27320a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, String str3, String str4) {
            a.this.f27264V = true;
            if (!a.this.f27263U || a.this.f27265W || a.this.f27282o == null) {
                return;
            }
            a.this.f27265W = true;
            a.this.f27282o.post(new RunnableC0261a(str3, str, str2));
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            String unitId;
            if (bVar != null) {
                unitId = bVar.e().getUnitId();
                bVar.c("errorCode: 3203 errorMessage: tpl temp resource download failed");
            } else {
                unitId = "";
            }
            a aVar = a.this;
            aVar.c(unitId, (List<CampaignEx>) aVar.f27262T);
            if (this.f27320a == null) {
                this.f27320a = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.f27320a.a(bVar);
            this.f27320a.b(this.f27322c);
            a.this.f27264V = false;
            if (a.this.f27275f == null || a.this.f27266X) {
                return;
            }
            a.this.f27266X = true;
            a.this.f27275f.b(bVar, this.f27320a);
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$d$a, reason: collision with other inner class name */
        public class RunnableC0261a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f27327a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f27328b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27329c;

            public RunnableC0261a(String str, String str2, String str3) {
                this.f27327a = str;
                this.f27328b = str2;
                this.f27329c = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mbridge.msdk.reward.adapter.b bVarB = com.mbridge.msdk.reward.adapter.b.b();
                boolean z3 = a.this.f27292y;
                Handler handler = a.this.f27282o;
                boolean z7 = a.this.f27287t;
                boolean z10 = a.this.f27288u;
                String str = this.f27327a;
                String requestIdNotice = d.this.f27321b.getRequestIdNotice();
                String str2 = this.f27328b;
                String str3 = this.f27329c;
                String cMPTEntryUrl = d.this.f27321b.getCMPTEntryUrl();
                int i7 = a.this.f27283p;
                d dVar = d.this;
                bVarB.a(z3, handler, z7, z10, str, requestIdNotice, str2, str3, cMPTEntryUrl, i7, dVar.f27321b, dVar.f27322c, H5DownLoadManager.getInstance().getH5ResAddress(d.this.f27321b.getCMPTEntryUrl()), this.f27329c, a.this.f27272c, new C0262a(), true);
            }

            /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$d$a$a, reason: collision with other inner class name */
            public class C0262a implements b.o {
                public C0262a() {
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, String str4, String str5, a.C0301a c0301a) {
                    d dVar = d.this;
                    com.mbridge.msdk.reward.adapter.c cVar = dVar.f27323d;
                    if (cVar != null && cVar.a(dVar.f27322c, dVar.f27324e, dVar.f27325f)) {
                        if (a.this.f27275f == null || a.this.f27267Y) {
                            return;
                        }
                        a.this.f27267Y = true;
                        p0.a("RewardVideoController", "Cache onVideoLoadSuccess");
                        d dVar2 = d.this;
                        a.this.a(dVar2.f27322c);
                        d dVar3 = d.this;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = dVar3.f27320a;
                        if (cVar2 != null) {
                            cVar2.b(dVar3.f27322c);
                        }
                        a.this.f27275f.d(str2, str3, d.this.f27320a);
                        return;
                    }
                    a aVar = a.this;
                    aVar.c(str3, (List<CampaignEx>) aVar.f27262T);
                    if (a.this.f27275f == null || a.this.f27266X) {
                        return;
                    }
                    a.this.f27266X = true;
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                    d dVar4 = d.this;
                    if (dVar4.f27320a == null) {
                        dVar4.f27320a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    d dVar5 = d.this;
                    dVar5.f27320a.b(dVar5.f27322c);
                    d.this.f27320a.a(bVarA);
                    a.this.f27275f.b(bVarA, d.this.f27320a);
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, a.C0301a c0301a, com.mbridge.msdk.foundation.error.b bVar) {
                    RunnableC0261a runnableC0261a = RunnableC0261a.this;
                    a aVar = a.this;
                    aVar.c(runnableC0261a.f27329c, (List<CampaignEx>) aVar.f27262T);
                    if (a.this.f27275f == null || a.this.f27266X) {
                        return;
                    }
                    a.this.f27266X = true;
                    if (bVar != null) {
                        bVar.c("errorCode: 3303 errorMessage: tpl temp preload failed");
                    }
                    d dVar = d.this;
                    if (dVar.f27320a == null) {
                        dVar.f27320a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    d dVar2 = d.this;
                    dVar2.f27320a.b(dVar2.f27322c);
                    d.this.f27320a.a(bVar);
                    a.this.f27275f.b(bVar, d.this.f27320a);
                }
            }
        }
    }

    public void e() {
        n0.b();
    }

    private boolean d() {
        if (this.f27271b == null) {
            f();
        }
        com.mbridge.msdk.reward.adapter.c cVar = this.f27271b;
        if (cVar != null) {
            return cVar.b(true);
        }
        return false;
    }

    public void c(String str, String str2) {
        try {
            this.f27269a = com.mbridge.msdk.foundation.controller.c.m().d();
            this.f27277h = str2;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            this.f27279l = str;
            this.f27278i = new MBridgeIds(this.f27279l, this.f27277h);
            this.f27273d = com.mbridge.msdk.videocommon.setting.b.b().c();
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new com.mbridge.msdk.reward.controller.c(this.f27269a, this.f27277h));
            if (this.f27253K == null) {
                this.f27253K = com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d());
            }
        } catch (Throwable th) {
            p0.b("RewardVideoController", th.getMessage(), th);
        }
    }

    public void a(int i7) {
        this.f27283p = i7;
    }

    private void d(String str, String str2) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar.n(this.f27277h);
            cVar.a(this.f27287t ? 287 : 94);
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("event_name", str);
            eVar.a("reason", str2);
            cVar.a("m_temp_is_ready_check", eVar);
            com.mbridge.msdk.reward.report.metrics.a.a().a("m_temp_is_ready_check", cVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str)) {
            x0.b(this.f27269a, "MBridge_ConfirmTitle" + this.f27277h, str.trim());
        }
        if (!TextUtils.isEmpty(str2)) {
            x0.b(this.f27269a, "MBridge_ConfirmContent" + this.f27277h, str2.trim());
        }
        if (!TextUtils.isEmpty(str4)) {
            x0.b(this.f27269a, "MBridge_CancelText" + this.f27277h, str4.trim());
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        x0.b(this.f27269a, "MBridge_ConfirmText" + this.f27277h, str3.trim());
    }

    public class b implements b.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.mbridge.msdk.foundation.same.report.metrics.c f27295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f27297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c f27298d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f27299e;

        public b(CampaignEx campaignEx, boolean z3, com.mbridge.msdk.reward.adapter.c cVar, int i7) {
            this.f27296b = campaignEx;
            this.f27297c = z3;
            this.f27298d = cVar;
            this.f27299e = i7;
            this.f27295a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.b.h
        public void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            a.this.f27263U = true;
            if (this.f27297c) {
                if (!a.this.f27264V || a.this.f27265W || a.this.f27282o == null) {
                    return;
                }
                a.this.f27265W = true;
                a.this.f27282o.post(new RunnableC0259b(str3, str, str2, copyOnWriteArrayList));
                return;
            }
            for (CampaignEx campaignEx : copyOnWriteArrayList) {
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e()) || campaignEx.getRewardTemplateMode().e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) || a.this.f27282o == null) {
                    com.mbridge.msdk.reward.adapter.c cVar = this.f27298d;
                    if (cVar == null || !cVar.a(copyOnWriteArrayList, this.f27297c, this.f27299e)) {
                        a aVar = a.this;
                        aVar.c(str2, (List<CampaignEx>) aVar.f27262T);
                        if (a.this.f27275f != null && !a.this.f27266X) {
                            a.this.f27266X = true;
                            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3503 errorMessage: have no temp but isReady false");
                            if (this.f27295a == null) {
                                this.f27295a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            }
                            this.f27295a.b(a.this.f27261S);
                            this.f27295a.a(bVarA);
                            a.this.f27275f.b(bVarA, this.f27295a);
                        }
                    } else if (a.this.f27275f != null && !a.this.f27267Y) {
                        a.this.f27267Y = true;
                        p0.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                        a.this.a(copyOnWriteArrayList);
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = this.f27295a;
                        if (cVar2 != null) {
                            cVar2.b(copyOnWriteArrayList);
                        }
                        a.this.f27275f.d(str, str2, this.f27295a);
                    }
                } else {
                    a.this.f27282o.post(new RunnableC0257a(campaignEx, copyOnWriteArrayList, str, str2, str3));
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$b$a, reason: collision with other inner class name */
        public class RunnableC0257a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignEx f27301a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CopyOnWriteArrayList f27302b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27303c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f27304d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f27305e;

            public RunnableC0257a(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str, String str2, String str3) {
                this.f27301a = campaignEx;
                this.f27302b = copyOnWriteArrayList;
                this.f27303c = str;
                this.f27304d = str2;
                this.f27305e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mbridge.msdk.reward.adapter.b.b().a(a.this.f27292y, a.this.f27282o, a.this.f27287t, a.this.f27288u, null, this.f27301a.getRewardTemplateMode().e(), a.this.f27283p, b.this.f27296b, this.f27302b, H5DownLoadManager.getInstance().getH5ResAddress(this.f27301a.getRewardTemplateMode().e()), this.f27303c, this.f27304d, this.f27305e, this.f27301a.getRequestIdNotice(), a.this.f27272c, new C0258a());
            }

            /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$b$a$a, reason: collision with other inner class name */
            public class C0258a implements b.o {
                public C0258a() {
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, String str4, String str5, a.C0301a c0301a) {
                    RunnableC0257a runnableC0257a = RunnableC0257a.this;
                    b bVar = b.this;
                    com.mbridge.msdk.reward.adapter.c cVar = bVar.f27298d;
                    if (cVar != null && cVar.a(runnableC0257a.f27302b, bVar.f27297c, bVar.f27299e)) {
                        if (a.this.f27275f == null || a.this.f27267Y) {
                            return;
                        }
                        a.this.f27267Y = true;
                        RunnableC0257a runnableC0257a2 = RunnableC0257a.this;
                        a.this.a(runnableC0257a2.f27302b);
                        a.this.f27275f.d(str2, str3, b.this.f27295a);
                        return;
                    }
                    a aVar = a.this;
                    aVar.c(str3, (List<CampaignEx>) aVar.f27262T);
                    if (a.this.f27275f == null || a.this.f27266X) {
                        return;
                    }
                    a.this.f27266X = true;
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                    b bVar2 = b.this;
                    if (bVar2.f27295a == null) {
                        bVar2.f27295a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    RunnableC0257a runnableC0257a3 = RunnableC0257a.this;
                    b.this.f27295a.b(runnableC0257a3.f27302b);
                    b.this.f27295a.a(bVarA);
                    a.this.f27275f.b(bVarA, b.this.f27295a);
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, a.C0301a c0301a, com.mbridge.msdk.foundation.error.b bVar) {
                    RunnableC0257a runnableC0257a = RunnableC0257a.this;
                    a aVar = a.this;
                    aVar.c(runnableC0257a.f27304d, (List<CampaignEx>) aVar.f27262T);
                    if (a.this.f27275f == null || a.this.f27266X) {
                        return;
                    }
                    a.this.f27266X = true;
                    bVar.c("errorCode: 3301 errorMessage: temp preload failed");
                    b bVar2 = b.this;
                    if (bVar2.f27295a == null) {
                        bVar2.f27295a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    b bVar3 = b.this;
                    bVar3.f27295a.b(a.this.f27261S);
                    b.this.f27295a.a(bVar);
                    a.this.f27275f.b(bVar, b.this.f27295a);
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$b$b, reason: collision with other inner class name */
        public class RunnableC0259b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f27308a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f27309b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f27310c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ CopyOnWriteArrayList f27311d;

            public RunnableC0259b(String str, String str2, String str3, CopyOnWriteArrayList copyOnWriteArrayList) {
                this.f27308a = str;
                this.f27309b = str2;
                this.f27310c = str3;
                this.f27311d = copyOnWriteArrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mbridge.msdk.reward.adapter.b.b().a(a.this.f27292y, a.this.f27282o, a.this.f27287t, a.this.f27288u, this.f27308a, b.this.f27296b.getRequestIdNotice(), this.f27309b, this.f27310c, b.this.f27296b.getCMPTEntryUrl(), a.this.f27283p, b.this.f27296b, this.f27311d, H5DownLoadManager.getInstance().getH5ResAddress(b.this.f27296b.getCMPTEntryUrl()), this.f27310c, a.this.f27272c, new C0260a(), true);
            }

            /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$b$b$a, reason: collision with other inner class name */
            public class C0260a implements b.o {
                public C0260a() {
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, String str4, String str5, a.C0301a c0301a) {
                    RunnableC0259b runnableC0259b = RunnableC0259b.this;
                    b bVar = b.this;
                    com.mbridge.msdk.reward.adapter.c cVar = bVar.f27298d;
                    if (cVar != null && cVar.a(runnableC0259b.f27311d, bVar.f27297c, bVar.f27299e)) {
                        if (a.this.f27275f == null || a.this.f27267Y) {
                            return;
                        }
                        a.this.f27267Y = true;
                        p0.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                        RunnableC0259b runnableC0259b2 = RunnableC0259b.this;
                        a.this.a(runnableC0259b2.f27311d);
                        RunnableC0259b runnableC0259b3 = RunnableC0259b.this;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = b.this.f27295a;
                        if (cVar2 != null) {
                            cVar2.b(runnableC0259b3.f27311d);
                        }
                        a.this.f27275f.d(str2, str3, b.this.f27295a);
                        return;
                    }
                    a aVar = a.this;
                    aVar.c(str3, (List<CampaignEx>) aVar.f27262T);
                    if (a.this.f27275f == null || a.this.f27266X) {
                        return;
                    }
                    a.this.f27266X = true;
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3504 errorMessage: tpl temp preload success but isReady false");
                    b bVar2 = b.this;
                    if (bVar2.f27295a == null) {
                        bVar2.f27295a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    b.this.f27295a.a(bVarA);
                    RunnableC0259b runnableC0259b4 = RunnableC0259b.this;
                    b.this.f27295a.b(runnableC0259b4.f27311d);
                    a.this.f27275f.b(bVarA, b.this.f27295a);
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, a.C0301a c0301a, com.mbridge.msdk.foundation.error.b bVar) {
                    RunnableC0259b runnableC0259b = RunnableC0259b.this;
                    a aVar = a.this;
                    aVar.c(runnableC0259b.f27310c, (List<CampaignEx>) aVar.f27262T);
                    if (a.this.f27275f == null || a.this.f27266X) {
                        return;
                    }
                    a.this.f27266X = true;
                    if (bVar != null) {
                        bVar.c("errorCode: 3302 errorMessage: tpl preload failed");
                    }
                    b bVar2 = b.this;
                    if (bVar2.f27295a == null) {
                        bVar2.f27295a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    RunnableC0259b runnableC0259b2 = RunnableC0259b.this;
                    b.this.f27295a.b(runnableC0259b2.f27311d);
                    b.this.f27295a.a(bVar);
                    a.this.f27275f.b(bVar, b.this.f27295a);
                }
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.b.h
        public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar) {
            a.this.f27263U = false;
            a aVar = a.this;
            aVar.c(aVar.f27277h, (List<CampaignEx>) a.this.f27262T);
            if (a.this.f27275f == null || a.this.f27266X) {
                return;
            }
            a.this.f27266X = true;
            if (this.f27295a == null) {
                this.f27295a = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.f27295a.b(copyOnWriteArrayList);
            if (bVar != null) {
                bVar.c("errorCode: 3201 errorMessage: campaign resource download failed");
            }
            this.f27295a.a(bVar);
            a.this.f27275f.b(bVar, this.f27295a);
        }
    }

    public boolean c(boolean z3) {
        boolean zA;
        try {
            if (c()) {
                if (!z3) {
                    return false;
                }
                d("is_ready_start", "over cap check error");
                com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 10);
                cVar.a("m_offer_ready", eVar);
                a(false, cVar, (List<CampaignEx>) this.f27271b.h());
                return false;
            }
            if (this.f27288u) {
                try {
                    zA = a(z3);
                } catch (Exception e2) {
                    if (!MBridgeConstans.DEBUG) {
                        return false;
                    }
                    p0.b("RewardVideoController", e2.getMessage());
                    return false;
                }
            } else {
                zA = d();
            }
            return zA;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            p0.b("RewardVideoController", th.getMessage());
            return false;
        }
    }

    public void a(int i7, int i9, int i10) {
        this.f27284q = i7;
        this.f27285r = i9;
        if (i9 == com.mbridge.msdk.foundation.same.a.f25461K) {
            this.f27286s = i10 < 0 ? 5 : i10;
        }
        if (i9 == com.mbridge.msdk.foundation.same.a.f25460J) {
            this.f27286s = i10 < 0 ? 80 : i10;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ivRewardEnable", 1);
            jSONObject.put("ivRewardMode", i7 == com.mbridge.msdk.foundation.same.a.H ? 0 : 1);
            jSONObject.put("ivRewardPlayValueMode", i9 == com.mbridge.msdk.foundation.same.a.f25460J ? 0 : 1);
            jSONObject.put("ivRewardPlayValue", i10);
            com.mbridge.msdk.setting.h.b().i(this.f27277h, jSONObject.toString());
        } catch (Exception unused) {
            p0.b("RewardVideoController", "setIVRewardEnable to SP was ERROR");
        }
    }

    private void b(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f27275f != null) {
            String strB = com.mbridge.msdk.foundation.error.a.b(880001, "");
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880001, "");
            if (cVar != null) {
                cVar.a(bVarA);
                cVar.b(true);
            }
            this.f27275f.a(strB, cVar);
        }
    }

    private boolean c() {
        try {
            if (this.f27253K == null) {
                this.f27253K = com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d());
            }
            com.mbridge.msdk.foundation.db.h hVarA = com.mbridge.msdk.foundation.db.h.a(this.f27253K);
            if (this.f27272c == null) {
                this.f27272c = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f27277h, this.f27287t);
            }
            int iK = this.f27272c.k();
            if (hVarA != null) {
                if (hVarA.a(this.f27277h, iK)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
            p0.b("RewardVideoController", "cap check error");
        }
        return false;
    }

    public static void a(String str, int i7) {
        try {
            if (f27241d0 == null || !z0.b(str)) {
                return;
            }
            f27241d0.put(str, Integer.valueOf(i7));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoController", e2.getMessage());
            }
        }
    }

    private CopyOnWriteArrayList<CampaignEx> b(String str, List<CampaignEx> list) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    int vcn = 1;
                    for (CampaignEx campaignEx : list) {
                        if (campaignEx != null) {
                            if (campaignEx.getVcn() > vcn) {
                                vcn = campaignEx.getVcn();
                            }
                            if (campaignEx.getTokenRule() == 1) {
                                String requestId = campaignEx.getRequestId();
                                if (!TextUtils.isEmpty(requestId)) {
                                    if (linkedHashMap.containsKey(requestId)) {
                                        List list2 = (List) linkedHashMap.get(requestId);
                                        if (list2 != null) {
                                            list2.add(campaignEx);
                                        }
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(campaignEx);
                                        linkedHashMap.put(requestId, arrayList);
                                    }
                                }
                            } else {
                                String requestId2 = campaignEx.getRequestId();
                                if (!TextUtils.isEmpty(requestId2)) {
                                    if (linkedHashMap2.containsKey(requestId2)) {
                                        List list3 = (List) linkedHashMap2.get(requestId2);
                                        if (list3 != null) {
                                            list3.add(campaignEx);
                                        }
                                    } else {
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(campaignEx);
                                        linkedHashMap2.put(requestId2, arrayList2);
                                    }
                                }
                            }
                        }
                    }
                    if (linkedHashMap2.size() + linkedHashMap.size() >= vcn && linkedHashMap.size() > 0 && linkedHashMap.entrySet() != null && linkedHashMap.entrySet().iterator() != null && linkedHashMap.entrySet().iterator().next() != null && ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue() != null) {
                        copyOnWriteArrayList.addAll((Collection) ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue());
                        com.mbridge.msdk.foundation.same.buffer.b.a(this.f27277h, str, vcn);
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e2.getMessage());
                }
            }
        }
        return copyOnWriteArrayList;
    }

    public static void a(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (concurrentHashMap = f27242e0) == null || concurrentHashMap.containsKey(str)) {
            return;
        }
        f27242e0.put(str, str2);
    }

    public void a() {
        try {
            String str = "";
            MBridgeIds mBridgeIds = this.f27278i;
            if (mBridgeIds != null) {
                if (!this.f27246C) {
                    mBridgeIds.setBidToken("");
                    return;
                }
                String strM = m();
                if (TextUtils.isEmpty(strM)) {
                    return;
                }
                ConcurrentHashMap<String, String> concurrentHashMap = f27242e0;
                if (concurrentHashMap != null && concurrentHashMap.containsKey(strM) && !TextUtils.isEmpty(f27242e0.get(strM))) {
                    str = f27242e0.get(strM);
                }
                this.f27278i.setBidToken(str);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(InterVideoOutListener interVideoOutListener) {
        this.f27274e = interVideoOutListener;
        this.f27275f = new h(this, interVideoOutListener, this.f27282o, this.f27277h, null);
    }

    public void a(boolean z3, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        a(z3, "", eVar);
    }

    public void a(boolean z3, String str, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVarB = b(z3, str, eVar);
        this.f27293z = str;
        if (this.f27275f == null) {
            this.f27275f = new h(this, null, this.f27282o, this.f27277h, null);
        }
        if (this.f27275f != null && this.f27275f.a() == 1) {
            a(z3, cVarB);
            return;
        }
        this.f27270a0 = 1;
        if (this.f27275f != null && this.f27275f.a() == 3) {
            this.f27254L = false;
        } else {
            this.f27254L = true;
            if (this.f27275f != null) {
                this.f27275f.a(1);
            }
        }
        this.f27291x = z3;
        this.f27282o.removeMessages(1001001);
        this.f27257O = false;
        this.f27256N = false;
        this.f27258P = false;
        this.f27259Q = false;
        x();
        w();
        com.mbridge.msdk.reward.adapter.b.b().c();
        try {
            if (TextUtils.isEmpty(str)) {
                if (this.f27287t) {
                    com.mbridge.msdk.timer.b.getInstance().addInterstitialList(this.f27279l, this.f27277h);
                } else {
                    com.mbridge.msdk.timer.b.getInstance().addRewardList(this.f27279l, this.f27277h);
                }
            }
            if (this.f27288u && TextUtils.isEmpty(str)) {
                a(cVarB);
                return;
            }
            if (com.mbridge.msdk.system.a.map == null) {
                b(cVarB);
                return;
            }
            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.f27277h);
            this.f27272c = cVarC;
            if (cVarC == null) {
                this.f27252J = com.mbridge.msdk.foundation.controller.c.m().b();
                com.mbridge.msdk.videocommon.setting.b.b().a(this.f27252J, com.mbridge.msdk.foundation.controller.c.m().c(), this.f27277h, new C0256a());
                this.f27272c = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f27277h, this.f27287t);
            }
            if (!TextUtils.isEmpty(this.f27279l)) {
                this.f27272c.f(this.f27279l);
            }
            int iN = this.f27272c.n() * 1000;
            if (this.f27282o != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1001002;
                if (cVarB != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("metrics_data_lrid", cVarB.o());
                    messageObtain.setData(bundle);
                }
                this.f27282o.sendMessageDelayed(messageObtain, iN);
            }
            this.f27251I = this.f27272c.z();
            try {
                a(z3, str, cVarB);
            } catch (Exception e2) {
                if (this.f27275f != null) {
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, "load exception");
                    if (cVarB != null) {
                        cVarB.a(bVarA);
                        cVarB.b(true);
                    }
                    this.f27275f.a(bVarA, cVarB);
                }
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e2.getMessage());
                }
            }
        } catch (Exception e10) {
            if (this.f27275f != null) {
                com.mbridge.msdk.foundation.error.b bVarA2 = com.mbridge.msdk.foundation.error.a.a(880001, "");
                if (cVarB != null) {
                    cVarB.a(bVarA2);
                    cVarB.b(true);
                }
                this.f27275f.a(bVarA2, cVarB);
            }
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoController", e10.getMessage());
            }
        }
    }

    private boolean b(String str, String str2) {
        try {
            com.mbridge.msdk.reward.adapter.c cVar = this.f27271b;
            if (cVar == null || !str.equals(cVar.j())) {
                com.mbridge.msdk.reward.adapter.c cVar2 = new com.mbridge.msdk.reward.adapter.c(this.f27269a, this.f27279l, str);
                this.f27271b = cVar2;
                cVar2.d(this.f27287t);
                this.f27271b.e(this.f27288u);
            }
            this.f27271b.a(this.f27283p);
            this.f27271b.a(this.f27272c);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoController", e2.getMessage());
            }
        }
        List<CampaignEx> listB = com.mbridge.msdk.videocommon.cache.a.a().b(str, 1, this.f27288u);
        this.f27262T = com.mbridge.msdk.videocommon.cache.a.a().a(str, 1, this.f27288u);
        if (listB != null && listB.size() > 0) {
            com.mbridge.msdk.videocommon.cache.a.a().a(str, listB, str2);
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f27261S;
            if (copyOnWriteArrayList == null) {
                this.f27261S = new CopyOnWriteArrayList<>();
            } else {
                copyOnWriteArrayList.clear();
            }
            for (CampaignEx campaignEx : listB) {
                campaignEx.setLocalRequestId(str2);
                this.f27261S.add(campaignEx);
            }
            a(this.f27261S);
            return true;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f27261S;
        if (copyOnWriteArrayList2 == null) {
            return false;
        }
        copyOnWriteArrayList2.clear();
        return false;
    }

    public void b(boolean z3, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(cVar);
        String str2 = cVarA.o() + "label_second";
        cVarA.i(str2);
        com.mbridge.msdk.foundation.same.report.metrics.d.b().c().put(str2, cVarA);
        try {
            com.mbridge.msdk.reward.adapter.c cVar2 = this.f27271b;
            if (cVar2 == null || !this.f27277h.equals(cVar2.j())) {
                com.mbridge.msdk.reward.adapter.c cVar3 = new com.mbridge.msdk.reward.adapter.c(this.f27269a, this.f27279l, this.f27277h);
                this.f27271b = cVar3;
                cVar3.d(this.f27287t);
                this.f27271b.e(this.f27288u);
            }
            if (this.f27287t) {
                this.f27271b.a(this.f27284q, this.f27285r, this.f27286s);
            }
            if (cVarA.j() != null && !cVarA.j().isEmpty()) {
                this.f27268Z.put(cVarA.j().get(0).getId());
            }
            this.f27271b.a(this.f27283p);
            this.f27271b.a(this.f27272c);
            f fVar = new f(this.f27271b, this.f27250G, z3, str, cVarA);
            fVar.a(this.f27249F);
            this.j.a(fVar);
            this.f27271b.a(this.j);
            this.f27271b.a(1, this.f27268Z.toString());
            this.f27271b.a(this.f27250G, this.f27249F, z3, str, this.f27292y, cVarA);
            this.f27282o.postDelayed(fVar, this.f27249F * 1000);
        } catch (Exception e2) {
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, e2.getMessage());
            cVarA.a(bVarA);
            cVarA.b(true);
            a(bVarA, cVarA);
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoController", e2.getMessage());
            }
        }
    }

    private void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f27275f != null) {
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880035, "");
            if (cVar != null) {
                cVar.a(bVarA);
                cVar.b(true);
            }
            this.f27275f.a("bidToken is empty", cVar);
        }
    }

    private boolean b() {
        if (this.f27271b == null) {
            f();
        }
        List<com.mbridge.msdk.foundation.entity.c> listA = com.mbridge.msdk.videocommon.cache.a.a().a(this.f27277h);
        if (listA == null || listA.size() <= 0) {
            return false;
        }
        for (com.mbridge.msdk.foundation.entity.c cVar : listA) {
            if (cVar != null) {
                this.f27271b.c(cVar.a());
                this.f27271b.b(cVar.d());
                if (this.f27271b.m()) {
                    return true;
                }
                com.mbridge.msdk.videocommon.cache.a.a().d(this.f27277h, cVar.a());
            }
        }
        return false;
    }

    private void a(boolean z3, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (!this.f27291x) {
            if (z3) {
                this.f27291x = z3;
            }
        } else if (z3) {
            String strB = com.mbridge.msdk.foundation.error.a.b(880016, "errorCode: 3501 errorMessage: current unit is loading");
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880016, "errorCode: 3501 errorMessage: current unit is loading");
            if (cVar != null) {
                cVar.a(bVarA);
                cVar.b(true);
            }
            this.f27275f.b(strB, cVar);
        }
    }

    private void b(boolean z3) {
        List<String> listE;
        if (z3) {
            try {
                com.mbridge.msdk.foundation.db.e eVarA = com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(this.f27269a));
                if (eVarA != null && (listE = eVarA.e(this.f27277h)) != null && listE.size() > 0) {
                    Iterator<String> it = listE.iterator();
                    while (it.hasNext()) {
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().d(it.next());
                    }
                }
                LinkedHashMap<String, com.mbridge.msdk.foundation.same.report.metrics.c> linkedHashMapC = com.mbridge.msdk.foundation.same.report.metrics.d.b().c();
                if (linkedHashMapC == null || linkedHashMapC.size() <= 0) {
                    return;
                }
                Iterator<Map.Entry<String, com.mbridge.msdk.foundation.same.report.metrics.c>> it2 = linkedHashMapC.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry<String, com.mbridge.msdk.foundation.same.report.metrics.c> next = it2.next();
                    if (next != null && next.getValue().z()) {
                        it2.remove();
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private void a(boolean z3, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.reward.candidate.a aVar;
        com.mbridge.msdk.reward.candidate.a aVar2;
        if (this.f27275f != null) {
            if (!this.f27288u) {
                this.f27260R = b(this.f27277h, cVar.o());
                if (this.f27260R) {
                    if (!c()) {
                        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f27261S;
                        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                            return;
                        }
                        try {
                            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                            eVar.a("cache", 1);
                            cVar.a("2000127", eVar);
                            cVar.a("2000048", eVar);
                            cVar.a(copyOnWriteArrayList);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                p0.b("RewardVideoController", e2.getMessage());
                            }
                        }
                        this.f27275f.b(this.f27279l, this.f27277h, cVar);
                        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
                        this.f27275f.a(this.f27288u);
                        com.mbridge.msdk.reward.adapter.c cVar2 = this.f27271b;
                        if (cVar2 != null && cVar2.a(copyOnWriteArrayList, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
                            a(copyOnWriteArrayList);
                            this.f27275f.d(this.f27279l, this.f27277h, cVar);
                        } else {
                            a(copyOnWriteArrayList, this.f27271b);
                        }
                        if (this.f27254L) {
                            com.mbridge.msdk.reward.adapter.c cVar3 = this.f27271b;
                            if (cVar3 != null) {
                                cVar3.c(this.f27261S);
                            }
                            a(this.f27251I, z3, str, cVar);
                            return;
                        }
                        return;
                    }
                    p0.a("RewardVideoController", "非BID，本地存在可用的缓存，超过上限");
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f27261S;
                    if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0) {
                        Iterator<CampaignEx> it = this.f27261S.iterator();
                        while (it.hasNext()) {
                            com.mbridge.msdk.videocommon.cache.a.a().a(it.next(), this.f27277h);
                        }
                    }
                    com.mbridge.msdk.reward.adapter.c cVar4 = this.f27271b;
                    if (cVar4 != null) {
                        cVar4.c(this.f27261S);
                    }
                    if (z3) {
                        if (this.f27275f != null) {
                            String strB = com.mbridge.msdk.foundation.error.a.b(880019, "");
                            cVar.a(com.mbridge.msdk.foundation.error.a.a(880019, ""));
                            cVar.b(true);
                            this.f27275f.a(strB, cVar);
                            return;
                        }
                        return;
                    }
                    this.f27260R = false;
                    this.f27275f.a(this.f27288u);
                    a(this.f27251I, z3, str, cVar);
                    return;
                }
                if (!c()) {
                    this.f27260R = false;
                    com.mbridge.msdk.reward.adapter.c cVar5 = this.f27271b;
                    if (cVar5 != null) {
                        cVar5.c(this.f27261S);
                    }
                    this.f27275f.a(this.f27288u);
                    a(this.f27251I, z3, str, cVar);
                    return;
                }
                if (z3) {
                    if (this.f27275f != null) {
                        String strB2 = com.mbridge.msdk.foundation.error.a.b(880019, "");
                        cVar.a(com.mbridge.msdk.foundation.error.a.a(880019, ""));
                        cVar.b(true);
                        this.f27275f.a(strB2, cVar);
                        return;
                    }
                    return;
                }
                this.f27260R = false;
                com.mbridge.msdk.reward.adapter.c cVar6 = this.f27271b;
                if (cVar6 != null) {
                    cVar6.c(this.f27261S);
                }
                this.f27275f.a(this.f27288u);
                a(this.f27251I, z3, str, cVar);
                return;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.cache.a.a().b(this.f27277h, 1, this.f27288u, "");
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB2 = null;
            if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
                if (!c()) {
                    if (this.f27271b == null) {
                        f();
                    }
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListA = a(str, copyOnWriteArrayListB);
                    if (copyOnWriteArrayListA != null && copyOnWriteArrayListA.size() > 0) {
                        a(copyOnWriteArrayListA, str, cVar);
                        return;
                    }
                    try {
                        com.mbridge.msdk.reward.candidate.a aVar3 = new com.mbridge.msdk.reward.candidate.a(this.f27277h, this.f27287t);
                        com.mbridge.msdk.foundation.cache.c cVar7 = new com.mbridge.msdk.foundation.cache.c();
                        if (aVar3.a(str)) {
                            aVar2 = aVar3;
                            cVar7 = aVar3.a(str, cVar, (CampaignEx) null, new com.mbridge.msdk.foundation.error.b(880038), 1, this.f27271b);
                            if (cVar7 != null && cVar7.g() == com.mbridge.msdk.foundation.cache.c.f25119l && cVar7.c() != null && cVar7.c().size() > 0 && this.f27271b != null) {
                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListC = cVar7.c();
                                ArrayList arrayList = new ArrayList();
                                Iterator<CampaignEx> it2 = copyOnWriteArrayListB.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    CampaignEx next = it2.next();
                                    if (next != null) {
                                        String requestId = next.getRequestId();
                                        if (!TextUtils.isEmpty(requestId)) {
                                            for (int i7 = 0; i7 < copyOnWriteArrayListC.size(); i7++) {
                                                CampaignEx campaignEx2 = copyOnWriteArrayListC.get(i7);
                                                if (campaignEx2 != null) {
                                                    if (requestId.equals(campaignEx2.getRequestId())) {
                                                        break;
                                                    } else if (i7 == copyOnWriteArrayListC.size() - 1) {
                                                        arrayList.add(next);
                                                    }
                                                }
                                            }
                                            if (copyOnWriteArrayListC.size() == 0) {
                                                arrayList.add(next);
                                            }
                                        }
                                    }
                                }
                                this.f27271b.c(arrayList);
                                this.f27271b.a(cVar7.c(), false, true, true);
                                copyOnWriteArrayListB2 = new CopyOnWriteArrayList<>(cVar7.c());
                            }
                        } else {
                            aVar2 = aVar3;
                            copyOnWriteArrayListB2 = b(str, copyOnWriteArrayListB);
                            if (copyOnWriteArrayListB2.size() > 0) {
                                com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str, copyOnWriteArrayListB2);
                            }
                            cVar7.d("cb is closed");
                            cVar7.a(com.mbridge.msdk.foundation.cache.c.k);
                        }
                        aVar2.a(cVar, str, cVar7, (List<a.b>) null, (JSONObject) null, 1);
                        if (copyOnWriteArrayListB2 != null && copyOnWriteArrayListB2.size() > 0) {
                            a(copyOnWriteArrayListB2, str, cVar);
                            if (this.f27271b != null && !aVar2.a(str)) {
                                this.f27271b.c(copyOnWriteArrayListB2);
                            }
                        }
                    } catch (Exception e10) {
                        if (MBridgeConstans.DEBUG) {
                            p0.b("RewardVideoController", e10.getMessage());
                        }
                    }
                    this.f27260R = false;
                    this.f27275f.a(this.f27288u);
                    a(this.f27251I, z3, str, cVar);
                    return;
                }
                com.mbridge.msdk.videocommon.cache.a.a().b(this.f27277h, str);
                if (!z3 || this.f27275f == null) {
                    return;
                }
                String strB3 = com.mbridge.msdk.foundation.error.a.b(880019, "");
                com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880019, "");
                if (cVar != null) {
                    cVar.a(bVarA);
                    cVar.b(true);
                }
                this.f27275f.a(strB3, cVar);
                return;
            }
            if (!c()) {
                try {
                    com.mbridge.msdk.reward.candidate.a aVar4 = new com.mbridge.msdk.reward.candidate.a(this.f27277h, this.f27287t);
                    com.mbridge.msdk.foundation.cache.c cVar8 = new com.mbridge.msdk.foundation.cache.c();
                    if (aVar4.a(str)) {
                        if (this.f27271b == null) {
                            com.mbridge.msdk.reward.adapter.c cVar9 = new com.mbridge.msdk.reward.adapter.c(this.f27269a, this.f27279l, this.f27277h);
                            this.f27271b = cVar9;
                            cVar9.d(this.f27287t);
                            this.f27271b.e(this.f27288u);
                            if (this.f27287t) {
                                this.f27271b.a(this.f27284q, this.f27285r, this.f27286s);
                            }
                            this.f27271b.a(this.f27283p);
                            this.f27271b.a(this.f27272c);
                        }
                        aVar = aVar4;
                        cVar8 = aVar4.a(str, cVar, (CampaignEx) null, new com.mbridge.msdk.foundation.error.b(880038), 1, this.f27271b);
                        if (cVar8 != null && cVar8.g() == com.mbridge.msdk.foundation.cache.c.f25119l && cVar8.c() != null && cVar8.c().size() > 0 && this.f27271b != null) {
                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListC2 = cVar8.c();
                            if (copyOnWriteArrayListB != null) {
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<CampaignEx> it3 = copyOnWriteArrayListB.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    CampaignEx next2 = it3.next();
                                    if (next2 != null) {
                                        String requestId2 = next2.getRequestId();
                                        if (!TextUtils.isEmpty(requestId2)) {
                                            for (int i9 = 0; i9 < copyOnWriteArrayListC2.size(); i9++) {
                                                CampaignEx campaignEx3 = copyOnWriteArrayListC2.get(i9);
                                                if (campaignEx3 != null) {
                                                    if (requestId2.equals(campaignEx3.getRequestId())) {
                                                        break;
                                                    } else if (i9 == copyOnWriteArrayListC2.size() - 1) {
                                                        arrayList2.add(next2);
                                                    }
                                                }
                                            }
                                            if (copyOnWriteArrayListC2.size() == 0) {
                                                arrayList2.add(next2);
                                            }
                                        }
                                    }
                                }
                                this.f27271b.c(arrayList2);
                            }
                            this.f27271b.a(cVar8.c(), false, true, true);
                            copyOnWriteArrayListB2 = new CopyOnWriteArrayList<>(cVar8.c());
                        }
                    } else {
                        aVar = aVar4;
                        copyOnWriteArrayListB2 = b(str, copyOnWriteArrayListB);
                        if (copyOnWriteArrayListB2.size() > 0) {
                            com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str, copyOnWriteArrayListB2);
                        }
                        cVar8.d("cb is closed 2");
                        cVar8.a(com.mbridge.msdk.foundation.cache.c.k);
                    }
                    aVar.a(cVar, str, cVar8, (List<a.b>) null, (JSONObject) null, 1);
                    if (copyOnWriteArrayListB2 != null && copyOnWriteArrayListB2.size() > 0) {
                        a(copyOnWriteArrayListB2, str, cVar);
                        if (this.f27271b != null && !aVar.a(str)) {
                            this.f27271b.c(copyOnWriteArrayListB2);
                        }
                    }
                } catch (Exception e11) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RewardVideoController", e11.getMessage());
                    }
                }
                this.f27260R = false;
                this.f27275f.a(this.f27288u);
                a(this.f27251I, z3, str, cVar);
                return;
            }
            com.mbridge.msdk.videocommon.cache.a.a().b(this.f27277h, str);
            if (!z3 || this.f27275f == null) {
                return;
            }
            String strB4 = com.mbridge.msdk.foundation.error.a.b(880019, "");
            com.mbridge.msdk.foundation.error.b bVarA2 = com.mbridge.msdk.foundation.error.a.a(880019, "");
            if (cVar != null) {
                cVar.a(bVarA2);
                cVar.b(true);
            }
            this.f27275f.a(strB4, cVar);
        }
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("cache", 1);
            cVar.a("2000127", eVar);
            cVar.a("2000048", eVar);
            cVar.a(copyOnWriteArrayList);
        } catch (Exception e2) {
            p0.b("RewardVideoController", e2.getMessage());
        }
        this.f27260R = true;
        this.f27275f.a(this.f27288u);
        this.f27275f.b(this.f27279l, this.f27277h, cVar);
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        a(campaignEx.getRequestId(), str);
        com.mbridge.msdk.reward.adapter.c cVar2 = this.f27271b;
        if (cVar2 != null && cVar2.a(copyOnWriteArrayList, true ^ TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
            a(copyOnWriteArrayList);
            this.f27275f.d(this.f27279l, this.f27277h, cVar);
        } else {
            a(copyOnWriteArrayList, this.f27271b);
        }
    }

    private CopyOnWriteArrayList<CampaignEx> a(String str, List<CampaignEx> list) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (list != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            for (CampaignEx campaignEx : list) {
                if (campaignEx != null && str.equals(campaignEx.getBidToken())) {
                    copyOnWriteArrayList.add(campaignEx);
                }
            }
        }
        return copyOnWriteArrayList;
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.reward.adapter.c cVar) {
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        boolean zIsEmpty = TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        boolean z3 = !zIsEmpty;
        int nscpt = campaignEx.getNscpt();
        this.f27263U = false;
        this.f27264V = false;
        this.f27265W = false;
        this.f27266X = false;
        this.f27267Y = false;
        com.mbridge.msdk.reward.adapter.b.b().a(this.f27269a, z3, nscpt, this.f27288u, this.f27287t ? 287 : 94, this.f27279l, this.f27277h, campaignEx.getRequestId(), copyOnWriteArrayList, new b(campaignEx, z3, cVar, nscpt), new c(campaignEx, copyOnWriteArrayList, z3, nscpt));
        if (zIsEmpty) {
            return;
        }
        com.mbridge.msdk.reward.adapter.b.b().a(this.f27269a, campaignEx, this.f27279l, this.f27277h, campaignEx.getRequestId(), new d(campaignEx, copyOnWriteArrayList, cVar, z3, nscpt));
    }

    private void a(Queue<Integer> queue, boolean z3, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        Integer numPoll;
        try {
            this.f27249F = 25;
            this.f27250G = 1;
            if (queue != null && queue.size() > 0 && (numPoll = queue.poll()) != null) {
                this.f27249F = numPoll.intValue();
            }
            try {
                a(this.f27250G, this.f27249F, z3, str, cVar);
            } catch (Exception e2) {
                com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, "load mv api error:" + e2.getMessage());
                if (cVar != null) {
                    cVar.a(bVarA);
                    cVar.b(true);
                }
                a(bVarA, cVar);
                if (MBridgeConstans.DEBUG) {
                    p0.b("RewardVideoController", e2.getMessage());
                }
            }
        } catch (Exception e10) {
            com.mbridge.msdk.foundation.error.b bVarA2 = com.mbridge.msdk.foundation.error.a.a(880020, "load mv api error:" + e10.getMessage());
            if (cVar != null) {
                cVar.a(bVarA2);
                cVar.b(true);
            }
            a(bVarA2, cVar);
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoController", e10.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f27275f != null) {
            this.f27259Q = true;
            this.f27275f.a(bVar, cVar);
        }
    }

    public void a(int i7, int i9, boolean z3, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        try {
            com.mbridge.msdk.reward.adapter.c cVar2 = this.f27271b;
            if (cVar2 == null || !this.f27277h.equals(cVar2.j())) {
                com.mbridge.msdk.reward.adapter.c cVar3 = new com.mbridge.msdk.reward.adapter.c(this.f27269a, this.f27279l, this.f27277h);
                this.f27271b = cVar3;
                cVar3.d(this.f27287t);
                this.f27271b.e(this.f27288u);
            }
            if (this.f27287t) {
                this.f27271b.a(this.f27284q, this.f27285r, this.f27286s);
            }
            this.H = new ArrayList();
            this.f27271b.a(this.f27283p);
            this.f27271b.a(this.f27272c);
            f fVar = new f(this.f27271b, i7, z3, str, cVar);
            fVar.a(i9);
            g gVar = new g(this.f27271b, z3);
            this.j = gVar;
            gVar.a(fVar);
            this.f27271b.a(this.j);
            this.f27271b.a(0, "");
            this.f27271b.a(new j());
            this.f27271b.a(i7, i9, z3, str, this.f27292y, cVar);
            this.f27282o.postDelayed(fVar, i9 * 1000);
        } catch (Exception e2) {
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, e2.getMessage());
            if (cVar != null) {
                cVar.a(bVarA);
                cVar.b(true);
            }
            a(bVarA, cVar);
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoController", e2.getMessage());
            }
        }
    }

    private void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.videocommon.setting.c cVar2;
        com.mbridge.msdk.videocommon.setting.c cVar3;
        boolean zL;
        boolean zM;
        try {
            if (this.f27271b == null) {
                f();
            }
            if (this.f27271b != null) {
                p0.b("RewardVideoController", "controller 819");
                if (this.f27288u) {
                    zL = a(false);
                } else {
                    zL = this.f27271b.l();
                }
                C0256a c0256a = null;
                if (zL) {
                    p0.c("RewardVideoController", "invoke adapter show isReady");
                    i iVar = new i(this, this, this.f27282o, c0256a);
                    f27243f0.put(this.f27277h, iVar);
                    this.f27271b.a(iVar, str, this.f27276g, this.f27283p, this.k, cVar);
                    this.f27248E = false;
                    return;
                }
                if (this.f27288u) {
                    zM = b();
                } else {
                    zM = this.f27271b.m();
                }
                if (zM) {
                    p0.c("RewardVideoController", "invoke adapter show isSpareOfferReady");
                    i iVar2 = new i(this, this, this.f27282o, c0256a);
                    f27243f0.put(this.f27277h, iVar2);
                    this.f27271b.a(iVar2, str, this.f27276g, this.f27283p, this.k, cVar);
                    this.f27248E = false;
                    return;
                }
            }
            this.f27248E = false;
            a("2000131", cVar, this.f27274e, "can't show because load is failed");
            if (this.f27274e != null) {
                try {
                    this.f27274e.onShowFail(cVar, this.f27278i, "can't show because load is failed");
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RewardVideoController", e2.getMessage());
                    }
                }
            }
            if (this.f27287t || this.f27288u || (cVar3 = this.f27272c) == null || !cVar3.a(4) || this.f27275f == null || this.f27275f.a() == 1 || this.f27275f.a() == 3) {
                return;
            }
            a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, 94, this.f27277h, true, 1));
        } catch (Exception e10) {
            this.f27248E = false;
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoController", e10.getLocalizedMessage());
            }
            a("2000131", cVar, this.f27274e, "show exception");
            if (this.f27274e != null) {
                try {
                    this.f27274e.onShowFail(cVar, this.f27278i, "show exception");
                } catch (Exception unused) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("RewardVideoController", e10.getMessage());
                    }
                }
            }
            if (this.f27287t || this.f27288u || (cVar2 = this.f27272c) == null || !cVar2.a(4) || this.f27275f == null || this.f27275f.a() == 1 || this.f27275f.a() == 3) {
                return;
            }
            a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, 94, this.f27277h, true, 1));
        }
    }

    private boolean a(boolean z3) {
        if (this.f27271b == null) {
            f();
        }
        List<com.mbridge.msdk.foundation.entity.c> listA = com.mbridge.msdk.videocommon.cache.a.a().a(this.f27277h);
        String str = this.f27244A;
        if (listA == null || listA.size() <= 0) {
            if (!z3) {
                return false;
            }
            d("is_ready_ctir_false", "no effective campaign list");
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar.i(str);
            cVar.g(this.f27293z);
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 8);
            cVar.a("m_offer_ready", eVar);
            a(false, cVar, (List<CampaignEx>) this.f27271b.h());
            return false;
        }
        String strD = com.mbridge.msdk.foundation.same.buffer.b.d(this.f27277h);
        boolean zA = TextUtils.isEmpty(strD) ? false : a(listA, strD, z3);
        if (z3) {
            d("is_ready_ctir_" + zA, "");
        }
        if (zA) {
            if (!z3) {
                return zA;
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar2.i(str);
            a(zA, cVar2, this.f27271b.h());
            return zA;
        }
        for (com.mbridge.msdk.foundation.entity.c cVar3 : listA) {
            if (cVar3 != null) {
                this.f27271b.c(cVar3.a());
                this.f27271b.b(cVar3.d());
                if (this.f27271b.b(z3)) {
                    cVar3.d();
                    return true;
                }
            }
        }
        return zA;
    }

    private boolean a(List<com.mbridge.msdk.foundation.entity.c> list, String str, boolean z3) {
        if (list == null) {
            return false;
        }
        for (com.mbridge.msdk.foundation.entity.c cVar : list) {
            if (cVar != null && str.equals(cVar.b())) {
                this.f27271b.c(cVar.a());
                this.f27271b.b(cVar.d());
                if (this.f27271b.l()) {
                    if (z3) {
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        cVar2.i(cVar.d());
                        a(false, cVar2, (List<CampaignEx>) this.f27271b.h());
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r11, java.lang.String r12, java.lang.String r13, com.mbridge.msdk.foundation.same.report.metrics.e r14) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(java.lang.String, java.lang.String, java.lang.String, com.mbridge.msdk.foundation.same.report.metrics.e):void");
    }

    private com.mbridge.msdk.foundation.same.report.metrics.c a(com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB;
        String currentLocalRid;
        com.mbridge.msdk.foundation.same.report.metrics.c cVar2;
        CampaignEx campaignEx;
        try {
            copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(this.f27277h);
            currentLocalRid = "";
            if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0 && (campaignEx = copyOnWriteArrayListB.get(0)) != null) {
                currentLocalRid = campaignEx.getCurrentLocalRid();
            }
            cVar2 = TextUtils.isEmpty(currentLocalRid) ? null : com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(currentLocalRid);
        } catch (Exception e2) {
            e = e2;
            cVar = null;
        }
        if (cVar2 != null) {
            cVar2.b(copyOnWriteArrayListB);
            cVar2.a("2000128", eVar);
            cVar2.i(currentLocalRid);
            cVar2.n(this.f27277h);
            com.mbridge.msdk.reward.report.metrics.a.a().a("2000128", cVar2);
            return cVar2;
        }
        cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        try {
            cVar.n(this.f27277h);
            eVar.a("metrics_data_reason", "未获取到待展示的campaign信息 本地new metricsData");
            cVar.a("2000128", eVar);
            if (TextUtils.isEmpty(currentLocalRid)) {
                cVar.i(SameMD5.getMD5(u0.d()));
            } else {
                cVar.i(currentLocalRid);
                cVar.b(copyOnWriteArrayListB);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().c().put(currentLocalRid, cVar);
            }
            com.mbridge.msdk.reward.report.metrics.a.a().a("2000128", cVar);
        } catch (Exception e10) {
            e = e10;
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoController", e.getMessage());
            }
        }
        return cVar;
    }

    public void a(List<CampaignEx> list) {
        if (list != null && list.size() > 0) {
            this.H = list;
        } else {
            this.H = new ArrayList();
        }
    }

    private String a(String str) {
        String md5 = "";
        try {
            if (TextUtils.isEmpty(str)) {
                md5 = SameMD5.getMD5(u0.d());
            }
            String[] strArrSplit = str.split("_");
            if (strArrSplit != null && strArrSplit.length >= 3) {
                md5 = strArrSplit[2];
            }
            return TextUtils.isEmpty(md5) ? SameMD5.getMD5(u0.d()) : md5;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return "";
            }
            e2.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(android.os.Message r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1f
            android.os.Bundle r3 = r3.getData()     // Catch: java.lang.Exception -> L17
            if (r3 == 0) goto L1f
            com.mbridge.msdk.foundation.same.report.metrics.d r0 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch: java.lang.Exception -> L17
            java.lang.String r1 = "metrics_data_lrid"
            java.lang.String r3 = r3.getString(r1)     // Catch: java.lang.Exception -> L17
            com.mbridge.msdk.foundation.same.report.metrics.c r3 = r0.b(r3)     // Catch: java.lang.Exception -> L17
            goto L20
        L17:
            r3 = move-exception
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L1f
            r3.printStackTrace()
        L1f:
            r3 = 0
        L20:
            if (r3 != 0) goto L27
            com.mbridge.msdk.foundation.same.report.metrics.c r3 = new com.mbridge.msdk.foundation.same.report.metrics.c
            r3.<init>()
        L27:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(android.os.Message):com.mbridge.msdk.foundation.same.report.metrics.c");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, InterVideoOutListener interVideoOutListener) {
        if (this.f27291x) {
            if (cVar == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                cVar.b(this.H);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                if (interVideoOutListener != null) {
                    eVar.a("listener_state", 1);
                } else {
                    eVar.a("listener_state", 2);
                }
                cVar.a(str, eVar);
                com.mbridge.msdk.reward.report.metrics.a.a().a(str, cVar);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, InterVideoOutListener interVideoOutListener, String str2) {
        if (cVar == null) {
            try {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                cVar.b(this.H);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        if (!TextUtils.isEmpty(str2)) {
            eVar.a("reason", str2);
        }
        if (interVideoOutListener != null) {
            eVar.a("listener_state", 1);
        } else {
            eVar.a("listener_state", 2);
        }
        cVar.a(str, eVar);
        com.mbridge.msdk.reward.report.metrics.a.a().a(str, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r5, com.mbridge.msdk.foundation.same.report.metrics.c r6) {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.same.report.metrics.c r0 = new com.mbridge.msdk.foundation.same.report.metrics.c
            r0.<init>()
            java.lang.String r1 = ""
            if (r5 == 0) goto L38
            int r2 = r5.size()     // Catch: java.lang.Exception -> L2b
            if (r2 <= 0) goto L38
            r2 = 0
            java.lang.Object r3 = r5.get(r2)     // Catch: java.lang.Exception -> L2b
            if (r3 == 0) goto L2e
            java.lang.Object r1 = r5.get(r2)     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = (com.mbridge.msdk.foundation.entity.CampaignEx) r1     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = r1.getLocalRequestId()     // Catch: java.lang.Exception -> L2b
            java.lang.Object r2 = r5.get(r2)     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2     // Catch: java.lang.Exception -> L2b
            java.lang.String r2 = r2.getNLRid()     // Catch: java.lang.Exception -> L2b
            goto L2f
        L2b:
            r5 = move-exception
            goto La2
        L2e:
            r2 = r1
        L2f:
            r0.i(r1)     // Catch: java.lang.Exception -> L2b
            r0.b(r5)     // Catch: java.lang.Exception -> L2b
            r5 = r1
            r1 = r2
            goto L39
        L38:
            r5 = r1
        L39:
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L2b
            if (r1 == 0) goto L40
            return r6
        L40:
            com.mbridge.msdk.foundation.same.report.metrics.e r6 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch: java.lang.Exception -> L2b
            r6.<init>()     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "cache"
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2b
            r6.a(r1, r3)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "hb"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2b
            r6.a(r1, r2)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "auto_load"
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2b
            r6.a(r1, r2)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "2000127"
            r0.a(r1, r6)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "2000048"
            r0.a(r1, r6)     // Catch: java.lang.Exception -> L2b
            boolean r6 = r4.f27287t     // Catch: java.lang.Exception -> L2b
            if (r6 == 0) goto L73
            r6 = 287(0x11f, float:4.02E-43)
            goto L75
        L73:
            r6 = 94
        L75:
            r0.a(r6)     // Catch: java.lang.Exception -> L2b
            java.lang.String r6 = "1"
            r0.h(r6)     // Catch: java.lang.Exception -> L2b
            java.lang.String r6 = "2"
            r0.f(r6)     // Catch: java.lang.Exception -> L2b
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L2b
            if (r6 != 0) goto La9
            com.mbridge.msdk.foundation.same.report.metrics.d r6 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch: java.lang.Exception -> L2b
            java.util.LinkedHashMap r6 = r6.c()     // Catch: java.lang.Exception -> L2b
            boolean r6 = r6.containsKey(r5)     // Catch: java.lang.Exception -> L2b
            if (r6 != 0) goto La9
            com.mbridge.msdk.foundation.same.report.metrics.d r6 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch: java.lang.Exception -> L2b
            java.util.LinkedHashMap r6 = r6.c()     // Catch: java.lang.Exception -> L2b
            r6.put(r5, r0)     // Catch: java.lang.Exception -> L2b
            goto La9
        La2:
            boolean r6 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r6 == 0) goto La9
            r5.printStackTrace()
        La9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(java.util.List, com.mbridge.msdk.foundation.same.report.metrics.c):com.mbridge.msdk.foundation.same.report.metrics.c");
    }

    private void a(boolean z3, com.mbridge.msdk.foundation.same.report.metrics.c cVar, List<CampaignEx> list) {
        if (cVar == null) {
            cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx != null) {
                cVar.i(campaignEx.getLocalRequestId());
                cVar.g(campaignEx.getBidToken());
            }
            cVar.b(list);
        }
        a(z3, cVar, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
    }

    private void a(boolean z3, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        if (eVar == null) {
            eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        }
        cVar.n(this.f27277h);
        cVar.a(this.f27287t ? 287 : 94);
        eVar.a("result", Integer.valueOf(z3 ? 1 : 2));
        eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(this.f27288u ? 1 : 0));
        cVar.a("m_offer_ready", eVar);
        com.mbridge.msdk.reward.report.metrics.a.a().a("m_offer_ready", cVar);
    }
}
