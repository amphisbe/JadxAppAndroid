package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.k;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.tracker.network.g;
import com.unity3d.services.core.fid.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class d extends com.mbridge.msdk.mbnative.controller.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f26520r = "d";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static Map<String, Map<Long, Object>> f26521s = new HashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static Map<String, Boolean> f26522t = new HashMap();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Map<String, k> f26523u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Map<String, Integer> f26524v = new HashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static Map<String, Integer> f26525w = new HashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static d f26526x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static int f26527y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static int f26528z = -2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f26529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.click.a f26530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f26531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f26532e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, Object> f26536i;
    private List<Integer> j;
    protected List<Integer> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<Integer> f26537l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f26538m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26539n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f26540o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f26541p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Queue<Integer> f26533f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Queue<Long> f26534g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f26535h = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.task.b f26542q = new com.mbridge.msdk.foundation.same.task.b(com.mbridge.msdk.foundation.controller.c.m().d());

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
        }
    }

    public class b extends com.mbridge.msdk.mbnative.service.net.b implements com.mbridge.msdk.foundation.same.task.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26545d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f26546e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f26547f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26548g;
        private Runnable j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private com.mbridge.msdk.preload.listenter.a f26551l;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<String> f26549h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f26550i = false;
        private boolean k = true;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f26553a;

            public a(CampaignUnit campaignUnit) {
                this.f26553a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z3;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (b.this.j != null) {
                    b bVar = b.this;
                    d.this.f26508a.removeCallbacks(bVar.j);
                }
                if (com.mbridge.msdk.util.b.a()) {
                    d.this.a(this.f26553a);
                }
                if (d.f26521s.containsKey("0_" + b.this.unitId)) {
                    d.f26521s.remove("0_" + b.this.unitId);
                }
                if (b.this.f26548g > 0) {
                    if (this.f26553a.ads.size() > b.this.f26548g) {
                        b bVar2 = b.this;
                        bVar2.f26545d = bVar2.f26548g;
                    } else {
                        b.this.f26545d = this.f26553a.ads.size();
                    }
                } else if (b.this.f26548g == -1) {
                    b.this.f26545d = 0;
                } else if (b.this.f26548g == -3) {
                    b.this.f26545d = this.f26553a.ads.size();
                } else if (b.this.f26548g == -2) {
                    if (this.f26553a.getTemplate() == 3) {
                        if (b.this.f26547f != 0) {
                            b bVar3 = b.this;
                            bVar3.f26545d = bVar3.f26547f;
                        }
                    } else if (b.this.f26546e != 0) {
                        b bVar4 = b.this;
                        bVar4.f26545d = bVar4.f26546e;
                    }
                    if (b.this.f26545d <= 0) {
                        b.this.f26545d = ((Integer) d.f26524v.get(b.this.unitId)).intValue();
                    }
                }
                if (this.f26553a.ads.size() < b.this.f26545d) {
                    b.this.f26545d = this.f26553a.ads.size();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("adtp", 42);
                if (TextUtils.isEmpty(b.this.b())) {
                    eVar.a(CampaignEx.JSON_KEY_HB, 0);
                } else {
                    eVar.a(CampaignEx.JSON_KEY_HB, 1);
                }
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, b.this.b(), eVar, this.f26553a.getAds().get(0), b.this.unitId);
                for (int i7 = 0; i7 < this.f26553a.ads.size(); i7++) {
                    CampaignEx campaignEx = this.f26553a.ads.get(i7);
                    campaignEx.setLocalRequestId(cVarA.o());
                    campaignEx.setCampaignUnitId(b.this.unitId);
                    boolean zC = u0.c(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx.getPackageName());
                    d.this.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
                    if (arrayList.size() < b.this.f26545d && campaignEx.getOfferType() != 99) {
                        if (u0.c(campaignEx)) {
                            campaignEx.setRtinsType(zC ? 1 : 2);
                        }
                        if (com.mbridge.msdk.foundation.same.c.b(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx)) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList2.add(campaignEx);
                            }
                        } else {
                            u0.a(b.this.unitId, campaignEx, com.mbridge.msdk.foundation.same.a.f25496x);
                        }
                        b.this.a(campaignEx, null, null);
                    }
                    d dVar = d.this;
                    dVar.a(dVar.f26538m, campaignEx);
                }
                b bVar5 = b.this;
                d.this.a(arrayList2, bVar5.unitId);
                com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA = com.mbridge.msdk.mbnative.cache.c.a(this.f26553a.getAds().get(0) != null ? this.f26553a.getAds().get(0).getType() : 1);
                if (bVarA != null) {
                    bVarA.a(b.this.unitId, arrayList);
                }
                d.a(b.this.f26544c, b.this.unitId);
                if (Looper.myLooper() != null && z3) {
                    Looper.loop();
                }
                if (this.f26553a.getAds().get(0) != null) {
                    com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f26553a.getAds().get(0).getMaitve(), this.f26553a.getAds().get(0).getMaitve_src());
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.d$b$b, reason: collision with other inner class name */
        public class C0238b extends c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignEx f26555a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f26556b;

            public C0238b(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
                this.f26555a = campaignEx;
                this.f26556b = context;
            }

            @Override // com.mbridge.msdk.foundation.same.c.a
            public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
                com.mbridge.msdk.mbnative.report.a.a(str, cVar, this.f26555a, this.f26556b, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f26558a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f26559b;

            public c(String str, int i7) {
                this.f26558a = str;
                this.f26559b = i7;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z3;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b.this.f26550i) {
                    if (b.this.j != null) {
                        b bVar = b.this;
                        d.this.f26508a.removeCallbacks(bVar.j);
                    }
                    if (b.this.a() == 1 || b.this.k) {
                        b bVar2 = b.this;
                        d dVar = d.this;
                        String str = this.f26558a;
                        int iA = bVar2.a();
                        b bVar3 = b.this;
                        dVar.a(str, iA, bVar3.unitId, bVar3.placementId, bVar3.f26551l);
                    }
                } else if (b.this.k) {
                    b bVar4 = b.this;
                    d dVar2 = d.this;
                    String str2 = this.f26558a;
                    int iA2 = bVar4.a();
                    b bVar5 = b.this;
                    dVar2.a(str2, iA2, bVar5.unitId, bVar5.placementId, bVar5.f26551l);
                }
                if (this.f26559b == -1) {
                    d.b(b.this.f26544c, b.this.unitId);
                }
                if (Looper.myLooper() == null || !z3) {
                    return;
                }
                Looper.loop();
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.d$b$d, reason: collision with other inner class name */
        public class RunnableC0239d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f26561a;

            public RunnableC0239d(List list) {
                this.f26561a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z3;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b.this.f26550i && b.this.j != null) {
                    b bVar = b.this;
                    d.this.f26508a.removeCallbacks(bVar.j);
                }
                List list = this.f26561a;
                if (list != null && list.size() > 0) {
                    Iterator it = this.f26561a.iterator();
                    while (it.hasNext()) {
                        for (CampaignEx campaignEx : ((Frame) it.next()).getCampaigns()) {
                            d dVar = d.this;
                            dVar.a(dVar.f26538m, campaignEx);
                        }
                    }
                    HashMap map = new HashMap();
                    map.put(Long.valueOf(System.currentTimeMillis()), this.f26561a);
                    if (d.f26521s.containsKey("1_" + b.this.unitId)) {
                        d.f26521s.remove("1_" + b.this.unitId);
                    }
                    d.f26521s.put("1_" + b.this.unitId, map);
                }
                if (Looper.myLooper() == null || !z3) {
                    return;
                }
                Looper.loop();
            }
        }

        public b(int i7) {
            this.f26544c = i7;
        }

        public void b(List<String> list) {
            this.f26549h = list;
        }

        public void c(int i7) {
            this.f26546e = i7;
        }

        public void d(int i7) {
            this.f26545d = i7;
        }

        public void e(int i7) {
            this.f26547f = i7;
        }

        public void b(int i7) {
            this.f26548g = i7;
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.f26551l = aVar;
        }

        public void b(boolean z3) {
            this.k = z3;
        }

        @Override // com.mbridge.msdk.foundation.same.task.d
        public void a(boolean z3) {
            this.f26550i = z3;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<g> list, CampaignUnit campaignUnit) {
            d.this.f26539n = true;
            d.this.a(true, this.f26551l, (String) null);
            d.this.a(new Thread(new a(campaignUnit)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            try {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                com.mbridge.msdk.foundation.same.c.a(campaignEx, contextD, cVar, new C0238b(campaignEx, contextD, aVar));
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(int i7, String str) {
            d.this.a(new Thread(new c(str, i7)));
        }

        public void a(Runnable runnable) {
            this.j = runnable;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<Frame> list) {
            d.this.a(new Thread(new RunnableC0239d(list)));
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.task.d f26564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f26566d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f26567e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private com.mbridge.msdk.preload.listenter.a f26568f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f26569g = false;

        public c(int i7, com.mbridge.msdk.foundation.same.task.d dVar, int i9, String str, String str2) {
            this.f26563a = i7;
            this.f26564b = dVar;
            this.f26565c = i9;
            this.f26566d = str;
            this.f26567e = str2;
        }

        public void a(boolean z3) {
            this.f26569g = z3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26564b.a(true);
            int i7 = this.f26563a;
            if (i7 != 1) {
                if (i7 != 2) {
                    return;
                }
                d.this.a("REQUEST_TIMEOUT", this.f26565c, this.f26566d, this.f26567e, this.f26568f);
            } else {
                d.this.f26539n = true;
                if (this.f26569g || this.f26565c == 1) {
                    d.this.a("REQUEST_TIMEOUT", this.f26565c, this.f26566d, this.f26567e, this.f26568f);
                }
            }
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.f26568f = aVar;
        }

        public void a(String str) {
            this.f26566d = str;
        }
    }

    public d() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.f26508a = new a();
    }

    public static Map<String, Integer> c() {
        return f26524v;
    }

    public static Map<String, Integer> d() {
        return f26525w;
    }

    public static Map<String, k> e() {
        return f26523u;
    }

    public static Map<String, Map<Long, Object>> f() {
        return f26521s;
    }

    public static Map<String, Boolean> g() {
        return f26522t;
    }

    public static void b(int i7, String str) {
        if (f26523u.containsKey(str)) {
            k kVar = f26523u.get(str);
            if (i7 == 1) {
                kVar.a(0);
            } else if (i7 == 2) {
                kVar.b(0);
            }
            f26523u.put(str, kVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.Map<java.lang.String, java.lang.Object> r21, int r22) {
        /*
            Method dump skipped, instruction units count: 958
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(java.util.Map, int):void");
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
            p0.b(f26520r, com.mbridge.msdk.mbnative.common.a.a(e2));
        }
        return 0;
    }

    public List<Campaign> a(String str, int i7) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        l lVarE = h.b().e("", str);
        this.f26531d = lVarE;
        if (lVarE == null) {
            this.f26531d = l.i(str);
        }
        List<Integer> listB = this.f26531d.b();
        this.j = listB;
        if (listB == null || listB.size() <= 0 || !this.j.contains(1) || (bVarA = com.mbridge.msdk.mbnative.cache.c.a(1)) == null) {
            return null;
        }
        return bVarA.a(str, i7);
    }

    public void a(int i7, l lVar, String str, String str2, com.mbridge.msdk.preload.listenter.a aVar) {
        Queue<Integer> queue = this.f26533f;
        if (queue == null || queue.size() <= 0) {
            return;
        }
        try {
            int iIntValue = this.f26533f.poll().intValue();
            long jLongValue = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.f26534g;
            if (queue2 != null && queue2.size() > 0) {
                jLongValue = this.f26534g.poll().longValue();
            }
            p0.c(f26520r, "preload start queue adsource = " + iIntValue);
            a(iIntValue, jLongValue, str, str2, this.f26536i, i7, lVar, aVar);
        } catch (Throwable unused) {
            p0.b(f26520r, "queue poll exception");
        }
    }

    public void a(int i7, long j, String str, String str2, Map<String, Object> map, int i9, l lVar, com.mbridge.msdk.preload.listenter.a aVar) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        if (i7 != 1 && (bVarA = com.mbridge.msdk.mbnative.cache.c.a(i7)) != null) {
            List<Campaign> listA = bVarA.a(str, this.f26541p);
            if (listA != null && listA.size() > 0) {
                a(true, aVar, (String) null);
                return;
            }
        }
        if (i7 == 1) {
            a(i7, j, i9, lVar, str, str2, true, aVar);
        } else if (i7 != 2) {
            a(i7, j, i9, lVar, str, str2, aVar, false);
        } else {
            a(2, j, i9, lVar, str, str2, aVar, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x029f A[Catch: Exception -> 0x00a0, TryCatch #1 {Exception -> 0x00a0, blocks: (B:3:0x001e, B:6:0x006d, B:8:0x0073, B:10:0x007b, B:12:0x0083, B:14:0x008b, B:16:0x0095, B:19:0x00a3, B:21:0x00ad, B:22:0x00b7, B:24:0x00c1, B:26:0x00cb, B:28:0x00d1, B:29:0x00da, B:31:0x00f3, B:32:0x00fa, B:34:0x0100, B:35:0x0105, B:37:0x012c, B:38:0x0131, B:45:0x014c, B:48:0x0154, B:50:0x015c, B:52:0x0162, B:54:0x0167, B:56:0x016b, B:60:0x017f, B:62:0x0187, B:64:0x018d, B:68:0x0198, B:69:0x01aa, B:71:0x01ae, B:72:0x01c4, B:74:0x01cc, B:76:0x01db, B:77:0x01ec, B:81:0x01fd, B:83:0x0203, B:85:0x020b, B:87:0x0215, B:89:0x021b, B:112:0x0258, B:113:0x0265, B:120:0x0276, B:122:0x029f, B:123:0x02a6, B:125:0x02ae, B:127:0x02c0, B:128:0x02c9, B:130:0x02d4, B:136:0x02e4, B:141:0x02f5, B:146:0x0302, B:150:0x032e, B:152:0x0369, B:153:0x036e, B:155:0x0378, B:157:0x0382, B:158:0x03a2, B:160:0x03ac, B:162:0x03b6, B:163:0x03d6, B:167:0x040a, B:169:0x0439, B:173:0x046b, B:172:0x0452, B:166:0x0407, B:149:0x031a, B:138:0x02ea, B:139:0x02ef, B:97:0x0228, B:99:0x022e, B:106:0x0243, B:114:0x0269, B:174:0x0471), top: B:180:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ae A[Catch: Exception -> 0x00a0, TryCatch #1 {Exception -> 0x00a0, blocks: (B:3:0x001e, B:6:0x006d, B:8:0x0073, B:10:0x007b, B:12:0x0083, B:14:0x008b, B:16:0x0095, B:19:0x00a3, B:21:0x00ad, B:22:0x00b7, B:24:0x00c1, B:26:0x00cb, B:28:0x00d1, B:29:0x00da, B:31:0x00f3, B:32:0x00fa, B:34:0x0100, B:35:0x0105, B:37:0x012c, B:38:0x0131, B:45:0x014c, B:48:0x0154, B:50:0x015c, B:52:0x0162, B:54:0x0167, B:56:0x016b, B:60:0x017f, B:62:0x0187, B:64:0x018d, B:68:0x0198, B:69:0x01aa, B:71:0x01ae, B:72:0x01c4, B:74:0x01cc, B:76:0x01db, B:77:0x01ec, B:81:0x01fd, B:83:0x0203, B:85:0x020b, B:87:0x0215, B:89:0x021b, B:112:0x0258, B:113:0x0265, B:120:0x0276, B:122:0x029f, B:123:0x02a6, B:125:0x02ae, B:127:0x02c0, B:128:0x02c9, B:130:0x02d4, B:136:0x02e4, B:141:0x02f5, B:146:0x0302, B:150:0x032e, B:152:0x0369, B:153:0x036e, B:155:0x0378, B:157:0x0382, B:158:0x03a2, B:160:0x03ac, B:162:0x03b6, B:163:0x03d6, B:167:0x040a, B:169:0x0439, B:173:0x046b, B:172:0x0452, B:166:0x0407, B:149:0x031a, B:138:0x02ea, B:139:0x02ef, B:97:0x0228, B:99:0x022e, B:106:0x0243, B:114:0x0269, B:174:0x0471), top: B:180:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d4 A[Catch: Exception -> 0x00a0, TryCatch #1 {Exception -> 0x00a0, blocks: (B:3:0x001e, B:6:0x006d, B:8:0x0073, B:10:0x007b, B:12:0x0083, B:14:0x008b, B:16:0x0095, B:19:0x00a3, B:21:0x00ad, B:22:0x00b7, B:24:0x00c1, B:26:0x00cb, B:28:0x00d1, B:29:0x00da, B:31:0x00f3, B:32:0x00fa, B:34:0x0100, B:35:0x0105, B:37:0x012c, B:38:0x0131, B:45:0x014c, B:48:0x0154, B:50:0x015c, B:52:0x0162, B:54:0x0167, B:56:0x016b, B:60:0x017f, B:62:0x0187, B:64:0x018d, B:68:0x0198, B:69:0x01aa, B:71:0x01ae, B:72:0x01c4, B:74:0x01cc, B:76:0x01db, B:77:0x01ec, B:81:0x01fd, B:83:0x0203, B:85:0x020b, B:87:0x0215, B:89:0x021b, B:112:0x0258, B:113:0x0265, B:120:0x0276, B:122:0x029f, B:123:0x02a6, B:125:0x02ae, B:127:0x02c0, B:128:0x02c9, B:130:0x02d4, B:136:0x02e4, B:141:0x02f5, B:146:0x0302, B:150:0x032e, B:152:0x0369, B:153:0x036e, B:155:0x0378, B:157:0x0382, B:158:0x03a2, B:160:0x03ac, B:162:0x03b6, B:163:0x03d6, B:167:0x040a, B:169:0x0439, B:173:0x046b, B:172:0x0452, B:166:0x0407, B:149:0x031a, B:138:0x02ea, B:139:0x02ef, B:97:0x0228, B:99:0x022e, B:106:0x0243, B:114:0x0269, B:174:0x0471), top: B:180:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x031a A[Catch: Exception -> 0x00a0, TryCatch #1 {Exception -> 0x00a0, blocks: (B:3:0x001e, B:6:0x006d, B:8:0x0073, B:10:0x007b, B:12:0x0083, B:14:0x008b, B:16:0x0095, B:19:0x00a3, B:21:0x00ad, B:22:0x00b7, B:24:0x00c1, B:26:0x00cb, B:28:0x00d1, B:29:0x00da, B:31:0x00f3, B:32:0x00fa, B:34:0x0100, B:35:0x0105, B:37:0x012c, B:38:0x0131, B:45:0x014c, B:48:0x0154, B:50:0x015c, B:52:0x0162, B:54:0x0167, B:56:0x016b, B:60:0x017f, B:62:0x0187, B:64:0x018d, B:68:0x0198, B:69:0x01aa, B:71:0x01ae, B:72:0x01c4, B:74:0x01cc, B:76:0x01db, B:77:0x01ec, B:81:0x01fd, B:83:0x0203, B:85:0x020b, B:87:0x0215, B:89:0x021b, B:112:0x0258, B:113:0x0265, B:120:0x0276, B:122:0x029f, B:123:0x02a6, B:125:0x02ae, B:127:0x02c0, B:128:0x02c9, B:130:0x02d4, B:136:0x02e4, B:141:0x02f5, B:146:0x0302, B:150:0x032e, B:152:0x0369, B:153:0x036e, B:155:0x0378, B:157:0x0382, B:158:0x03a2, B:160:0x03ac, B:162:0x03b6, B:163:0x03d6, B:167:0x040a, B:169:0x0439, B:173:0x046b, B:172:0x0452, B:166:0x0407, B:149:0x031a, B:138:0x02ea, B:139:0x02ef, B:97:0x0228, B:99:0x022e, B:106:0x0243, B:114:0x0269, B:174:0x0471), top: B:180:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0369 A[Catch: Exception -> 0x00a0, TryCatch #1 {Exception -> 0x00a0, blocks: (B:3:0x001e, B:6:0x006d, B:8:0x0073, B:10:0x007b, B:12:0x0083, B:14:0x008b, B:16:0x0095, B:19:0x00a3, B:21:0x00ad, B:22:0x00b7, B:24:0x00c1, B:26:0x00cb, B:28:0x00d1, B:29:0x00da, B:31:0x00f3, B:32:0x00fa, B:34:0x0100, B:35:0x0105, B:37:0x012c, B:38:0x0131, B:45:0x014c, B:48:0x0154, B:50:0x015c, B:52:0x0162, B:54:0x0167, B:56:0x016b, B:60:0x017f, B:62:0x0187, B:64:0x018d, B:68:0x0198, B:69:0x01aa, B:71:0x01ae, B:72:0x01c4, B:74:0x01cc, B:76:0x01db, B:77:0x01ec, B:81:0x01fd, B:83:0x0203, B:85:0x020b, B:87:0x0215, B:89:0x021b, B:112:0x0258, B:113:0x0265, B:120:0x0276, B:122:0x029f, B:123:0x02a6, B:125:0x02ae, B:127:0x02c0, B:128:0x02c9, B:130:0x02d4, B:136:0x02e4, B:141:0x02f5, B:146:0x0302, B:150:0x032e, B:152:0x0369, B:153:0x036e, B:155:0x0378, B:157:0x0382, B:158:0x03a2, B:160:0x03ac, B:162:0x03b6, B:163:0x03d6, B:167:0x040a, B:169:0x0439, B:173:0x046b, B:172:0x0452, B:166:0x0407, B:149:0x031a, B:138:0x02ea, B:139:0x02ef, B:97:0x0228, B:99:0x022e, B:106:0x0243, B:114:0x0269, B:174:0x0471), top: B:180:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0378 A[Catch: Exception -> 0x00a0, TryCatch #1 {Exception -> 0x00a0, blocks: (B:3:0x001e, B:6:0x006d, B:8:0x0073, B:10:0x007b, B:12:0x0083, B:14:0x008b, B:16:0x0095, B:19:0x00a3, B:21:0x00ad, B:22:0x00b7, B:24:0x00c1, B:26:0x00cb, B:28:0x00d1, B:29:0x00da, B:31:0x00f3, B:32:0x00fa, B:34:0x0100, B:35:0x0105, B:37:0x012c, B:38:0x0131, B:45:0x014c, B:48:0x0154, B:50:0x015c, B:52:0x0162, B:54:0x0167, B:56:0x016b, B:60:0x017f, B:62:0x0187, B:64:0x018d, B:68:0x0198, B:69:0x01aa, B:71:0x01ae, B:72:0x01c4, B:74:0x01cc, B:76:0x01db, B:77:0x01ec, B:81:0x01fd, B:83:0x0203, B:85:0x020b, B:87:0x0215, B:89:0x021b, B:112:0x0258, B:113:0x0265, B:120:0x0276, B:122:0x029f, B:123:0x02a6, B:125:0x02ae, B:127:0x02c0, B:128:0x02c9, B:130:0x02d4, B:136:0x02e4, B:141:0x02f5, B:146:0x0302, B:150:0x032e, B:152:0x0369, B:153:0x036e, B:155:0x0378, B:157:0x0382, B:158:0x03a2, B:160:0x03ac, B:162:0x03b6, B:163:0x03d6, B:167:0x040a, B:169:0x0439, B:173:0x046b, B:172:0x0452, B:166:0x0407, B:149:0x031a, B:138:0x02ea, B:139:0x02ef, B:97:0x0228, B:99:0x022e, B:106:0x0243, B:114:0x0269, B:174:0x0471), top: B:180:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03ac A[Catch: Exception -> 0x00a0, TryCatch #1 {Exception -> 0x00a0, blocks: (B:3:0x001e, B:6:0x006d, B:8:0x0073, B:10:0x007b, B:12:0x0083, B:14:0x008b, B:16:0x0095, B:19:0x00a3, B:21:0x00ad, B:22:0x00b7, B:24:0x00c1, B:26:0x00cb, B:28:0x00d1, B:29:0x00da, B:31:0x00f3, B:32:0x00fa, B:34:0x0100, B:35:0x0105, B:37:0x012c, B:38:0x0131, B:45:0x014c, B:48:0x0154, B:50:0x015c, B:52:0x0162, B:54:0x0167, B:56:0x016b, B:60:0x017f, B:62:0x0187, B:64:0x018d, B:68:0x0198, B:69:0x01aa, B:71:0x01ae, B:72:0x01c4, B:74:0x01cc, B:76:0x01db, B:77:0x01ec, B:81:0x01fd, B:83:0x0203, B:85:0x020b, B:87:0x0215, B:89:0x021b, B:112:0x0258, B:113:0x0265, B:120:0x0276, B:122:0x029f, B:123:0x02a6, B:125:0x02ae, B:127:0x02c0, B:128:0x02c9, B:130:0x02d4, B:136:0x02e4, B:141:0x02f5, B:146:0x0302, B:150:0x032e, B:152:0x0369, B:153:0x036e, B:155:0x0378, B:157:0x0382, B:158:0x03a2, B:160:0x03ac, B:162:0x03b6, B:163:0x03d6, B:167:0x040a, B:169:0x0439, B:173:0x046b, B:172:0x0452, B:166:0x0407, B:149:0x031a, B:138:0x02ea, B:139:0x02ef, B:97:0x0228, B:99:0x022e, B:106:0x0243, B:114:0x0269, B:174:0x0471), top: B:180:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0405 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0407 A[Catch: Exception -> 0x00a0, TryCatch #1 {Exception -> 0x00a0, blocks: (B:3:0x001e, B:6:0x006d, B:8:0x0073, B:10:0x007b, B:12:0x0083, B:14:0x008b, B:16:0x0095, B:19:0x00a3, B:21:0x00ad, B:22:0x00b7, B:24:0x00c1, B:26:0x00cb, B:28:0x00d1, B:29:0x00da, B:31:0x00f3, B:32:0x00fa, B:34:0x0100, B:35:0x0105, B:37:0x012c, B:38:0x0131, B:45:0x014c, B:48:0x0154, B:50:0x015c, B:52:0x0162, B:54:0x0167, B:56:0x016b, B:60:0x017f, B:62:0x0187, B:64:0x018d, B:68:0x0198, B:69:0x01aa, B:71:0x01ae, B:72:0x01c4, B:74:0x01cc, B:76:0x01db, B:77:0x01ec, B:81:0x01fd, B:83:0x0203, B:85:0x020b, B:87:0x0215, B:89:0x021b, B:112:0x0258, B:113:0x0265, B:120:0x0276, B:122:0x029f, B:123:0x02a6, B:125:0x02ae, B:127:0x02c0, B:128:0x02c9, B:130:0x02d4, B:136:0x02e4, B:141:0x02f5, B:146:0x0302, B:150:0x032e, B:152:0x0369, B:153:0x036e, B:155:0x0378, B:157:0x0382, B:158:0x03a2, B:160:0x03ac, B:162:0x03b6, B:163:0x03d6, B:167:0x040a, B:169:0x0439, B:173:0x046b, B:172:0x0452, B:166:0x0407, B:149:0x031a, B:138:0x02ea, B:139:0x02ef, B:97:0x0228, B:99:0x022e, B:106:0x0243, B:114:0x0269, B:174:0x0471), top: B:180:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0439 A[Catch: Exception -> 0x00a0, TryCatch #1 {Exception -> 0x00a0, blocks: (B:3:0x001e, B:6:0x006d, B:8:0x0073, B:10:0x007b, B:12:0x0083, B:14:0x008b, B:16:0x0095, B:19:0x00a3, B:21:0x00ad, B:22:0x00b7, B:24:0x00c1, B:26:0x00cb, B:28:0x00d1, B:29:0x00da, B:31:0x00f3, B:32:0x00fa, B:34:0x0100, B:35:0x0105, B:37:0x012c, B:38:0x0131, B:45:0x014c, B:48:0x0154, B:50:0x015c, B:52:0x0162, B:54:0x0167, B:56:0x016b, B:60:0x017f, B:62:0x0187, B:64:0x018d, B:68:0x0198, B:69:0x01aa, B:71:0x01ae, B:72:0x01c4, B:74:0x01cc, B:76:0x01db, B:77:0x01ec, B:81:0x01fd, B:83:0x0203, B:85:0x020b, B:87:0x0215, B:89:0x021b, B:112:0x0258, B:113:0x0265, B:120:0x0276, B:122:0x029f, B:123:0x02a6, B:125:0x02ae, B:127:0x02c0, B:128:0x02c9, B:130:0x02d4, B:136:0x02e4, B:141:0x02f5, B:146:0x0302, B:150:0x032e, B:152:0x0369, B:153:0x036e, B:155:0x0378, B:157:0x0382, B:158:0x03a2, B:160:0x03ac, B:162:0x03b6, B:163:0x03d6, B:167:0x040a, B:169:0x0439, B:173:0x046b, B:172:0x0452, B:166:0x0407, B:149:0x031a, B:138:0x02ea, B:139:0x02ef, B:97:0x0228, B:99:0x022e, B:106:0x0243, B:114:0x0269, B:174:0x0471), top: B:180:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x044d  */
    @Override // com.mbridge.msdk.mbnative.controller.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r26, long r27, int r29, com.mbridge.msdk.setting.l r30, java.lang.String r31, java.lang.String r32, com.mbridge.msdk.preload.listenter.a r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 1170
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(int, long, int, com.mbridge.msdk.setting.l, java.lang.String, java.lang.String, com.mbridge.msdk.preload.listenter.a, boolean):void");
    }

    public static void a(int i7, String str) {
        k kVar;
        if (f26523u.containsKey(str)) {
            kVar = f26523u.get(str);
        } else {
            kVar = new k();
        }
        int iIntValue = f26524v.get(str).intValue();
        int iIntValue2 = d().containsKey(str) ? d().get(str).intValue() : 1;
        if (i7 == 1) {
            int iA = kVar.a() + iIntValue;
            kVar.a(iA <= iIntValue2 ? iA : 0);
        } else if (i7 == 2) {
            int iB = kVar.b() + iIntValue;
            kVar.b(iB <= iIntValue2 ? iB : 0);
        }
        f26523u.put(str, kVar);
    }

    public void a(String str, int i7, String str2, String str3, com.mbridge.msdk.preload.listenter.a aVar) {
        Log.e(f26520r, str);
        try {
            Queue<Integer> queue = this.f26533f;
            if (queue == null || queue.size() > 0) {
                if (this.f26533f != null) {
                    a(i7, this.f26531d, str2, str3, aVar);
                    return;
                }
            }
            a(false, aVar, str);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(String str, String str2, String str3) {
        if (this.f26529b == null) {
            this.f26529b = new j();
        }
        this.f26529b.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, str2, str3);
    }

    public void a(boolean z3, com.mbridge.msdk.preload.listenter.a aVar, String str) {
        if (z3) {
            if (aVar == null || aVar.a()) {
                return;
            }
            aVar.a(true);
            aVar.onPreloadSucceed();
            return;
        }
        if (aVar == null || aVar.a()) {
            return;
        }
        aVar.a(true);
        aVar.onPreloadFaild(str);
    }

    public void a(boolean z3, Campaign campaign) {
        if (campaign == null) {
            return;
        }
        if (z3 && campaign.getIconDrawable() == null) {
            campaign.loadIconUrlAsyncWithBlock(null);
        }
        if (z3 && campaign.getBigDrawable() == null) {
            campaign.loadImageUrlAsyncWithBlock(null);
        }
    }

    public void a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<CampaignEx> list, String str) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    try {
                        int i7 = MBMediaView.f26840p0;
                        Object objInvoke = com.mbridge.msdk.videocommon.download.b.class.getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                        if (objInvoke != null) {
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class).invoke(objInvoke, com.mbridge.msdk.foundation.controller.c.m().d(), str, new CopyOnWriteArrayList(list), 1, null);
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("load", String.class).invoke(objInvoke, str);
                        }
                    } catch (Exception unused) {
                        p0.b(f26520r, "please import the videocommon aar");
                    }
                }
            } catch (Exception e2) {
                p0.b(f26520r, com.mbridge.msdk.mbnative.common.a.a(e2));
            }
        }
    }
}
