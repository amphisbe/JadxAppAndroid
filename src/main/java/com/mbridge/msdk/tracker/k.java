package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.tracker.x;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
class k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile String f28823o = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f28825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f28826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x f28827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f28828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f28829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f28830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile c f28831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile l f28832i;
    private volatile d j;
    private volatile j k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile s f28833l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f28834m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile o f28835n;

    public k(String str, m mVar) {
        this.f28824a = str;
        this.f28825b = mVar;
    }

    public void a(Context context) {
        this.f28826c = context;
    }

    public x b() {
        x xVar = this.f28827d;
        if (xVar != null) {
            return xVar;
        }
        x xVarA = new x.b().a();
        this.f28827d = xVarA;
        return xVarA;
    }

    public Context c() {
        return this.f28826c;
    }

    public c d() {
        if (y.b(this.f28831h)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.f28831h)) {
                        String strT = t();
                        this.f28831h = new c(new b(c(), e(), strT), strT);
                    }
                } finally {
                }
            }
        }
        return this.f28831h;
    }

    public String e() {
        return TextUtils.isEmpty(v()) ? "track_manager_default.db" : AbstractC4549a.g("track_manager_", v(), ".db");
    }

    public d f() {
        if (y.b(this.j)) {
            this.j = b().f29057h;
        }
        return this.j;
    }

    public l g() {
        if (y.b(this.f28832i)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.f28832i)) {
                        this.f28832i = new q(new g(d(), p()));
                    }
                } finally {
                }
            }
        }
        return this.f28832i;
    }

    public j h() {
        if (y.b(this.k)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.k)) {
                        this.k = new j();
                    }
                } finally {
                }
            }
        }
        return this.k;
    }

    public int i() {
        if (b().f29050a < 0) {
            return 50;
        }
        return b().f29050a;
    }

    public int j() {
        return Math.max(b().f29054e, 0);
    }

    public int k() {
        if (b().f29053d <= 0) {
            return 2;
        }
        return b().f29053d;
    }

    public int l() {
        return Math.max(b().f29051b, 0);
    }

    public o m() {
        if (y.b(this.f28835n)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.f28835n)) {
                        this.f28835n = new o(k(), n(), r(), q());
                    }
                } finally {
                }
            }
        }
        return this.f28835n;
    }

    public p n() {
        return b().f29056g;
    }

    public JSONObject o() {
        JSONObject jSONObject = this.f28828e;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.f28828e = jSONObject2;
        return jSONObject2;
    }

    public s p() {
        if (y.b(this.f28833l)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.f28833l)) {
                        this.f28833l = new s(this);
                    }
                } finally {
                }
            }
        }
        return this.f28833l;
    }

    public int q() {
        return b().f29052c;
    }

    public w r() {
        return b().f29058i;
    }

    public String s() {
        if (!TextUtils.isEmpty(f28823o)) {
            return f28823o;
        }
        String string = UUID.randomUUID().toString();
        f28823o = string;
        return string;
    }

    public String t() {
        return "event_table";
    }

    public m u() {
        return this.f28825b;
    }

    public String v() {
        return this.f28824a;
    }

    public boolean w() {
        return this.f28834m;
    }

    public String x() {
        if (!y.b(this.f28826c) && !y.b(this.f28827d)) {
            try {
                p().j();
                this.f28834m = false;
                if (TextUtils.isEmpty(f28823o)) {
                    f28823o = UUID.randomUUID().toString();
                }
                return f28823o;
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "start error", e2);
                }
                this.f28834m = true;
            }
        }
        return "";
    }

    public void a(x xVar) {
        this.f28827d = xVar;
    }

    public void a(JSONObject jSONObject) {
        this.f28828e = jSONObject;
    }

    public boolean a(e eVar) {
        if (y.b(eVar)) {
            return false;
        }
        f fVar = b().j;
        if (y.a(fVar)) {
            try {
                return fVar.a(eVar);
            } catch (Exception e2) {
                if (a.f28793a) {
                    Log.e("TrackManager", "event filter apply exception", e2);
                }
            }
        }
        String strB = eVar.b();
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        if (this.f28830g != null) {
            try {
                return !r0.contains(strB);
            } catch (Exception e10) {
                if (a.f28793a) {
                    Log.e("TrackManager", "disallowTrackEventNames contains exception", e10);
                }
            }
        }
        List<String> list = this.f28829f;
        if (list != null) {
            try {
                return list.contains(strB);
            } catch (Exception e11) {
                if (a.f28793a) {
                    Log.e("TrackManager", "allowTrackEventNames contains exception", e11);
                }
            }
        }
        return true;
    }

    public boolean a() throws IllegalStateException {
        if (!y.b(b())) {
            if (!y.b(f())) {
                if (!y.b(r())) {
                    if (!y.b(n()) && !y.b(n().b())) {
                        if (TextUtils.isEmpty(n().c())) {
                            throw new IllegalStateException("report url is null");
                        }
                        return true;
                    }
                    throw new IllegalStateException("networkStackConfig or stack can not be null");
                }
                throw new IllegalStateException("responseHandler can not be null");
            }
            throw new IllegalStateException("decorate can not be null");
        }
        throw new IllegalStateException("config can not be null");
    }
}
