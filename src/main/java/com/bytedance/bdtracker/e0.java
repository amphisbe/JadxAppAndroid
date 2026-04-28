package com.bytedance.bdtracker;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.applog.IHeaderCustomTimelyCallback;
import com.bytedance.applog.IPullAbTestConfigCallback;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.UriConfig;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.util.UriConstants;
import com.bytedance.bdtracker.j0;
import com.bytedance.bdtracker.l0;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e0 implements Handler.Callback, Comparator<t3> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final j3 f17515A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final j f17516B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final k1 f17517C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f17518D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final g3 f17520F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0 f17522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bytedance.bdtracker.d f17524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q1 f17525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0 f17526f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile z3 f17528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s1 f17529i;
    public volatile Handler j;
    public h0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i0 f17530l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile a0 f17531m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public UriConfig f17533o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f17534p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i2 f17535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f17536r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c0 f17537s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile g0 f17538t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f17540v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile long f17541w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile b1 f17543y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile InitConfig.IpcDataChecker f17544z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f17521a = 10000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<t3> f17527g = new ArrayList<>(32);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList<c0> f17539u = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List<d> f17542x = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j0 f17532n = new j0(this);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final f0 f17519E = new f0(this);

    public class a implements EventBus.DataFetcher {
        public a() {
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("appId", e0.this.f17524d.f17470m);
                jSONObject.put("isMainProcess", e0.this.f17525e.h());
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public class b implements g {
        public b() {
        }

        public void a(Map<String, String> map) {
            if (e0.this.f17529i.e() == null || e0.this.f17529i.e().opt("oaid") != null || map == null) {
                return;
            }
            e0.this.j.obtainMessage(17, map).sendToTarget();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f17547a;

        public c(List list) {
            this.f17547a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            List list = this.f17547a;
            if (list == null || list.size() <= 0) {
                return;
            }
            c4 c4Var = new c4();
            e0 e0Var = e0.this;
            i0 i0Var = e0Var.f17530l;
            JSONObject jSONObjectA = l0.b.a(e0Var.f17529i.e());
            IHeaderCustomTimelyCallback headerCustomCallback = i0Var.f17428f.getHeaderCustomCallback();
            if (headerCustomCallback != null) {
                headerCustomCallback.updateHeader(jSONObjectA);
            }
            c4Var.f17445y = jSONObjectA;
            c4Var.f17972m = e0.this.f17524d.f17470m;
            ArrayList arrayList = new ArrayList();
            for (t3 t3Var : this.f17547a) {
                if (t3Var instanceof a4) {
                    arrayList.add((a4) t3Var);
                }
            }
            c4Var.f17439s = arrayList;
            c4Var.m();
            c4Var.n();
            c4Var.f17446z = c4Var.o();
            if (!e0.this.f17530l.a(c4Var)) {
                e0.this.f17518D = System.currentTimeMillis();
                e0.this.f17534p.obtainMessage(8, this.f17547a).sendToTarget();
            } else {
                e0 e0Var2 = e0.this;
                e0Var2.f17518D = 0L;
                z3 z3VarC = e0Var2.c();
                z3VarC.f18088c.a(this.f17547a);
            }
        }
    }

    public static abstract class d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public T f17549a;

        public d(T t10) {
            this.f17549a = t10;
        }
    }

    public class e extends d<String> {
        public e(String str) {
            super(str);
        }
    }

    public e0(com.bytedance.bdtracker.d dVar, q1 q1Var, s1 s1Var, k1 k1Var) {
        this.f17524d = dVar;
        this.f17525e = q1Var;
        this.f17529i = s1Var;
        this.f17517C = k1Var;
        StringBuilder sbA = com.bytedance.bdtracker.a.a("bd_tracker_w:");
        sbA.append(dVar.f17470m);
        HandlerThread handlerThread = new HandlerThread(sbA.toString());
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f17534p = handler;
        j jVar = new j(this);
        this.f17516B = jVar;
        if (q1Var.f17881c.isDeferredALinkEnabled()) {
            dVar.addDataObserver(jVar);
        }
        ((m4) s1Var.f17930h).f17762b.a(handler);
        if (s1Var.f17925c.f17881c.isMigrateEnabled()) {
            Context context = s1Var.f17924b;
            try {
                try {
                    if (h2.a(context).f17595c) {
                        q1 q1Var2 = s1Var.f17925c;
                        if (q1Var2 != null) {
                            q1Var2.f17884f.edit().remove("google_aid").apply();
                        }
                        SharedPreferences sharedPreferences = s1Var.f17929g;
                        String strB = ((m4) s1Var.f17930h).b();
                        if (sharedPreferences != null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putString("old_did", strB);
                            editorEdit.putBoolean("is_migrate", true);
                            editorEdit.apply();
                        }
                        ((m4) s1Var.f17930h).a("openudid");
                        ((m4) s1Var.f17930h).a("clientudid");
                        ((m4) s1Var.f17930h).a("serial_number");
                        ((m4) s1Var.f17930h).a("sim_serial_number");
                        ((m4) s1Var.f17930h).a("udid");
                        ((m4) s1Var.f17930h).a("udid_list");
                        ((m4) s1Var.f17930h).a("device_id");
                        s1Var.b("clearMigrationInfo");
                    }
                } catch (Exception e2) {
                    LoggerImpl.global().debug("detect migrate is error, ", e2);
                }
                try {
                    h2.a(context).a();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                try {
                    h2.a(context).a();
                } catch (Throwable unused2) {
                }
                throw th;
            }
        }
        this.f17515A = new j3(this);
        if (this.f17525e.f17881c.isClearDidAndIid()) {
            this.f17529i.b(this.f17525e.f17881c.getClearKey());
        }
        if (this.f17525e.f17881c.getIpcDataChecker() != null && !this.f17525e.h()) {
            this.f17544z = this.f17525e.f17881c.getIpcDataChecker();
        }
        if (this.f17525e.i()) {
            this.f17535q = new n2(this);
        }
        this.f17534p.sendEmptyMessage(10);
        if (this.f17525e.f17881c.autoStart()) {
            i();
        }
        this.f17520F = new g3(this);
    }

    public void a() {
        g5.a(new b());
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f17515A.a(jSONObject);
    }

    public void c(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f17515A.b(jSONObject);
    }

    @Override // java.util.Comparator
    public int compare(t3 t3Var, t3 t3Var2) {
        long j = t3Var.f17964c - t3Var2.f17964c;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }

    public void d(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f17515A.c(jSONObject);
    }

    public void e(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f17515A.d(jSONObject);
    }

    public void f(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        this.f17515A.e(jSONObject);
    }

    public boolean g() {
        q1 q1Var = this.f17525e;
        return q1Var.f17895s == 1 && q1Var.f17881c.isAutoTrackEnabled();
    }

    public boolean h() {
        return (this.f17529i.f17929g.getInt(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, 0) == this.f17529i.m() && TextUtils.equals(this.f17525e.f17884f.getString("channel", ""), this.f17525e.b())) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.bdtracker.j0$a] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.bytedance.bdtracker.b1] */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Map<String, ?> all;
        Set set;
        Set set2;
        String str;
        String str2;
        ?? d1Var = 0;
        String[] strArr = null;
        d1Var = 0;
        d1Var = 0;
        switch (message.what) {
            case 1:
                this.f17524d.f17455D.info("AppLog is starting...", new Object[0]);
                q1 q1Var = this.f17525e;
                q1Var.f17895s = q1Var.f17884f.getBoolean("bav_log_collect", q1Var.f17881c.isAutoTrackEnabled()) ? 1 : 0;
                if (this.f17529i.q()) {
                    if (this.f17525e.h()) {
                        StringBuilder sbA = com.bytedance.bdtracker.a.a("bd_tracker_n:");
                        sbA.append(this.f17524d.f17470m);
                        HandlerThread handlerThread = new HandlerThread(sbA.toString());
                        handlerThread.start();
                        this.j = new Handler(handlerThread.getLooper(), this);
                        this.j.sendEmptyMessage(2);
                        if (this.f17527g.size() > 0) {
                            this.f17534p.removeMessages(4);
                            this.f17534p.sendEmptyMessageDelayed(4, 1000L);
                        }
                        v4.a(this.f17524d.f17471n);
                        this.f17524d.f17455D.info("AppLog started on main process.", new Object[0]);
                    } else {
                        this.f17524d.f17455D.info("AppLog started on secondary process.", new Object[0]);
                    }
                    LogUtils.sendJsonFetcher("start_end", new a());
                } else {
                    this.f17524d.f17455D.info("AppLog is not ready, will try start again after 1 second...", new Object[0]);
                    this.f17534p.removeMessages(1);
                    this.f17534p.sendEmptyMessageDelayed(1, 1000L);
                }
                return true;
            case 2:
                h0 h0Var = new h0(this);
                this.k = h0Var;
                this.f17539u.add(h0Var);
                InitConfig initConfig = this.f17525e.f17881c;
                if (initConfig == null || initConfig.isTrackEventEnabled()) {
                    i0 i0Var = new i0(this);
                    this.f17530l = i0Var;
                    this.f17539u.add(i0Var);
                }
                UriConfig uriConfigE = e();
                if (!TextUtils.isEmpty(uriConfigE.getSettingUri())) {
                    d0 d0Var = new d0(this);
                    this.f17526f = d0Var;
                    this.f17539u.add(d0Var);
                }
                if (!TextUtils.isEmpty(uriConfigE.getProfileUri())) {
                    Handler handler = this.f17515A.f17664b;
                    handler.sendMessage(handler.obtainMessage(106));
                }
                this.j.removeMessages(13);
                this.j.sendEmptyMessage(13);
                String strA = com.bytedance.bdtracker.b.a(this.f17524d, "sp_filter_name");
                if (h()) {
                    h0 h0Var2 = this.k;
                    if (h0Var2 != null) {
                        h0Var2.f17424b = true;
                    }
                    d0 d0Var2 = this.f17526f;
                    if (d0Var2 != null) {
                        d0Var2.f17424b = true;
                    }
                    if (this.f17525e.f17881c.isEventFilterEnable()) {
                        this.f17543y = b1.a(this.f17524d.f17471n, strA, null);
                    }
                } else if (this.f17525e.f17881c.isEventFilterEnable()) {
                    try {
                        SharedPreferences sharedPreferencesA = f4.a(this.f17524d.f17471n, strA, 0);
                        HashSet hashSet = new HashSet();
                        HashMap map = new HashMap();
                        try {
                            all = sharedPreferencesA.getAll();
                        } catch (Throwable unused) {
                            all = null;
                        }
                        if (all != null && all.size() > 0) {
                            int i7 = 0;
                            for (Map.Entry<String, ?> entry : all.entrySet()) {
                                if (entry != null) {
                                    String key = entry.getKey();
                                    if ("is_block".equals(key)) {
                                        i7 = sharedPreferencesA.getInt("is_block", 0);
                                    } else if ("events".equals(key)) {
                                        try {
                                            set2 = (Set) entry.getValue();
                                        } catch (Throwable unused2) {
                                            set2 = null;
                                        }
                                        if (set2 != null && set2.size() > 0) {
                                            hashSet.addAll(set2);
                                        }
                                        break;
                                    } else if (!TextUtils.isEmpty(key)) {
                                        HashSet hashSet2 = new HashSet();
                                        try {
                                            set = (Set) entry.getValue();
                                        } catch (Throwable unused3) {
                                            set = null;
                                        }
                                        if (set != null && set.size() > 0) {
                                            hashSet2.addAll(set);
                                        }
                                        if (hashSet2.size() > 0) {
                                            map.put(key, hashSet2);
                                        }
                                        break;
                                    }
                                }
                            }
                            d1Var = i7 > 0 ? new d1(hashSet, map) : new c1(hashSet, map);
                        }
                        break;
                    } catch (Throwable unused4) {
                    }
                    this.f17543y = d1Var;
                }
                this.j.removeMessages(6);
                this.j.sendEmptyMessage(6);
                i2 i2Var = this.f17535q;
                if (i2Var != null) {
                    n2 n2Var = (n2) i2Var;
                    q1 q1Var2 = n2Var.f17816c.f17525e;
                    Intrinsics.checkExpressionValueIsNotNull(q1Var2, "mEngine.config");
                    if (q1Var2.i()) {
                        n2Var.f17815b.a(new m2(n2Var));
                    }
                }
                return true;
            case 3:
            case 5:
            default:
                this.f17524d.f17455D.error("Unknown handler message type", new Object[0]);
                return true;
            case 4:
                a((String[]) message.obj, false);
                return true;
            case 6:
                this.j.removeMessages(6);
                long j = 5000;
                if (!this.f17524d.f17481x && (!this.f17525e.f17881c.isSilenceInBackground() || this.f17532n.c())) {
                    long j9 = Long.MAX_VALUE;
                    for (c0 c0Var : this.f17539u) {
                        if (!c0Var.f17426d) {
                            long jA = c0Var.a();
                            if (jA < j9) {
                                j9 = jA;
                            }
                        }
                    }
                    long jCurrentTimeMillis = j9 - System.currentTimeMillis();
                    if (jCurrentTimeMillis <= 5000) {
                        j = jCurrentTimeMillis;
                    }
                }
                this.j.sendEmptyMessageDelayed(6, j);
                if (this.f17542x.size() > 0) {
                    synchronized (this.f17542x) {
                        try {
                            for (d dVar : this.f17542x) {
                                if (dVar != null) {
                                    e eVar = (e) dVar;
                                    e0.this.a((String) eVar.f17549a);
                                }
                            }
                            this.f17542x.clear();
                        } finally {
                        }
                        break;
                    }
                }
                return true;
            case 7:
                synchronized (this.f17527g) {
                    try {
                        ArrayList<t3> arrayList = this.f17527g;
                        if (j0.f17637p == null) {
                            j0.f17637p = new j0.b(d1Var);
                        }
                        j0.f17637p.a(0L);
                        arrayList.add(j0.f17637p);
                    } finally {
                    }
                    break;
                }
                a((String[]) null, false);
                return true;
            case 8:
                c().f18088c.b((ArrayList) message.obj);
                return true;
            case 9:
                c0 c0Var2 = this.f17537s;
                if (!c0Var2.f17426d) {
                    long jA2 = c0Var2.a();
                    if (!c0Var2.f17426d) {
                        this.j.sendEmptyMessageDelayed(9, jA2 - System.currentTimeMillis());
                    }
                }
                return true;
            case 10:
                synchronized (this.f17527g) {
                    this.f17517C.a(this.f17527g);
                    break;
                }
                k1 k1Var = this.f17517C;
                int size = k1Var.f17711b.size();
                if (size > 0) {
                    strArr = new String[size];
                    k1Var.f17711b.toArray(strArr);
                    k1Var.f17711b.clear();
                }
                a(strArr, false);
                return true;
            case 11:
                b0 b0Var = this.f17522b;
                if (b0Var == null) {
                    b0 b0Var2 = new b0(this);
                    this.f17522b = b0Var2;
                    this.f17539u.add(b0Var2);
                } else {
                    b0Var.f17426d = false;
                }
                a(this.f17522b);
                return true;
            case 12:
                Object obj = message.obj;
                a(obj != null ? obj.toString() : null);
                return true;
            case 13:
                if (f()) {
                    if (this.f17531m == null) {
                        this.f17531m = new a0(this);
                    }
                    if (!this.f17539u.contains(this.f17531m)) {
                        this.f17539u.add(this.f17531m);
                    }
                    a(this.f17531m);
                } else {
                    if (this.f17531m != null) {
                        this.f17531m.f17426d = true;
                        this.f17539u.remove(this.f17531m);
                        this.f17531m = null;
                    }
                    s1 s1Var = this.f17529i;
                    s1Var.e(null);
                    s1Var.f("");
                    s1Var.a((JSONObject) null);
                }
                return true;
            case 14:
                a((String[]) null, true);
                return true;
            case 15:
                Object[] objArr = (Object[]) message.obj;
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                String str3 = (String) objArr[1];
                if (this.f17538t != null) {
                    this.f17538t.f17426d = true;
                    this.f17539u.remove(this.f17538t);
                    this.f17538t = null;
                }
                if (zBooleanValue) {
                    this.f17538t = new g0(this, str3);
                    this.f17539u.add(this.f17538t);
                    this.j.removeMessages(6);
                    this.j.sendEmptyMessage(6);
                }
                return true;
            case 16:
                b((t3) message.obj);
                return true;
            case 17:
                Map map2 = (Map) message.obj;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("oaid", new JSONObject(map2));
                    String strC = this.f17529i.c();
                    String strF = this.f17529i.f();
                    jSONObject.put("bd_did", strC);
                    jSONObject.put("install_id", strF);
                    if (x4.f18067c.b(new Object[0]).booleanValue()) {
                        str = "os";
                        str2 = "Harmony";
                    } else {
                        str = "os";
                        str2 = "Android";
                    }
                    jSONObject.put(str, str2);
                    jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, this.f17529i.b());
                    this.f17524d.f17455D.debug("Report oaid success: {}", this.k.c(jSONObject));
                    break;
                } catch (Throwable th) {
                    this.f17524d.f17455D.error("Report oaid failed", th, new Object[0]);
                }
                return true;
            case 18:
                Object obj2 = message.obj;
                if (obj2 instanceof IPullAbTestConfigCallback) {
                    int i9 = message.arg1;
                    IPullAbTestConfigCallback iPullAbTestConfigCallback = (IPullAbTestConfigCallback) obj2;
                    if (f()) {
                        if (this.f17531m == null) {
                            this.f17531m = new a0(this);
                        }
                        try {
                            JSONObject jSONObjectA = this.f17531m.a(i9);
                            if (iPullAbTestConfigCallback != null) {
                                iPullAbTestConfigCallback.onRemoteConfig(jSONObjectA);
                            }
                        } catch (f3 unused5) {
                            if (iPullAbTestConfigCallback != null) {
                                iPullAbTestConfigCallback.onTimeoutError();
                            }
                        }
                    } else {
                        this.f17524d.f17455D.warn("ABTest is not enabled", new Object[0]);
                    }
                    break;
                } else {
                    a(this.f17531m);
                }
                return true;
        }
    }

    public final void i() {
        this.f17536r = true;
        s1 s1Var = this.f17529i;
        if (s1Var.f17925c.j()) {
            g5.f17580a.b(s1Var.f17924b).a();
        }
        this.f17534p.sendEmptyMessage(1);
    }

    public void a(Long l9) {
        long jLongValue = 0;
        if (l9 != null && l9.longValue() > 0) {
            jLongValue = l9.longValue();
        }
        this.f17521a = jLongValue;
    }

    public Context b() {
        return this.f17524d.f17471n;
    }

    public z3 c() {
        if (this.f17528h == null) {
            synchronized (this) {
                try {
                    z3 z3Var = this.f17528h;
                    if (z3Var == null) {
                        z3Var = new z3(this, this.f17525e.f17881c.getDbName());
                    }
                    this.f17528h = z3Var;
                } finally {
                }
            }
        }
        return this.f17528h;
    }

    public String d() {
        j0 j0Var = this.f17532n;
        if (j0Var != null) {
            return j0Var.f17642e;
        }
        return null;
    }

    public UriConfig e() {
        if (this.f17533o == null) {
            UriConfig uriConfig = this.f17525e.f17881c.getUriConfig();
            this.f17533o = uriConfig;
            if (uriConfig == null) {
                this.f17533o = UriConstants.createUriConfig(1);
            }
        }
        return this.f17533o;
    }

    public final boolean f() {
        return this.f17525e.g() && !TextUtils.isEmpty(e().getAbUri());
    }

    public boolean a(boolean z3) {
        if ((!this.f17523c || z3) && this.j != null) {
            this.f17523c = true;
            this.j.removeMessages(11);
            this.j.sendEmptyMessage(11);
        }
        return this.f17523c;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:9:0x001f, B:15:0x003b, B:17:0x0041, B:19:0x0047, B:12:0x0030), top: B:24:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(org.json.JSONObject r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "ssid"
            java.lang.String r2 = ""
            java.lang.String r3 = r8.optString(r1, r2)
            boolean r3 = com.bytedance.bdtracker.l0.b.d(r3)
            r4 = 1
            if (r3 == 0) goto L14
            return r4
        L14:
            com.bytedance.bdtracker.d r3 = r7.f17524d
            com.bytedance.applog.log.IAppLogLogger r3 = r3.f17455D
            java.lang.Object[] r5 = new java.lang.Object[r0]
            java.lang.String r6 = "Register to get ssid by temp header..."
            r3.debug(r6, r5)
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L50
            r3.<init>()     // Catch: java.lang.Throwable -> L50
            com.bytedance.bdtracker.l0.b.a(r3, r8)     // Catch: java.lang.Throwable -> L50
            com.bytedance.bdtracker.h0 r5 = r7.k     // Catch: java.lang.Throwable -> L50
            org.json.JSONObject r3 = r5.b(r3)     // Catch: java.lang.Throwable -> L50
            if (r3 != 0) goto L30
            goto L3a
        L30:
            java.lang.String r2 = r3.optString(r1, r2)     // Catch: java.lang.Throwable -> L50
            boolean r3 = com.bytedance.bdtracker.l0.b.c(r2)     // Catch: java.lang.Throwable -> L50
            if (r3 == 0) goto L3b
        L3a:
            r2 = 0
        L3b:
            boolean r3 = com.bytedance.bdtracker.l0.b.d(r2)     // Catch: java.lang.Throwable -> L50
            if (r3 == 0) goto L5c
            com.bytedance.bdtracker.d r3 = r7.f17524d     // Catch: java.lang.Throwable -> L50
            com.bytedance.applog.log.IAppLogLogger r3 = r3.f17455D     // Catch: java.lang.Throwable -> L50
            java.lang.String r5 = "Register to get ssid by header success."
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L50
            r3.debug(r5, r6)     // Catch: java.lang.Throwable -> L50
            r8.put(r1, r2)     // Catch: java.lang.Throwable -> L50
            return r4
        L50:
            r8 = move-exception
            com.bytedance.bdtracker.d r1 = r7.f17524d
            com.bytedance.applog.log.IAppLogLogger r1 = r1.f17455D
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r3 = "JSON handle failed"
            r1.error(r3, r8, r2)
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.e0.a(org.json.JSONObject):boolean");
    }

    public void b(t3 t3Var) {
        if (this.f17538t == null) {
            return;
        }
        if ((t3Var instanceof a4) || (((t3Var instanceof d4) && g()) || (t3Var instanceof w3) || (t3Var instanceof e4))) {
            JSONObject jSONObjectH = t3Var.h();
            if (t3Var instanceof d4) {
                if (!((d4) t3Var).k()) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectH.optJSONObject(MetricsSQLiteCacheKt.METRICS_PARAMS);
                if (jSONObjectOptJSONObject != null) {
                    try {
                        jSONObjectOptJSONObject.remove("duration");
                        jSONObjectH.put(MetricsSQLiteCacheKt.METRICS_PARAMS, jSONObjectOptJSONObject);
                    } catch (Throwable unused) {
                    }
                }
            }
            if ((t3Var instanceof w3) && !jSONObjectH.has(NotificationCompat.CATEGORY_EVENT)) {
                try {
                    jSONObjectH.put(NotificationCompat.CATEGORY_EVENT, jSONObjectH.optString("log_type", ((w3) t3Var).f18045s));
                } catch (Throwable unused2) {
                }
            }
            this.f17524d.k.a(jSONObjectH, this.f17538t.f17566g);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String[] r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 613
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.e0.a(java.lang.String[], boolean):void");
    }

    public void a(t3 t3Var) {
        int size;
        if (t3Var.f17964c == 0) {
            this.f17524d.f17455D.warn("Data ts is 0", new Object[0]);
        }
        synchronized (this.f17527g) {
            size = this.f17527g.size();
            this.f17527g.add(t3Var);
        }
        boolean z3 = t3Var instanceof d4;
        if (size % 10 == 0 || z3) {
            this.f17534p.removeMessages(4);
            if (z3 || size != 0) {
                this.f17534p.sendEmptyMessage(4);
            } else {
                this.f17534p.sendEmptyMessageDelayed(4, 200L);
            }
        }
    }

    public final void a(String str) {
        JSONObject jSONObject = new JSONObject();
        l0.b.a(jSONObject, this.f17529i.e());
        try {
            h0 h0Var = this.k;
            if (h0Var == null || !h0Var.a(jSONObject)) {
                return;
            }
            if (l0.b.d(str)) {
                this.f17525e.f17884f.edit().putInt("is_first_time_launch", 1).apply();
            }
            a(true);
        } catch (Throwable th) {
            this.f17524d.f17455D.error("Register new uuid:{} failed", th, str);
        }
    }

    public final void a(List<t3> list) {
        x.f18048a.execute(new c(list));
    }

    public final void a(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(this.f17529i.k());
        this.f17529i.h(str);
        this.f17529i.i(str2);
        this.f17529i.g("");
        this.f17529i.d("$tr_web_ssid");
        if (this.f17525e.f17881c.isClearABCacheOnUserChange() && !zIsEmpty) {
            this.f17529i.e(null);
        }
        this.f17540v = true;
        if (this.j != null) {
            this.j.sendMessage(this.j.obtainMessage(12, str));
            return;
        }
        synchronized (this.f17542x) {
            this.f17542x.add(new e(str));
        }
    }

    public final void a(c0 c0Var) {
        if (this.j == null || c0Var == null || this.f17524d.f17481x) {
            return;
        }
        c0Var.f17424b = true;
        if (Looper.myLooper() == this.j.getLooper()) {
            c0Var.a();
        } else {
            this.j.removeMessages(6);
            this.j.sendEmptyMessage(6);
        }
    }
}
