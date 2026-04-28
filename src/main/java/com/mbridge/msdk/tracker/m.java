package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap<String, m> f28836b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f28837a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                u.a().b();
                m.this.f28837a.p().b();
            } catch (Exception e2) {
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    Log.e("TrackManager", "flush error", e2);
                }
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f28839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f28840b;

        public b(e eVar, JSONObject jSONObject) {
            this.f28839a = eVar;
            this.f28840b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m.this.f28837a.g().a(this.f28839a);
                JSONObject jSONObject = this.f28840b;
                if (jSONObject != null) {
                    jSONObject.put("session_id", m.this.d());
                    long[] jArrE = m.this.e();
                    this.f28840b.put("track_time", jArrE[0]);
                    this.f28840b.put("track_count", jArrE[1]);
                    this.f28839a.a(this.f28840b);
                }
                this.f28839a.b(m.this.f28837a.b().f29055f);
                m.this.f28837a.g().b(this.f28839a);
            } catch (Exception e2) {
                Log.d("TrackManager", "trackEvent error", e2);
            }
        }
    }

    private m(String str, Context context, x xVar) {
        k kVar = new k(str, this);
        this.f28837a = kVar;
        kVar.a(context);
        kVar.a(xVar);
    }

    public static m[] b() {
        ConcurrentHashMap<String, m> concurrentHashMap = f28836b;
        m[] mVarArr = new m[concurrentHashMap.size()];
        try {
            Iterator<Map.Entry<String, m>> it = concurrentHashMap.entrySet().iterator();
            int i7 = 0;
            while (it.hasNext()) {
                mVarArr[i7] = it.next().getValue();
                i7++;
            }
        } catch (Exception e2) {
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.e("TrackManager", "getAllTrackManager error", e2);
            }
        }
        return mVarArr;
    }

    public JSONObject c() {
        return this.f28837a.o();
    }

    public String d() {
        return this.f28837a.s();
    }

    public long[] e() {
        return this.f28837a.g().a();
    }

    public String f() {
        return this.f28837a.v();
    }

    public boolean g() {
        return !this.f28837a.w();
    }

    public String h() {
        if (!g()) {
            return this.f28837a.x();
        }
        if (com.mbridge.msdk.tracker.a.f28793a) {
            Log.e("TrackManager", "MBridgeTrackManager is already running");
        }
        return d();
    }

    public static m a(String str, Context context, x xVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, m> concurrentHashMap = f28836b;
        m mVar = concurrentHashMap.get(str);
        if (!y.b(mVar)) {
            return mVar;
        }
        m mVar2 = new m(str, context, xVar);
        concurrentHashMap.put(str, mVar2);
        return mVar2;
    }

    public void c(e eVar) {
        d(eVar);
    }

    public void d(e eVar) {
        if (this.f28837a.w()) {
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.d("TrackManager", "SDK is shutdown, track event will not be processed");
                return;
            }
            return;
        }
        if (eVar != null && b(eVar)) {
            JSONObject jSONObjectD = eVar.d();
            if (jSONObjectD != null && !jSONObjectD.has(CampaignEx.JSON_KEY_ST_TS)) {
                try {
                    jSONObjectD.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis());
                } catch (Exception e2) {
                    Log.e("TrackManager", "trackEvent error", e2);
                }
            }
            try {
                this.f28837a.h().a(new b(eVar, jSONObjectD));
            } catch (Exception e10) {
                if (com.mbridge.msdk.tracker.a.f28793a) {
                    Log.e("TrackManager", "trackEvent error", e10);
                }
            }
        }
    }

    private boolean b(e eVar) {
        if (y.b(eVar) || TextUtils.isEmpty(eVar.b())) {
            return false;
        }
        return this.f28837a.a(eVar);
    }

    public void a() {
        try {
            this.f28837a.h().a(new a());
        } catch (Exception e2) {
            if (com.mbridge.msdk.tracker.a.f28793a) {
                Log.e("TrackManager", "flush error", e2);
            }
        }
    }

    public void a(JSONObject jSONObject) {
        this.f28837a.a(jSONObject);
    }

    public boolean a(String str) {
        return a(new e(str));
    }

    public boolean a(e eVar) {
        try {
            return b(eVar);
        } catch (Exception unused) {
            return false;
        }
    }
}
