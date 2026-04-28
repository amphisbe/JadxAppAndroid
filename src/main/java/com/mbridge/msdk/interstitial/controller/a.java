package com.mbridge.msdk.interstitial.controller;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.out.InterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.ss.ttm.player.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f26081o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Map<String, Integer> f26082p = new HashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Map<String, Integer> f26083q = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Map<String, d> f26084r = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f26086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f26089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MBridgeIds f26090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f26091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f26092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InterstitialListener f26093i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26085a = "InterstitialController";
    public boolean j = false;
    private String k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f26094l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f26095m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26096n = false;

    /* JADX INFO: renamed from: com.mbridge.msdk.interstitial.controller.a$a, reason: collision with other inner class name */
    public class HandlerC0227a extends Handler {
        public HandlerC0227a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message == null) {
                return;
            }
            int i7 = message.what;
            if (i7 == 1) {
                if (a.this.f26093i != null) {
                    a.this.f26093i.onInterstitialLoadSuccess(a.this.f26090f);
                    return;
                }
                return;
            }
            String str = "";
            if (i7 == 2) {
                if (a.this.f26093i != null) {
                    Object obj = message.obj;
                    if (obj != null && (obj instanceof String)) {
                        str = (String) obj;
                    }
                    a.this.f26093i.onInterstitialLoadFail(a.this.f26090f, TextUtils.isEmpty(str) ? "can't show because unknow error" : str);
                    return;
                }
                return;
            }
            if (i7 == 3) {
                a aVar = a.this;
                aVar.j = true;
                if (aVar.f26093i != null) {
                    a.this.f26093i.onInterstitialShowSuccess(a.this.f26090f);
                    return;
                }
                return;
            }
            if (i7 == 4) {
                if (a.this.f26093i != null) {
                    Object obj2 = message.obj;
                    if (obj2 != null && (obj2 instanceof String)) {
                        str = (String) obj2;
                    }
                    a.this.f26093i.onInterstitialShowFail(a.this.f26090f, TextUtils.isEmpty(str) ? "can't show because unknow error" : str);
                    return;
                }
                return;
            }
            if (i7 == 6) {
                if (a.this.f26093i != null) {
                    a.this.f26093i.onInterstitialAdClick(a.this.f26090f);
                }
            } else {
                if (i7 != 7) {
                    return;
                }
                a aVar2 = a.this;
                aVar2.j = false;
                if (aVar2.f26093i != null) {
                    a.this.f26093i.onInterstitialClosed(a.this.f26090f);
                }
            }
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.interstitial.adapter.a f26098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f26099b;

        public b(com.mbridge.msdk.interstitial.adapter.a aVar, c cVar) {
            this.f26098a = aVar;
            this.f26099b = cVar;
        }

        public void a(boolean z3, String str) {
            try {
                com.mbridge.msdk.interstitial.adapter.a aVar = this.f26098a;
                if (aVar != null) {
                    aVar.a((b) null);
                    this.f26098a = null;
                }
                if (this.f26099b != null) {
                    if (a.this.f26091g != null) {
                        a.this.f26091g.removeCallbacks(this.f26099b);
                    }
                    if (z3) {
                        if (a.this.f26093i != null) {
                            a.this.c(str);
                        }
                    } else if (a.this.f26093i != null) {
                        a.this.b(str);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void b(boolean z3, String str) {
            try {
                a.this.k = str;
                try {
                    ArrayList arrayList = new ArrayList();
                    com.mbridge.msdk.interstitial.adapter.a aVar = this.f26098a;
                    if (aVar != null && aVar.d() != null) {
                        arrayList.add(this.f26098a.d());
                    }
                    a.this.f26094l = com.mbridge.msdk.foundation.same.c.b(arrayList);
                } catch (Exception e2) {
                    p0.b(a.this.f26085a, e2.getMessage());
                }
                if (this.f26099b != null) {
                    if (a.this.f26091g != null) {
                        a.this.f26091g.removeCallbacks(this.f26099b);
                    }
                    if (z3) {
                        a.this.b(false);
                    } else if (a.this.f26093i != null) {
                        a.this.h();
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.interstitial.adapter.a f26101a;

        public c(com.mbridge.msdk.interstitial.adapter.a aVar) {
            this.f26101a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.interstitial.adapter.a aVar = this.f26101a;
                if (aVar != null) {
                    if (aVar.f()) {
                        a.this.c("load timeout");
                    } else if (a.this.f26093i != null) {
                        a.this.b("load timeout");
                    }
                    this.f26101a.a((b) null);
                    this.f26101a = null;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public a() {
        try {
            c();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        Handler handler = this.f26091g;
        if (handler != null) {
            handler.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        Handler handler = this.f26091g;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }

    public void g() {
        try {
            new j().a(this.f26086b, (String) null, (String) null, this.f26087c);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void j() {
        try {
            if (this.f26086b == null) {
                c("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.f26087c)) {
                c("unitid is null");
            } else if (!this.f26096n) {
                c("init error");
            } else {
                e();
                b(true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            c("can't show because unknow error");
        }
    }

    public class d {
        public d() {
        }

        public void a(String str) {
            try {
                a.this.c(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void b() {
            try {
                if (a.this.f26091g != null) {
                    a.this.f26091g.sendEmptyMessage(7);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void c() {
            try {
                a.this.i();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void a() {
            try {
                if (a.this.f26091g != null) {
                    a.this.f26091g.sendEmptyMessage(6);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void e() {
        try {
            g();
            l lVarE = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.f26087c);
            this.f26092h = lVarE;
            if (lVarE == null) {
                this.f26092h = l.h(this.f26087c);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void f() {
        try {
            if (this.f26086b == null) {
                b("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.f26087c)) {
                b("unitid is null");
            } else {
                if (!this.f26096n) {
                    b("init error");
                    return;
                }
                e();
                d();
                a(false);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            b("can't show because unknow error");
        }
    }

    private void c() {
        try {
            this.f26091g = new HandlerC0227a(Looper.getMainLooper());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void d() {
        try {
            l lVar = this.f26092h;
            if (lVar != null) {
                int iE = lVar.e();
                int iY = this.f26092h.y();
                if (iE <= 0) {
                    iE = 1;
                }
                if (iY <= 0) {
                    iY = 1;
                }
                int i7 = iY * iE;
                if (f26083q == null || TextUtils.isEmpty(this.f26087c)) {
                    return;
                }
                f26083q.put(this.f26087c, Integer.valueOf(i7));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String b() {
        if (this.j) {
            return this.f26095m;
        }
        return this.k;
    }

    public static void a(String str, int i7) {
        try {
            if (f26082p == null || TextUtils.isEmpty(str)) {
                return;
            }
            f26082p.put(str, Integer.valueOf(i7));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        try {
            if (this.f26091g != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 4;
                this.f26091g.sendMessage(messageObtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z3) {
        try {
            CampaignEx campaignExD = new com.mbridge.msdk.interstitial.adapter.a(this.f26086b, this.f26087c, this.f26088d, this.f26089e, true).d();
            if (campaignExD != null) {
                a(campaignExD);
            } else if (z3) {
                a(true);
            } else {
                c("no ads available can show");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (this.f26093i != null) {
                c("can't show because unknow error");
            }
        }
    }

    public static int a(String str) {
        Map<String, Integer> map;
        Integer num;
        try {
            if (TextUtils.isEmpty(str) || (map = f26082p) == null || !map.containsKey(str) || (num = f26082p.get(str)) == null) {
                return 0;
            }
            return num.intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public void a(InterstitialListener interstitialListener) {
        this.f26093i = interstitialListener;
    }

    public boolean a(Context context, Map<String, Object> map) {
        try {
            this.f26096n = false;
        } catch (Exception e2) {
            e2.printStackTrace();
            this.f26096n = false;
        }
        if (map != null && context != null && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID) && (map.get(MBridgeConstans.PROPERTIES_UNIT_ID) instanceof String)) {
            if (map.containsKey(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY) && (map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY) instanceof String)) {
                this.f26089e = (String) map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY);
            }
            this.f26087c = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
            this.f26086b = context;
            if (map.containsKey(MBridgeConstans.PLACEMENT_ID) && map.get(MBridgeConstans.PLACEMENT_ID) != null) {
                this.f26088d = (String) map.get(MBridgeConstans.PLACEMENT_ID);
            }
            this.f26090f = new MBridgeIds(this.f26088d, this.f26087c);
            this.f26096n = true;
            return this.f26096n;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        try {
            if (this.f26091g != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 2;
                this.f26091g.sendMessage(messageObtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String a() {
        return this.f26094l;
    }

    public void a(boolean z3) {
        try {
            com.mbridge.msdk.interstitial.adapter.a aVar = new com.mbridge.msdk.interstitial.adapter.a(this.f26086b, this.f26087c, this.f26088d, this.f26089e, z3);
            c cVar = new c(aVar);
            aVar.a(new b(aVar, cVar));
            Handler handler = this.f26091g;
            if (handler != null) {
                handler.postDelayed(cVar, 30000L);
            }
            aVar.j();
        } catch (Exception e2) {
            e2.printStackTrace();
            if (z3) {
                return;
            }
            b("can't show because unknow error");
        }
    }

    private void a(CampaignEx campaignEx) {
        d dVar = new d();
        if (f26084r != null && !TextUtils.isEmpty(this.f26087c)) {
            f26084r.put(this.f26087c, dVar);
        }
        Intent intent = new Intent(this.f26086b, (Class<?>) MBInterstitialActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(C.ENCODING_PCM_MU_LAW);
        if (!TextUtils.isEmpty(this.f26087c)) {
            intent.putExtra("unitId", this.f26087c);
        }
        if (campaignEx != null) {
            this.f26095m = campaignEx.getRequestId();
            intent.putExtra(MBInterstitialActivity.INTENT_CAMAPIGN, campaignEx);
        }
        Context context = this.f26086b;
        if (context != null) {
            context.startActivity(intent);
        }
    }
}
