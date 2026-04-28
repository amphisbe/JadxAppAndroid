package com.mbridge.msdk.mbbanner.common.manager;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f26209g = "a";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile a f26210h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f26211a = com.mbridge.msdk.foundation.controller.c.m().d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.util.a f26212b = new com.mbridge.msdk.mbbanner.common.util.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, com.mbridge.msdk.mbbanner.common.data.b> f26213c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Boolean> f26214d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Handler> f26215e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, Integer> f26216f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.manager.a$a, reason: collision with other inner class name */
    public class C0228a implements com.mbridge.msdk.mbbanner.common.listener.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.data.a f26217a;

        public C0228a(com.mbridge.msdk.mbbanner.common.data.a aVar) {
            this.f26217a = aVar;
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.d
        public void a(String str) {
            synchronized (a.b()) {
                this.f26217a.a("");
                a.this.f26214d.put(str, Boolean.FALSE);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MBridgeIds f26220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f26221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f26222d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.data.a f26223e;

        public b(String str, MBridgeIds mBridgeIds, com.mbridge.msdk.mbbanner.common.listener.b bVar, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar) {
            this.f26219a = str;
            this.f26220b = mBridgeIds;
            this.f26221c = bVar;
            this.f26222d = str2;
            this.f26223e = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Boolean bool;
            if (a.this.f26214d == null || !a.this.f26214d.containsKey(this.f26219a) || (bool = (Boolean) a.this.f26214d.get(this.f26219a)) == null || !bool.booleanValue()) {
                if (a.this.f26216f.containsKey(this.f26219a)) {
                    Integer num = (Integer) a.this.f26216f.get(this.f26219a);
                    int iIntValue = num != null ? num.intValue() : 0;
                    if (iIntValue == 2 || iIntValue == 4) {
                        String str = a.f26209g;
                        StringBuilder sbQ = AbstractC3879d.q(iIntValue, "doUnitRotation: autoRotationStatus=", " && unitId=");
                        sbQ.append(this.f26219a);
                        p0.b(str, sbQ.toString());
                        if (a.this.f26212b != null) {
                            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880026);
                            bVar.a(this.f26220b);
                            a.this.f26212b.a(this.f26221c, bVar);
                            return;
                        }
                        return;
                    }
                }
                a.this.b(this.f26222d, this.f26219a, this.f26223e, this.f26221c);
            }
        }
    }

    private a() {
    }

    public static a b() {
        if (f26210h == null) {
            synchronized (a.class) {
                try {
                    if (f26210h == null) {
                        f26210h = new a();
                    }
                } finally {
                }
            }
        }
        return f26210h;
    }

    public void c() {
        Map<String, com.mbridge.msdk.mbbanner.common.data.b> map = this.f26213c;
        if (map != null) {
            map.clear();
        }
        Map<String, Boolean> map2 = this.f26214d;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Handler> map3 = this.f26215e;
        if (map3 != null) {
            for (Map.Entry<String, Handler> entry : map3.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().removeCallbacksAndMessages(null);
                }
            }
            this.f26215e.clear();
        }
        Map<String, Integer> map4 = this.f26216f;
        if (map4 != null) {
            map4.clear();
        }
    }

    private com.mbridge.msdk.mbbanner.common.data.b a(String str) {
        if (this.f26213c.containsKey(str)) {
            return this.f26213c.get(str);
        }
        l lVarE = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), str);
        if (lVarE == null) {
            lVarE = l.i(str);
        }
        com.mbridge.msdk.mbbanner.common.data.b bVar = new com.mbridge.msdk.mbbanner.common.data.b(str, "", 0, lVarE.y());
        this.f26213c.put(str, bVar);
        return bVar;
    }

    public void b(String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.b bVar) {
        Boolean bool;
        MBridgeIds mBridgeIds = new MBridgeIds(str, str2);
        String strB = aVar.b();
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(str2, strB);
        cVarA.h(!TextUtils.isEmpty(aVar.a()) ? "1" : "0");
        cVarA.g(aVar.a());
        cVarA.f(aVar.f() ? "1" : "2");
        cVarA.b(aVar.f() ? 1 : 2);
        cVarA.c(aVar.d());
        com.mbridge.msdk.mbbanner.common.report.a.a("2000123", cVarA, (e) null);
        if (this.f26211a == null) {
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880025);
            bVar2.a(mBridgeIds);
            bVar2.b(strB);
            this.f26212b.a(bVar, bVar2);
            return;
        }
        if (bVar == null) {
            com.mbridge.msdk.foundation.error.b bVar3 = new com.mbridge.msdk.foundation.error.b(880001);
            bVar3.a(mBridgeIds);
            bVar3.b(strB);
            this.f26212b.a(bVar, bVar3);
            return;
        }
        Map<String, Boolean> map = this.f26214d;
        if (map != null && map.containsKey(str2) && (bool = this.f26214d.get(str2)) != null && bool.booleanValue()) {
            com.mbridge.msdk.foundation.error.b bVar4 = new com.mbridge.msdk.foundation.error.b(880016, "Current unit is loading!");
            bVar4.a(mBridgeIds);
            bVar4.b(strB);
            this.f26212b.a(bVar, bVar4);
            return;
        }
        this.f26214d.put(str2, Boolean.TRUE);
        com.mbridge.msdk.mbbanner.common.data.b bVarA = a(str2);
        bVarA.a(strB);
        new com.mbridge.msdk.mbbanner.common.manager.b(this.f26211a, bVarA, bVar, this.f26212b).a(str, str2, aVar, new C0228a(aVar));
        com.mbridge.msdk.mbbanner.common.report.a.a("2000125", cVarA, (e) null);
    }

    public void a(String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.b bVar) {
        Handler handler;
        MBridgeIds mBridgeIds = new MBridgeIds(str, str2);
        if (aVar != null && aVar.d() > 0) {
            if (TextUtils.isEmpty(aVar.b())) {
                aVar.b(com.mbridge.msdk.mbbanner.common.report.a.b(""));
            }
            if (this.f26215e.containsKey(str2)) {
                handler = this.f26215e.get(str2);
            } else {
                handler = new Handler();
                this.f26215e.put(str2, handler);
            }
            Handler handler2 = handler;
            b bVar2 = new b(str2, mBridgeIds, bVar, str, aVar);
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
                handler2.postDelayed(bVar2, aVar.d());
                return;
            }
            return;
        }
        N.B("doUnitRotation: Illegal banner request parameters! && unitId=", str2, f26209g);
    }

    public void a(int i7, String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.b bVar) {
        Handler handler;
        Handler handler2;
        Handler handler3;
        Integer num;
        int iIntValue = (!this.f26216f.containsKey(str2) || (num = this.f26216f.get(str2)) == null) ? 0 : num.intValue();
        if (i7 == 1) {
            if (this.f26215e.containsKey(str2) && (handler = this.f26215e.get(str2)) != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f26216f.put(str2, Integer.valueOf(i7));
            return;
        }
        if (i7 == 2) {
            if (iIntValue == 1) {
                if (this.f26215e.containsKey(str2) && (handler2 = this.f26215e.get(str2)) != null) {
                    handler2.removeCallbacksAndMessages(null);
                }
                this.f26216f.put(str2, Integer.valueOf(i7));
                return;
            }
            return;
        }
        if (i7 == 3) {
            if (iIntValue == 2 || iIntValue == 4) {
                this.f26216f.put(str2, 1);
                a(str, str2, aVar, bVar);
                return;
            }
            return;
        }
        if (i7 != 4) {
            return;
        }
        if (iIntValue == 0) {
            this.f26216f.put(str2, 0);
            return;
        }
        if (this.f26215e.containsKey(str2) && (handler3 = this.f26215e.get(str2)) != null) {
            handler3.removeCallbacksAndMessages(null);
        }
        this.f26216f.put(str2, Integer.valueOf(i7));
    }

    public void b(String str) {
        if (this.f26215e.containsKey(str)) {
            Handler handler = this.f26215e.get(str);
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f26215e.remove(str);
        }
    }
}
