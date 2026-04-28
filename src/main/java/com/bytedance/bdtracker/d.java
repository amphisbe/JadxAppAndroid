package com.bytedance.bdtracker;

import android.accounts.Account;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.bytedance.applog.IActiveCustomParamsCallback;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.IEventObserver;
import com.bytedance.applog.IExtraParams;
import com.bytedance.applog.IHeaderCustomTimelyCallback;
import com.bytedance.applog.IOaidObserver;
import com.bytedance.applog.IPresetEventObserver;
import com.bytedance.applog.IPullAbTestConfigCallback;
import com.bytedance.applog.ISessionObserver;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.Level;
import com.bytedance.applog.R;
import com.bytedance.applog.UriConfig;
import com.bytedance.applog.alink.IALinkListener;
import com.bytedance.applog.event.EventBuilder;
import com.bytedance.applog.event.IEventHandler;
import com.bytedance.applog.exception.AppCrashType;
import com.bytedance.applog.exposure.ViewExposureManager;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.ILogProcessor;
import com.bytedance.applog.log.LogProcessorHolder;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.network.INetworkClient;
import com.bytedance.applog.oneid.IDBindCallback;
import com.bytedance.applog.profile.UserProfileCallback;
import com.bytedance.applog.simulate.SimulateLaunchActivity;
import com.bytedance.bdtracker.l0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d implements IAppLogInstance {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final List<d> f17450J = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final AtomicInteger f17451K = new AtomicInteger(0);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public IActiveCustomParamsCallback f17452A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile s f17453B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public IEventHandler f17454C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final IAppLogLogger f17455D;
    public final q3 j;
    public final o3 k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile q1 f17472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile s1 f17473p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile e0 f17474q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile w f17475r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile ViewExposureManager f17476s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile INetworkClient f17477t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile IHeaderCustomTimelyCallback f17479v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile b1 f17480w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public e1 f17482y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public IALinkListener f17483z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, JSONObject> f17460a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1 f17461b = new g1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f17462c = new f1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v1 f17463d = new v1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k1 f17464e = new k1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<Integer> f17465f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set<String> f17466g = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set<Class<?>> f17467h = new HashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map<String, k0> f17468i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17469l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17470m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile Application f17471n = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f17478u = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile boolean f17481x = false;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public volatile boolean f17456E = true;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f17457F = 0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public volatile boolean f17458G = false;
    public final r4<String> H = new r4<>();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final r4<String> f17459I = new r4<>();

    public class a implements EventBus.DataFetcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f17484a;

        public a(boolean z3) {
            this.f17484a = z3;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("appId", d.this.f17470m);
                jSONObject2.put("接口加密开关", this.f17484a);
                jSONObject.put("config", jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public class b implements EventBus.DataFetcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f17486a;

        public b(boolean z3) {
            this.f17486a = z3;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("appId", d.this.f17470m);
                jSONObject2.put("禁止采集详细信息开关", this.f17486a);
                jSONObject.put("config", jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public class c implements EventBus.DataFetcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f17488a;

        public c(boolean z3) {
            this.f17488a = z3;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("appId", d.this.f17470m);
                jSONObject2.put("剪切板开关", this.f17488a);
                jSONObject.put("config", jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.bdtracker.d$d, reason: collision with other inner class name */
    public class C0067d implements EventBus.DataFetcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f17490a;

        public C0067d(boolean z3) {
            this.f17490a = z3;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("appId", d.this.f17470m);
                jSONObject2.put("隐私模式开关", this.f17490a);
                jSONObject.put("config", jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public d() {
        f17451K.incrementAndGet();
        this.f17455D = new LoggerImpl();
        this.j = new q3(this);
        this.k = new o3(this);
        f17450J.add(this);
    }

    public v1 a() {
        return this.f17463d;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void activateALink(Uri uri) {
        JSONObject jSONObject;
        if (b("activateALink")) {
            return;
        }
        j jVar = this.f17474q.f17516B;
        jVar.c();
        if (uri != null) {
            jVar.f17633h = uri.toString();
        }
        jVar.b().debug(3, "Activate deep link with url: {}...", jVar.f17633h);
        Handler handlerA = jVar.a();
        try {
            jSONObject = new JSONObject();
            if (uri != null) {
                String scheme = uri.getScheme();
                if (Intrinsics.areEqual(scheme, "http") || Intrinsics.areEqual(scheme, "https")) {
                    jSONObject.put("tr_token", uri.getLastPathSegment());
                }
                for (String str : uri.getQueryParameterNames()) {
                    jSONObject.put(str, uri.getQueryParameter(str));
                }
            }
        } catch (Throwable unused) {
            jSONObject = null;
        }
        l lVar = (l) p.f17863a.a(jSONObject, l.class);
        String strD = lVar != null ? lVar.d() : null;
        if (strD == null || strD.length() == 0) {
            return;
        }
        jVar.f17630e = 0;
        handlerA.sendMessage(handlerA.obtainMessage(1, lVar));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public synchronized void addDataObserver(IDataObserver iDataObserver) {
        try {
            if (this.f17482y == null) {
                this.f17482y = new e1();
            }
            this.f17482y.a(iDataObserver);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void addEventObserver(IEventObserver iEventObserver) {
        this.f17462c.a(l0.b.a(iEventObserver, (IPresetEventObserver) null));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String addNetCommonParams(Context context, String str, boolean z3, Level level) {
        return this.j.a(this.f17473p != null ? this.f17473p.e() : null, str, z3, level);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void addSessionHook(ISessionObserver iSessionObserver) {
        this.f17461b.a(iSessionObserver);
    }

    public boolean b() {
        return this.f17458G;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void bind(Map<String, String> map, IDBindCallback iDBindCallback) {
        if (b("bind")) {
            return;
        }
        e0 e0Var = this.f17474q;
        if (map == null) {
            e0Var.f17524d.f17455D.warn("BindID identities is null", new Object[0]);
        } else {
            e0Var.f17520F.a(map, iDBindCallback);
        }
    }

    public final void c() {
        r4<String> r4Var = this.H;
        if (r4Var.f17916b && !l0.b.b(r4Var, this.f17472o.f())) {
            this.f17473p.h(this.H.f17915a);
            this.f17473p.g("");
        }
        r4<String> r4Var2 = this.f17459I;
        if (!r4Var2.f17916b || l0.b.b(r4Var2, this.f17472o.f17882d.getString("user_unique_id_type", null))) {
            return;
        }
        this.f17473p.i(this.f17459I.f17915a);
        this.f17473p.g("");
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void clearAbTestConfigsCache() {
        if (this.f17473p == null) {
            new m0().initCause(new AssertionError("Please initialize first")).printStackTrace();
        } else {
            s1 s1Var = this.f17473p;
            s1Var.e(null);
            s1Var.f("");
            s1Var.a((JSONObject) null);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void clearDb() {
        if (this.f17474q == null) {
            new m0().initCause(new AssertionError("clearDb before init")).printStackTrace();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f17455D.debug("Start to clear db data...", new Object[0]);
        this.f17474q.c().a();
        this.f17455D.debug("Db data cleared", new Object[0]);
        l2.a(getMonitor(), "api_usage", "clearDb", jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void flush() {
        if (b("flush")) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f17474q.a((String[]) null, true);
        l2.a(getMonitor(), "api_usage", "flush", jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public IALinkListener getALinkListener() {
        return this.f17483z;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public <T> T getAbConfig(String str, T t10) {
        if (a("getAbConfig")) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        s1 s1Var = this.f17473p;
        JSONObject jSONObjectOptJSONObject = s1Var.f17925c.a().optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("vid");
            Object objOpt = jSONObjectOptJSONObject.opt("val");
            s1Var.a(strOptString);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ab_sdk_version", strOptString);
                s1Var.f17931i.onEventV3("abtest_exposure", jSONObject, 0);
            } catch (Throwable th) {
                s1Var.f17931i.f17455D.error(Collections.singletonList("DeviceManager"), "JSON handle failed", th, new Object[0]);
            }
            Object obj = objOpt != null ? objOpt : null;
            if (obj != null) {
                t10 = (T) obj;
            }
        }
        l2.a(getMonitor(), "api_usage", "getAbConfig", jElapsedRealtime);
        return t10;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getAbSdkVersion() {
        return a("getAbSdkVersion") ? "" : this.f17473p.a();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public IActiveCustomParamsCallback getActiveCustomParams() {
        return this.f17452A;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    @Deprecated
    public String getAid() {
        return this.f17470m;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public JSONObject getAllAbTestConfigs() {
        return this.f17474q == null ? new JSONObject() : this.f17474q.f17525e.a();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public f getAppContext() {
        return null;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getAppId() {
        return this.f17470m;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getClientUdid() {
        return a("getClientUdid") ? "" : this.f17473p.f17926d.optString("clientudid", "");
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public Context getContext() {
        return this.f17471n;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getDeepLinkUrl() {
        if (this.f17474q != null) {
            return this.f17474q.f17516B.f17633h;
        }
        return null;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getDid() {
        if (a("getDid")) {
            return "";
        }
        String strC = this.f17473p.c();
        return !TextUtils.isEmpty(strC) ? strC : this.f17473p.f17926d.optString("device_id", "");
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean getEncryptAndCompress() {
        return this.f17456E;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public b1 getEventFilterByClient() {
        return this.f17480w;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public IEventHandler getEventHandler() {
        return this.f17454C;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public JSONObject getHeader() {
        if (a("getHeader")) {
            return null;
        }
        return this.f17473p.e();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public IHeaderCustomTimelyCallback getHeaderCustomCallback() {
        return this.f17479v;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public <T> T getHeaderValue(String str, T t10, Class<T> cls) {
        if (a("getHeaderValue")) {
            return null;
        }
        return (T) this.f17473p.a(str, t10, cls);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getIid() {
        return a("getIid") ? "" : this.f17473p.f();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public InitConfig getInitConfig() {
        if (this.f17472o != null) {
            return this.f17472o.f17881c;
        }
        return null;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public int getLaunchFrom() {
        return this.f17469l;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public i2 getMonitor() {
        if (b("getMonitor")) {
            return null;
        }
        return this.f17474q.f17535q;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public INetworkClient getNetClient() {
        if (this.f17477t != null) {
            return this.f17477t;
        }
        if (getInitConfig() != null && getInitConfig().getNetworkClient() != null) {
            return getInitConfig().getNetworkClient();
        }
        synchronized (this) {
            try {
                if (this.f17477t == null) {
                    this.f17477t = new d3(this.k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f17477t;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getOpenUdid() {
        return a("getOpenUdid") ? "" : this.f17473p.g();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public Map<String, String> getRequestHeader() {
        if (this.f17472o == null) {
            return Collections.emptyMap();
        }
        String string = this.f17472o.f17884f.getString("device_token", "");
        HashMap map = new HashMap();
        map.put("x-tt-dt", string != null ? string : "");
        return map;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getSdkVersion() {
        return "6.15.5";
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getSessionId() {
        return this.f17474q != null ? this.f17474q.d() : "";
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getSsid() {
        return a("getSsid") ? "" : this.f17473p.i();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void getSsidGroup(Map<String, String> map) {
        String did = getDid();
        if (!TextUtils.isEmpty(did)) {
            map.put("device_id", did);
        }
        String iid = getIid();
        if (!TextUtils.isEmpty(iid)) {
            map.put("install_id", iid);
        }
        String openUdid = getOpenUdid();
        if (!TextUtils.isEmpty(openUdid)) {
            map.put("openudid", openUdid);
        }
        String clientUdid = getClientUdid();
        if (TextUtils.isEmpty(clientUdid)) {
            return;
        }
        map.put("clientudid", clientUdid);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getUdid() {
        return a("getUdid") ? "" : this.f17473p.j();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public UriConfig getUriRuntime() {
        if (b("getUriRuntime")) {
            return null;
        }
        return this.f17474q.e();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getUserID() {
        if (b("getUserID")) {
            return null;
        }
        return String.valueOf(this.f17474q.f17532n.f17638a);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public String getUserUniqueID() {
        return a("getUserUniqueID") ? "" : this.f17473p.k();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public ViewExposureManager getViewExposureManager() {
        return this.f17476s;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public JSONObject getViewProperties(View view) {
        if (view != null) {
            return this.f17460a.get(l0.b.b(view));
        }
        return null;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean hasStarted() {
        return this.f17478u;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void ignoreAutoTrackClick(View view) {
        if (view == null) {
            return;
        }
        this.f17466g.add(l0.b.b(view));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void ignoreAutoTrackClickByViewType(Class<?>... clsArr) {
        if (clsArr == null) {
            return;
        }
        this.f17467h.addAll(Arrays.asList(clsArr));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void ignoreAutoTrackPage(Class<?>... clsArr) {
        if (clsArr == null) {
            return;
        }
        for (Class<?> cls : clsArr) {
            if (cls != null) {
                Iterator<Class<?>> it = u4.f17993c.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().isAssignableFrom(cls)) {
                            break;
                        }
                    } else {
                        Iterator<Class<?>> it2 = u4.f17994d.iterator();
                        while (it2.hasNext()) {
                            if (it2.next().isAssignableFrom(cls)) {
                            }
                        }
                        this.f17455D.warn("{} is not a page class", cls);
                    }
                }
                String canonicalName = cls.getCanonicalName();
                if (!TextUtils.isEmpty(canonicalName)) {
                    this.f17465f.add(Integer.valueOf(canonicalName.hashCode()));
                }
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void init(Context context, InitConfig initConfig) {
        String str;
        ILogProcessor h1Var;
        synchronized (d.class) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (l0.b.c(initConfig.getAid())) {
                    Log.e("AppLog", "Init failed. App id must not be empty!");
                    return;
                }
                if (l0.b.c(initConfig.getChannel())) {
                    Log.e("AppLog", "Channel must not be empty!");
                    return;
                }
                if (com.bytedance.bdtracker.b.b(initConfig.getAid())) {
                    Log.e("AppLog", "The app id: " + initConfig.getAid() + " has initialized already");
                    return;
                }
                this.f17455D.setAppId(initConfig.getAid());
                this.f17470m = initConfig.getAid();
                this.f17471n = (Application) context.getApplicationContext();
                if (initConfig.isLogEnable()) {
                    if (initConfig.getLogger() != null) {
                        str = this.f17470m;
                        h1Var = new i1(initConfig.getLogger());
                    } else {
                        str = this.f17470m;
                        h1Var = new h1(this);
                    }
                    LogProcessorHolder.setProcessor(str, h1Var);
                }
                this.f17455D.info("AppLog init begin...", new Object[0]);
                if (!initConfig.isMonitorEnabled() && !k2.a(initConfig)) {
                    initConfig.getUriConfig();
                }
                initMetaSec(context);
                if (TextUtils.isEmpty(initConfig.getSpName())) {
                    initConfig.setSpName(com.bytedance.bdtracker.b.a(this, "applog_stats"));
                }
                this.f17472o = new q1(this, this.f17471n, initConfig);
                this.f17473p = new s1(this, this.f17471n, this.f17472o);
                c();
                this.f17474q = new e0(this, this.f17472o, this.f17473p, this.f17464e);
                LogUtils.sendJsonFetcher("init_begin", new e(this, initConfig));
                this.f17475r = w.a(this.f17471n);
                this.f17476s = new ViewExposureManager(this);
                if (AppCrashType.hasJavaCrashType(initConfig.getTrackCrashType()) || initConfig.isMonitorEnabled()) {
                    n0.a();
                }
                this.f17469l = 1;
                this.f17478u = initConfig.autoStart();
                LogUtils.sendString("init_end", this.f17470m);
                this.f17455D.info("AppLog init end", new Object[0]);
                if (l0.b.a(SimulateLaunchActivity.entryAppId, this.f17470m)) {
                    r3.a(this);
                }
                this.f17472o.k();
                i2 monitor = getMonitor();
                Intrinsics.checkParameterIsNotNull("sdk_init", "metricsName");
                l2.a(monitor, "sdk_init", (String) null, jElapsedRealtime);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void initH5Bridge(View view, String str) {
        Class<?> clsB = l0.b.b("com.bytedance.applog.tracker.WebViewUtil");
        if (clsB == null) {
            this.f17455D.warn("No WebViewUtil class, and will not initialize h5 bridge", new Object[0]);
            return;
        }
        try {
            Method declaredMethod = clsB.getDeclaredMethod("injectWebViewBridges", View.class, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, view, str);
        } catch (Throwable th) {
            this.f17455D.error("Initialize h5 bridge failed", th, new Object[0]);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void initMetaSec(Context context) {
        if (getInitConfig() == null || getInitConfig().isMetaSecEnabled()) {
            Class<?> clsB = l0.b.b("com.bytedance.applog.metasec.AppLogSecHelper");
            if (clsB == null) {
                this.f17455D.debug("No AppLogSecHelper class, and will not init", new Object[0]);
                return;
            }
            try {
                Method declaredMethod = clsB.getDeclaredMethod("init", IAppLogInstance.class, Context.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, this, context);
            } catch (Throwable th) {
                this.f17455D.error("Initialize AppLogSecHelper failed", th, new Object[0]);
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void initWebViewBridge(View view, String str) {
        Class<?> clsB = l0.b.b("com.bytedance.applog.tracker.WebViewUtil");
        if (clsB != null) {
            try {
                clsB.getMethod("injectWebViewBridges", View.class, String.class).invoke(null, view, str);
            } catch (Throwable th) {
                this.f17455D.error("Init webview bridge failed", th, new Object[0]);
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isAutoTrackClickIgnored(View view) {
        if (view == null) {
            return false;
        }
        if (this.f17466g.contains(l0.b.b(view))) {
            return true;
        }
        Iterator<Class<?>> it = this.f17467h.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isAutoTrackPageIgnored(Class<?> cls) {
        if (cls == null) {
            return false;
        }
        String canonicalName = cls.getCanonicalName();
        if (TextUtils.isEmpty(canonicalName)) {
            return false;
        }
        return this.f17465f.contains(Integer.valueOf(canonicalName.hashCode()));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isBavEnabled() {
        return this.f17474q != null && this.f17474q.g();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isH5BridgeEnable() {
        return getInitConfig() != null && getInitConfig().isH5BridgeEnable();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isH5CollectEnable() {
        return getInitConfig() != null && getInitConfig().isH5CollectEnable();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isNewUser() {
        if (a("isNewUser")) {
            return false;
        }
        return this.f17473p.f17927e;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean isPrivacyMode() {
        return this.f17481x;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean manualActivate() {
        if (b("manualActivate")) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = this.f17474q.a(false);
        l2.a(getMonitor(), "api_usage", "manualActivate", jElapsedRealtime);
        return zA;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public EventBuilder newEvent(String str) {
        return new EventBuilder(this).setEvent(str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onActivityPause() {
        if (this.f17475r != null) {
            this.f17475r.onActivityPaused(null);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onActivityResumed(Activity activity, int i7) {
        if (this.f17475r != null) {
            this.f17475r.a(activity, i7);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str, Bundle bundle) {
        onEventV3(str, bundle, 0);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onMiscEvent(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
            this.f17455D.warn("call onMiscEvent with invalid params", new Object[0]);
            return;
        }
        this.f17455D.debug(Arrays.asList("customEvent", "miscEvent"), "logType:{} params:{} ", str, jSONObject.toString());
        try {
            jSONObject.put("log_type", str);
            receive(new w3("log_data", jSONObject));
        } catch (Throwable th) {
            this.f17455D.error("call onMiscEvent error", th, new Object[0]);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onPause(Context context) {
        if (context instanceof Activity) {
            onActivityPause();
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onResume(Context context) {
        if (context instanceof Activity) {
            onActivityResumed((Activity) context, context.hashCode());
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void pauseDurationEvent(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (l0.b.a(TextUtils.isEmpty(str), "Event name must not empty!")) {
            return;
        }
        k0 k0Var = this.f17468i.get(str);
        if (l0.b.a((Object) k0Var, "No duration event with name: " + str)) {
            return;
        }
        k0Var.a(jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileAppend(JSONObject jSONObject) {
        if (b("profileAppend") || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        try {
            if (!l0.b.a(jSONObject, (Class<?>[]) new Class[]{String.class, Integer.class}, (Class<?>[]) new Class[]{String.class})) {
                this.f17455D.warn("only support String、Int、String Array！", new Object[0]);
                return;
            }
        } catch (Throwable th) {
            this.f17455D.error("JSON handle failed", th, new Object[0]);
        }
        b5.a(this.f17455D, jSONObject);
        this.f17474q.b(jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileIncrement(JSONObject jSONObject) {
        if (b("profileIncrement") || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        try {
            if (!l0.b.a(jSONObject, (Class<?>[]) new Class[]{Integer.class}, (Class<?>[]) null)) {
                this.f17455D.warn("only support Int param", new Object[0]);
                return;
            }
        } catch (Throwable th) {
            this.f17455D.error("JSON handle failed", th, new Object[0]);
        }
        b5.a(this.f17455D, jSONObject);
        this.f17474q.c(jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileSet(JSONObject jSONObject) {
        if (b("profileSet") || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        b5.a(this.f17455D, jSONObject);
        this.f17474q.d(jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileSetOnce(JSONObject jSONObject) {
        if (b("profileSetOnce") || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        b5.a(this.f17455D, jSONObject);
        this.f17474q.e(jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void profileUnset(String str) {
        if (b("profileUnset")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, "");
        } catch (Throwable th) {
            this.f17455D.error("JSON handle failed", th, new Object[0]);
        }
        b5.a(this.f17455D, jSONObject);
        this.f17474q.f(jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void pullAbTestConfigs() {
        pullAbTestConfigs(-1, null);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void putCommonParams(Context context, Map<String, String> map, boolean z3, Level level) {
        this.j.a(this.f17473p != null ? this.f17473p.e() : null, z3, map, level);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void receive(t3 t3Var) {
        if (t3Var == null) {
            return;
        }
        t3Var.f17972m = this.f17470m;
        if (this.f17474q == null) {
            this.f17464e.a(t3Var);
        } else {
            this.f17474q.a(t3Var);
        }
        LogUtils.sendObject("event_receive", t3Var);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void registerHeaderCustomCallback(IHeaderCustomTimelyCallback iHeaderCustomTimelyCallback) {
        this.f17479v = iHeaderCustomTimelyCallback;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeAllDataObserver() {
        e1 e1Var = this.f17482y;
        if (e1Var != null) {
            e1Var.f17551a.clear();
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeDataObserver(IDataObserver iDataObserver) {
        e1 e1Var = this.f17482y;
        if (e1Var != null) {
            e1Var.b(iDataObserver);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeEventObserver(IEventObserver iEventObserver) {
        this.f17462c.b(l0.b.a(iEventObserver, (IPresetEventObserver) null));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeHeaderInfo(String str) {
        if (a("removeHeaderInfo")) {
            return;
        }
        this.f17473p.d(str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeOaidObserver(IOaidObserver iOaidObserver) {
        g5.b(iOaidObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeSessionHook(ISessionObserver iSessionObserver) {
        this.f17461b.b(iSessionObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public boolean reportPhoneDetailInfo() {
        return (this.f17473p == null || this.f17473p.k) ? false : true;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void resumeDurationEvent(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (l0.b.a(TextUtils.isEmpty(str), "Event name must not empty!")) {
            return;
        }
        k0 k0Var = this.f17468i.get(str);
        if (l0.b.a((Object) k0Var, "No duration event with name: " + str)) {
            return;
        }
        k0Var.b(jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setALinkListener(IALinkListener iALinkListener) {
        this.f17483z = iALinkListener;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setAccount(Account account) {
        if (a("setAccount")) {
            return;
        }
        v1 v1VarA = this.f17473p.f17931i.a();
        if (!(v1VarA.f18011a instanceof m4)) {
            v1VarA.f18012b = account;
            return;
        }
        s3 s3Var = ((m4) v1VarA.f18011a).f17763c;
        if (s3Var != null) {
            s3Var.a(account);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setActiveCustomParams(IActiveCustomParamsCallback iActiveCustomParamsCallback) {
        this.f17452A = iActiveCustomParamsCallback;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setAppContext(f fVar) {
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setAppLanguageAndRegion(String str, String str2) {
        boolean z3;
        if (b("setAppLanguageAndRegion")) {
            return;
        }
        e0 e0Var = this.f17474q;
        s1 s1Var = e0Var.f17529i;
        boolean z7 = false;
        if (s1Var.a("app_language", (Object) str)) {
            com.bytedance.bdtracker.a.a(s1Var.f17925c.f17884f, "app_language", str);
            z3 = true;
        } else {
            z3 = false;
        }
        s1 s1Var2 = e0Var.f17529i;
        if (s1Var2.a("app_region", (Object) str2)) {
            com.bytedance.bdtracker.a.a(s1Var2.f17925c.f17884f, "app_region", str2);
            z7 = true;
        }
        if (z3 || z7) {
            e0Var.a(e0Var.k);
            e0Var.a(e0Var.f17526f);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setAppTrack(JSONObject jSONObject) {
        if (jSONObject == null || a("setAppTrack")) {
            return;
        }
        s1 s1Var = this.f17473p;
        if (s1Var.a("app_track", jSONObject)) {
            q1 q1Var = s1Var.f17925c;
            com.bytedance.bdtracker.a.a(q1Var.f17882d, "app_track", jSONObject.toString());
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setClipboardEnabled(boolean z3) {
        if (b("setClipboardEnabled")) {
            return;
        }
        this.f17474q.f17516B.f17626a = z3;
        LogUtils.sendJsonFetcher("update_config", new c(z3));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setEncryptAndCompress(boolean z3) {
        this.f17456E = z3;
        if (l0.b.d(this.f17470m)) {
            LogUtils.sendJsonFetcher("update_config", new a(z3));
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setEventFilterByClient(List<String> list, boolean z3) {
        b1 d1Var = null;
        if (list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                d1Var = z3 ? new d1(hashSet, null) : new c1(hashSet, null);
            }
        }
        this.f17480w = d1Var;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setEventHandler(IEventHandler iEventHandler) {
        this.f17454C = iEventHandler;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setExternalAbVersion(String str) {
        if (a("setExternalAbVersion")) {
            return;
        }
        this.f17473p.f(str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setExtraParams(IExtraParams iExtraParams) {
        this.j.f17898a = iExtraParams;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setForbidReportPhoneDetailInfo(boolean z3) {
        if (a("setForbidReportPhoneDetailInfo")) {
            return;
        }
        s1 s1Var = this.f17473p;
        s1Var.k = z3;
        if (!s1Var.r()) {
            s1Var.a("sim_serial_number", (Object) null);
        }
        LogUtils.sendJsonFetcher("update_config", new b(z3));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setGPSLocation(float f5, float f10, String str) {
        if (this.f17473p == null) {
            this.f17455D.warn("Please initialize first", new Object[0]);
        } else {
            this.f17453B = new s(f5, f10, str);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setGoogleAid(String str) {
        if (a("setGoogleAid")) {
            return;
        }
        s1 s1Var = this.f17473p;
        if (s1Var.a("google_aid", (Object) str)) {
            com.bytedance.bdtracker.a.a(s1Var.f17925c.f17884f, "google_aid", str);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setHeaderInfo(String str, Object obj) {
        if (a("setHeaderInfo") || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put(str, obj);
        b5.a(this.f17455D, map);
        this.f17473p.a(map);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setLaunchFrom(int i7) {
        this.f17469l = i7;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setOaidObserver(IOaidObserver iOaidObserver) {
        g5.a(iOaidObserver);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setPrivacyMode(boolean z3) {
        this.f17481x = z3;
        if (l0.b.d(this.f17470m)) {
            LogUtils.sendJsonFetcher("update_config", new C0067d(z3));
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setPullAbTestConfigsThrottleMills(Long l9) {
        if (this.f17474q != null) {
            this.f17474q.a(l9);
        } else {
            new m0().initCause(new AssertionError("Please initialize first")).printStackTrace();
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setRangersEventVerifyEnable(boolean z3, String str) {
        if (b("setRangersEventVerifyEnable")) {
            return;
        }
        e0 e0Var = this.f17474q;
        e0Var.j.removeMessages(15);
        e0Var.j.obtainMessage(15, new Object[]{Boolean.valueOf(z3), str}).sendToTarget();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setTouchPoint(String str) {
        setHeaderInfo("touch_point", str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setTracerData(JSONObject jSONObject) {
        if (a("setTracerData")) {
            return;
        }
        this.f17473p.a("tracer_data", jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setUriRuntime(UriConfig uriConfig) {
        if (b("setUriRuntime")) {
            return;
        }
        e0 e0Var = this.f17474q;
        e0Var.f17533o = uriConfig;
        e0Var.a(e0Var.k);
        if (e0Var.f17525e.f17881c.isAutoActive()) {
            e0Var.a(true);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setUserAgent(String str) {
        if (a("setUserAgent")) {
            return;
        }
        s1 s1Var = this.f17473p;
        if (s1Var.a("user_agent", (Object) str)) {
            com.bytedance.bdtracker.a.a(s1Var.f17925c.f17884f, "user_agent", str);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setUserID(long j) {
        if (b("setUserID")) {
            return;
        }
        this.f17474q.f17532n.f17638a = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.applog.IAppLogInstance
    public void setUserUniqueID(String str) {
        if (this.f17473p != null) {
            setUserUniqueID(str, this.f17473p.l());
            return;
        }
        r4<String> r4Var = this.H;
        r4Var.f17915a = str;
        r4Var.f17916b = true;
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setViewId(Dialog dialog, String str) {
        if (dialog == null || dialog.getWindow() == null) {
            return;
        }
        dialog.getWindow().getDecorView().setTag(R.id.applog_tag_view_id, str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setViewProperties(View view, JSONObject jSONObject) {
        if (view == null || jSONObject == null) {
            return;
        }
        this.f17460a.put(l0.b.b(view), jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void start() {
        if (b("start") || this.f17478u) {
            return;
        }
        this.f17478u = true;
        e0 e0Var = this.f17474q;
        if (e0Var.f17536r) {
            return;
        }
        e0Var.i();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void startDurationEvent(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (l0.b.a(TextUtils.isEmpty(str), "Event name must not empty!")) {
            return;
        }
        k0 k0Var = this.f17468i.get(str);
        if (k0Var == null) {
            k0Var = new k0(this.f17455D, str);
            this.f17468i.put(str, k0Var);
        }
        k0Var.c(jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void startSimulator(String str) {
        if (b("startSimulator")) {
            return;
        }
        e0 e0Var = this.f17474q;
        c0 c0Var = e0Var.f17537s;
        if (c0Var != null) {
            c0Var.f17426d = true;
        }
        Class<?> clsB = l0.b.b("com.bytedance.applog.picker.DomSender");
        if (clsB != null) {
            try {
                e0Var.f17537s = (c0) clsB.getConstructor(e0.class, String.class).newInstance(e0Var, str);
                e0Var.j.sendMessage(e0Var.j.obtainMessage(9, e0Var.f17537s));
            } catch (Throwable th) {
                e0Var.f17524d.f17455D.error("Start simulator failed.", th, new Object[0]);
            }
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void stopDurationEvent(String str, JSONObject jSONObject) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (l0.b.a(TextUtils.isEmpty(str), "Event name must not empty!")) {
            return;
        }
        k0 k0Var = this.f17468i.get(str);
        if (l0.b.a((Object) k0Var, "No duration event with name: " + str)) {
            return;
        }
        long j = 0;
        if (jElapsedRealtime <= 0) {
            IAppLogLogger iAppLogLogger = k0Var.f17706a;
            if (iAppLogLogger != null) {
                iAppLogLogger.warn(4, Z1.a.f(jElapsedRealtime, "End at illegal time: "), new Object[0]);
            }
        } else {
            k0Var.a(jElapsedRealtime);
            IAppLogLogger iAppLogLogger2 = k0Var.f17706a;
            if (iAppLogLogger2 != null) {
                iAppLogLogger2.debug(4, "[DurationEvent:{}] End[ at:{} and duration is {}ms", k0Var.f17707b, Long.valueOf(jElapsedRealtime), Long.valueOf(k0Var.f17709d));
            }
            j = k0Var.f17709d;
        }
        JSONObject jSONObject2 = new JSONObject();
        l0.b.b(jSONObject, jSONObject2);
        try {
            jSONObject2.put("$event_duration", j);
        } catch (Throwable th) {
            this.f17455D.error("JSON handle failed", th, new Object[0]);
        }
        receive(new a4(str, jSONObject2));
        this.f17468i.remove(str);
    }

    public String toString() {
        StringBuilder sbA = com.bytedance.bdtracker.a.a("AppLogInstance{id:");
        sbA.append(f17451K.get());
        sbA.append(";appId:");
        sbA.append(this.f17470m);
        sbA.append("}@");
        sbA.append(hashCode());
        return sbA.toString();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackClick(View view) {
        trackClick(view, null);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackPage(Activity activity) {
        trackPage(activity, (JSONObject) null);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void userProfileSetOnce(JSONObject jSONObject, UserProfileCallback userProfileCallback) {
        if (b("userProfileSetOnce")) {
            return;
        }
        e0 e0Var = this.f17474q;
        if (e0Var.j != null) {
            k3.a(e0Var, 0, jSONObject, userProfileCallback, e0Var.j, false);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void userProfileSync(JSONObject jSONObject, UserProfileCallback userProfileCallback) {
        if (b("userProfileSync")) {
            return;
        }
        e0 e0Var = this.f17474q;
        if (e0Var.j != null) {
            k3.a(e0Var, 1, jSONObject, userProfileCallback, e0Var.j, false);
        }
    }

    public final boolean a(String str) {
        return l0.b.a((Object) this.f17473p, "Call " + str + " before please initialize first");
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void addEventObserver(IEventObserver iEventObserver, IPresetEventObserver iPresetEventObserver) {
        this.f17462c.a(l0.b.a(iEventObserver, iPresetEventObserver));
    }

    public final boolean b(String str) {
        return l0.b.a((Object) this.f17474q, "Call " + str + " before please initialize first");
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str, JSONObject jSONObject) {
        onEventV3(str, jSONObject, 0);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void pullAbTestConfigs(int i7, IPullAbTestConfigCallback iPullAbTestConfigCallback) {
        if (this.f17474q == null) {
            new m0().initCause(new AssertionError("Please initialize first")).printStackTrace();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = this.f17474q.f17521a - Math.abs(jCurrentTimeMillis - this.f17457F);
        if (jAbs < 0) {
            this.f17457F = jCurrentTimeMillis;
            Handler handler = this.f17474q.f17534p;
            handler.sendMessage(handler.obtainMessage(18, i7, -1, iPullAbTestConfigCallback));
        } else if (iPullAbTestConfigCallback != null) {
            iPullAbTestConfigCallback.onThrottle(jAbs);
        } else {
            this.f17455D.warn("Pull ABTest config too frequently", new Object[0]);
        }
        l2.a(getMonitor(), "api_usage", "pullAbTestConfigs", jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void removeEventObserver(IEventObserver iEventObserver, IPresetEventObserver iPresetEventObserver) {
        this.f17462c.b(l0.b.a(iEventObserver, iPresetEventObserver));
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setViewId(View view, String str) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.applog_tag_view_id, str);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackClick(View view, JSONObject jSONObject) {
        v3 v3VarA = l0.b.a(view, false);
        if (v3VarA != null && jSONObject != null) {
            v3VarA.f17974o = jSONObject;
        }
        receive(v3VarA);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackPage(Activity activity, JSONObject jSONObject) {
        a(activity, jSONObject);
    }

    public final void a(Object obj, JSONObject jSONObject) {
        boolean z3;
        if (this.f17475r == null || obj == null) {
            return;
        }
        a4 a4Var = new a4("bav2b_page", true);
        JSONObject jSONObject2 = new JSONObject();
        String name = obj.getClass().getName();
        Iterator<Class<?>> it = u4.f17994d.iterator();
        while (true) {
            if (!it.hasNext()) {
                z3 = false;
                break;
            }
            if (it.next().isInstance(obj)) {
                Activity activity = null;
                try {
                    activity = (Activity) obj.getClass().getMethod("getActivity", null).invoke(obj, null);
                } catch (Throwable unused) {
                }
                if (activity != null) {
                    name = activity.getClass().getName() + ":" + name;
                }
                z3 = true;
            }
        }
        try {
            jSONObject2.put("page_key", name);
            jSONObject2.put("is_fragment", z3);
            jSONObject2.put("duration", 1000L);
            jSONObject2.put("page_title", u4.c(obj));
            jSONObject2.put("page_path", u4.b(obj));
            jSONObject2.put("is_custom", true);
            l0.b.b(jSONObject, jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        a4Var.f17974o = jSONObject2;
        receive(a4Var);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str) {
        onEventV3(str, (JSONObject) null, 0);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setHeaderInfo(HashMap<String, Object> map) {
        if (a("setHeaderInfo")) {
            return;
        }
        b5.a(this.f17455D, map);
        this.f17473p.a(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.applog.IAppLogInstance
    public void setUserUniqueID(String str, String str2) {
        if (this.f17473p == null) {
            r4<String> r4Var = this.H;
            r4Var.f17915a = str;
            r4Var.f17916b = true;
            r4<String> r4Var2 = this.f17459I;
            r4Var2.f17915a = str2;
            r4Var2.f17916b = true;
            return;
        }
        if (b("setUserUniqueID")) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e0 e0Var = this.f17474q;
        String strK = e0Var.f17529i.k();
        String strL = e0Var.f17529i.l();
        if (!l0.b.a(str, strK) || !l0.b.a(str2, strL)) {
            boolean z3 = false;
            e0Var.a((String[]) null, false);
            ArrayList arrayList = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            d4 d4VarA = w.a();
            boolean zD = l0.b.d(e0Var.f17532n.a());
            if (zD && d4VarA != null) {
                d4VarA = (d4) d4VarA.m21clone();
                d4VarA.f17972m = e0Var.f17524d.f17470m;
                long j = jCurrentTimeMillis - d4VarA.f17964c;
                d4VarA.a(jCurrentTimeMillis);
                if (j < 0) {
                    j = 0;
                }
                d4VarA.f17500s = j;
                d4VarA.f17496B = e0Var.f17532n.b();
                e0Var.f17532n.a(e0Var.f17524d, d4VarA);
                arrayList.add(d4VarA);
            }
            e0Var.a(str, str2);
            if (d4VarA == null) {
                d4VarA = w.f18036l;
            } else {
                z3 = true;
            }
            if (zD && d4VarA != null) {
                d4 d4Var = (d4) d4VarA.m21clone();
                d4Var.a(jCurrentTimeMillis + 1);
                d4Var.f17500s = -1L;
                e0Var.f17532n.a(e0Var.f17524d, d4Var, arrayList, true).f17414v = e0Var.f17532n.b();
                if (z3) {
                    e0Var.f17532n.a(e0Var.f17524d, d4Var);
                    arrayList.add(d4Var);
                }
            }
            if (!arrayList.isEmpty()) {
                e0Var.c().f18088c.b(arrayList);
            }
            e0Var.a(e0Var.f17530l);
        }
        l2.a(getMonitor(), "api_usage", "setUserUniqueID", jElapsedRealtime);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void setViewId(Object obj, String str) {
        if (obj == null) {
            return;
        }
        if (!l0.b.a(obj, "android.support.v7.app.AlertDialog", "androidx.appcompat.app.AlertDialog")) {
            this.f17455D.warn("Only support AlertDialog view", new Object[0]);
            return;
        }
        try {
            Window window = (Window) obj.getClass().getMethod("getWindow", null).invoke(obj, null);
            if (window != null) {
                window.getDecorView().setTag(R.id.applog_tag_view_id, str);
            }
        } catch (NoSuchMethodException e2) {
            this.f17455D.error("Not found getWindow method in alertDialog", e2, new Object[0]);
        } catch (Throwable th) {
            this.f17455D.error("Cannot set viewId for alertDialog", th, new Object[0]);
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackPage(Object obj) {
        trackPage(obj, (JSONObject) null);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str, Bundle bundle, int i7) {
        JSONObject jSONObject = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        for (String str2 : bundle.keySet()) {
                            jSONObject2.put(str2, bundle.get(str2));
                        }
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject = jSONObject2;
                        this.f17455D.error("Parse event params failed", th, new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        onEventV3(str, jSONObject, i7);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void receive(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (String str : strArr) {
        }
        if (this.f17474q == null) {
            this.f17464e.a(strArr);
            return;
        }
        e0 e0Var = this.f17474q;
        e0Var.f17534p.removeMessages(4);
        e0Var.f17534p.obtainMessage(4, strArr).sendToTarget();
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void trackPage(Object obj, JSONObject jSONObject) {
        a(obj, jSONObject);
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void onEventV3(String str, JSONObject jSONObject, int i7) {
        if (TextUtils.isEmpty(str)) {
            this.f17455D.error("event name is empty", new Object[0]);
            return;
        }
        this.f17455D.debug(Arrays.asList("customEvent", "eventV3"), "event:{} type:{} params:{} ", str, Integer.valueOf(i7), jSONObject != null ? jSONObject.toString() : null);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        b5.a(this.f17455D, str, jSONObject);
        receive(new a4(this.f17470m, str, false, jSONObject != null ? jSONObject.toString() : null, i7));
        i2 monitor = getMonitor();
        String sessionId = getSessionId();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        w2 w2Var = new w2();
        w2Var.f18042a = "onEventV3";
        w2Var.f18043b = jElapsedRealtime2 - jElapsedRealtime;
        if (monitor != null) {
            ((n2) monitor).a(w2Var);
        }
        if (monitor != null) {
            if (sessionId == null) {
                sessionId = "";
            }
            ((n2) monitor).a(new u2(0L, sessionId, 1L));
        }
    }

    @Override // com.bytedance.applog.IAppLogInstance
    public void init(Context context, InitConfig initConfig, Activity activity) {
        init(context, initConfig);
        if (this.f17475r == null || activity == null) {
            return;
        }
        this.f17475r.onActivityCreated(activity, null);
        this.f17475r.onActivityResumed(activity);
    }
}
