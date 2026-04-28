package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.AbstractC1110n0;
import com.applovin.impl.C1087c;
import com.applovin.impl.C1093f;
import com.applovin.impl.C1099i;
import com.applovin.impl.C1108m0;
import com.applovin.impl.C1114p0;
import com.applovin.impl.C1133z0;
import com.applovin.impl.a1;
import com.applovin.impl.a3;
import com.applovin.impl.a7;
import com.applovin.impl.b3;
import com.applovin.impl.e1;
import com.applovin.impl.e2;
import com.applovin.impl.e4;
import com.applovin.impl.f3;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.h5;
import com.applovin.impl.j3;
import com.applovin.impl.k3;
import com.applovin.impl.k4;
import com.applovin.impl.l2;
import com.applovin.impl.l3;
import com.applovin.impl.l4;
import com.applovin.impl.m1;
import com.applovin.impl.m4;
import com.applovin.impl.m6;
import com.applovin.impl.mediation.MaxSegmentCollectionImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.n3;
import com.applovin.impl.n4;
import com.applovin.impl.o4;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.q5;
import com.applovin.impl.r2;
import com.applovin.impl.r5;
import com.applovin.impl.s6;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u7;
import com.applovin.impl.w3;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.impl.y6;
import com.applovin.impl.y7;
import com.applovin.impl.z6;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static k f15684C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    protected static Context f15685D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private static boolean f15686E0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private static final boolean f15688G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private static volatile C1087c f15689H0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakReference f15722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f15724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f15726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f15728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f15730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f15732h;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private com.applovin.impl.mediation.e f15735i0;
    private final AppLovinSdkSettings j;
    private MaxSegmentCollection k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private List f15737k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f15738l;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f15746p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile AppLovinSdk f15747q;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private String f15756u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private AppLovinSdkInitializationConfiguration f15758v0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private AppLovinSdk.SdkInitializationListener f15764y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private AppLovinSdk.SdkInitializationListener f15766z0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private static final Object f15690I0 = new Object();

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private static final long f15687F0 = System.currentTimeMillis();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f15734i = new AtomicBoolean();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicReference f15739m = new AtomicReference();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicReference f15741n = new AtomicReference();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AtomicReference f15743o = new AtomicReference();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AtomicReference f15745p = new AtomicReference();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final o f15749r = new o(this);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final C1093f f15751s = new C1093f(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final r2 f15753t = new r2(this);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final m1 f15755u = new m1(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final y6 f15757v = new y6(this);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicReference f15759w = new AtomicReference();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicReference f15761x = new AtomicReference();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicReference f15763y = new AtomicReference();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final AtomicReference f15765z = new AtomicReference();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final AtomicReference f15691A = new AtomicReference();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final AtomicReference f15693B = new AtomicReference();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final AtomicReference f15695C = new AtomicReference();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final AtomicReference f15696D = new AtomicReference();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final AtomicReference f15697E = new AtomicReference();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final AtomicReference f15698F = new AtomicReference();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final AtomicReference f15699G = new AtomicReference();
    private final AtomicReference H = new AtomicReference();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final AtomicReference f15700I = new AtomicReference();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final AtomicReference f15701J = new AtomicReference();

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final AtomicReference f15702K = new AtomicReference();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final AtomicReference f15703L = new AtomicReference();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final AtomicReference f15704M = new AtomicReference();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final AtomicReference f15705N = new AtomicReference();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final AtomicReference f15706O = new AtomicReference();

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final AtomicReference f15707P = new AtomicReference();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final AtomicReference f15708Q = new AtomicReference();

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final AtomicReference f15709R = new AtomicReference();

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final AtomicReference f15710S = new AtomicReference();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final AtomicReference f15711T = new AtomicReference();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final AtomicReference f15712U = new AtomicReference();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final AtomicReference f15713V = new AtomicReference();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final AtomicReference f15714W = new AtomicReference();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final AtomicReference f15715X = new AtomicReference();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final AtomicReference f15716Y = new AtomicReference();

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final AtomicReference f15717Z = new AtomicReference();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final AtomicReference f15719a0 = new AtomicReference();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final AtomicReference f15721b0 = new AtomicReference();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final AtomicReference f15723c0 = new AtomicReference();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final AtomicReference f15725d0 = new AtomicReference();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final AtomicReference f15727e0 = new AtomicReference();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final AtomicReference f15729f0 = new AtomicReference();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final AtomicReference f15731g0 = new AtomicReference();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final AtomicReference f15733h0 = new AtomicReference();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final AtomicReference f15736j0 = new AtomicReference();
    private final Object l0 = new Object();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final AtomicBoolean f15740m0 = new AtomicBoolean(true);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final AtomicBoolean f15742n0 = new AtomicBoolean();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final AtomicBoolean f15744o0 = new AtomicBoolean();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f15748q0 = false;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f15750r0 = false;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f15752s0 = false;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f15754t0 = 0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final Object f15760w0 = new Object();

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private SdkConfigurationImpl f15762x0 = new SdkConfigurationImpl(this);

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final w4 f15692A0 = new f6(this, true, "scheduleAdLoadIntegrationError", new x(2, this));

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final w4 f15694B0 = new f6(this, true, "sdkInit", new x(3, this));

    public class a implements h5.b {
        public a() {
        }

        @Override // com.applovin.impl.h5.b
        public void a(JSONObject jSONObject) {
            boolean zIsValid = JsonUtils.isValid(jSONObject);
            k.this.c(jSONObject);
            if (((Boolean) k.this.a(g3.f13946C7)).booleanValue()) {
                k kVar = k.this;
                kVar.f15735i0 = new com.applovin.impl.mediation.e(kVar);
            }
            k.this.m().a();
            AbstractC1110n0.a(jSONObject, zIsValid, k.this);
            Boolean bool = JsonUtils.getBoolean(jSONObject, "smd", Boolean.FALSE);
            k.this.U().a(bool.booleanValue(), JsonUtils.getInt(jSONObject, "smd_delay_sec", 2));
            k.this.E().b();
            k kVar2 = k.this;
            kVar2.f15737k0 = kVar2.a(jSONObject);
            if (zIsValid) {
                k.this.f15762x0.setEnabledAmazonAdUnitIds(CollectionUtils.explode(JsonUtils.getString(jSONObject, "eaaui", "")));
            }
            k.this.s0().a(jSONObject);
            k.this.b(jSONObject);
            l2.b(((Boolean) k.this.a(l4.S5)).booleanValue());
            l2.a(((Boolean) k.this.a(l4.f14398T5)).booleanValue());
            k.this.Q0();
            if (!((Boolean) k.this.a(l4.f14409V2)).booleanValue() || zIsValid || !AbstractC1110n0.a(k.o())) {
                k.this.O0();
                return;
            }
            k.this.O();
            if (o.a()) {
                k.this.O().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
            }
            k.this.T0();
        }
    }

    public class b implements C1114p0.c {
        public b() {
        }

        @Override // com.applovin.impl.C1114p0.c
        public void a(C1114p0.b bVar) {
            k.this.O();
            if (o.a()) {
                k.this.O().a("AppLovinSdk", "Terms and Privacy Policy flow completed with status: " + bVar);
            }
            k.this.f15744o0.set(bVar.b());
            if (!bVar.a()) {
                k.this.c("Initializing SDK in MAX environment...");
                return;
            }
            k.this.O();
            if (o.a()) {
                k.this.O().a("AppLovinSdk", "Re-initializing SDK with the updated privacy settings...");
            }
            k.this.S0();
            k.this.R0();
        }
    }

    public class c implements h5.b {
        public c() {
        }

        @Override // com.applovin.impl.h5.b
        public void a(JSONObject jSONObject) {
            k.this.c(jSONObject);
            k.this.f15734i.set(false);
            k.this.O0();
        }
    }

    public class d implements n3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f15770a;

        public d(n3 n3Var) {
            this.f15770a = n3Var;
        }

        @Override // com.applovin.impl.n3.a
        public void a() {
            k.this.O();
            if (o.a()) {
                k.this.O().d("AppLovinSdk", "Connected to internet - re-initializing SDK");
            }
            synchronized (k.this.l0) {
                try {
                    if (!k.this.f15746p0) {
                        k.this.S0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f15770a.b(this);
        }

        @Override // com.applovin.impl.n3.a
        public void b() {
        }
    }

    static {
        try {
            AppLovinSdkUtils.runOnUiThread(new H4.a(12));
            f15688G0 = true;
        } catch (Throwable unused) {
            f15688G0 = false;
        }
    }

    public k(AppLovinSdkSettings appLovinSdkSettings, Context context) {
        this.f15746p0 = false;
        f15684C0 = this;
        this.j = appLovinSdkSettings;
        this.f15724d = System.currentTimeMillis();
        this.f15746p0 = true;
        if (!F0()) {
            throw new RuntimeException("As of version 12.0.0, the AppLovin MAX SDK requires Java 8. For more information visit our docs: https://developers.applovin.com/en/android/overview/integration");
        }
        f15685D0 = context.getApplicationContext();
        if (context instanceof Activity) {
            this.f15722c = new WeakReference((Activity) context);
        }
    }

    private void A0() {
        Context context = f15685D0;
        o oVarO = O();
        o4 o4VarP0 = p0();
        C1114p0 c1114p0Y = y();
        a(context);
        m0();
        j();
        p();
        c0();
        S().a(MaxAdapter.InitializationStatus.INITIALIZING);
        NativeCrashReporter.a(this);
        String str = this.f15718a;
        if (str == null || str.length() != 86) {
            o.h("AppLovinSdk", "SDK key provided is invalid (" + this.f15718a + "). Expected length: 86 characters.\n\nStack trace:\n" + Log.getStackTraceString(new Throwable()));
        }
        if (StringUtils.isValidString(this.f15720b) && this.f15720b.length() != 36) {
            String strI = com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("Axon event key length "), this.f15720b, " is invalid - expected 36");
            if (a7.c(this)) {
                throw new IllegalArgumentException(strI);
            }
            o.h("AppLovinSdk", strI);
        }
        if (c1114p0Y.l()) {
            String str2 = "Terms Flow has been replaced. " + c1114p0Y.g();
            if (a7.c(this)) {
                throw new IllegalStateException(str2);
            }
            o.h("AppLovinSdk", str2);
        }
        if (a7.i()) {
            o.h("AppLovinSdk", "Failed to find class for name: com.applovin.sdk.AppLovinSdk. Please ensure proguard rules have not been omitted from the build.");
        }
        if (!a7.b(this)) {
            o.h("AppLovinSdk", "Detected non-Android core JSON library. Please double-check that none of your third party libraries include custom implementation of org.json.JSONObject.");
        }
        if (a7.k(context)) {
            this.j.setVerboseLogging(true);
        }
        o0().a(l4.k, Boolean.valueOf(this.j.isVerboseLoggingEnabled()));
        l3.d(this);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        n4 n4Var = n4.f15102c;
        if (TextUtils.isEmpty((String) o4VarP0.a(n4Var, (Object) null, defaultSharedPreferences))) {
            this.f15750r0 = true;
            o4VarP0.b(n4Var, Boolean.toString(true), defaultSharedPreferences);
        } else {
            o4VarP0.b(n4Var, Boolean.toString(false), defaultSharedPreferences);
        }
        n4 n4Var2 = n4.f15103d;
        if (((Boolean) o4VarP0.a(n4Var2, Boolean.FALSE)).booleanValue()) {
            if (o.a()) {
                oVarO.a("AppLovinSdk", "Initializing SDK for non-maiden launch");
            }
            this.f15752s0 = true;
        } else {
            if (o.a()) {
                oVarO.a("AppLovinSdk", "Initializing SDK for maiden launch");
            }
            o4VarP0.b(n4Var2, Boolean.TRUE);
            o4VarP0.b(n4.f15115r, Boolean.valueOf(c1114p0Y.j()));
        }
        n4 n4Var3 = n4.f15104e;
        this.f15728f = ((Long) o4VarP0.a(n4Var3, 0L)).longValue() + 1;
        p0().b(n4Var3, Long.valueOf(this.f15728f));
        n4 n4Var4 = n4.f15105f;
        this.f15730g = (Long) o4VarP0.a(n4Var4, null);
        p0().b(n4Var4, Long.valueOf(f15687F0));
        n4 n4Var5 = n4.f15106g;
        String str3 = (String) o4VarP0.a(n4Var5, null);
        if (StringUtils.isValidString(str3)) {
            if (AppLovinSdk.VERSION_CODE > a7.g(str3)) {
                o4VarP0.b(n4Var5, AppLovinSdk.VERSION);
            }
        } else {
            o4VarP0.b(n4Var5, AppLovinSdk.VERSION);
        }
        v0().d(y1.f16323e, CollectionUtils.map("details", "isInitProviderContextSet=" + f15686E0));
    }

    public static boolean F0() {
        return f15688G0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0() {
        if (q0().d()) {
            return;
        }
        O();
        if (o.a()) {
            O().a("AppLovinSdk", "Timing out adapters init...");
        }
        q0().e();
        b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0() {
        r5 r5VarQ0 = q0();
        int i7 = this.f15754t0 + 1;
        this.f15754t0 = i7;
        r5VarQ0.a((w4) new h5(i7, this, new c()), r5.b.CORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0() {
        if (G0()) {
            e2.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0() {
        synchronized (this.l0) {
            try {
                boolean zA = AbstractC1110n0.a(o());
                if (!G0()) {
                    O();
                    if (o.a()) {
                        O().a("AppLovinSdk", "non-MAX mediation detected, mediation provider is: " + V());
                    }
                }
                if (!((Boolean) a(l4.f14416W2)).booleanValue() || zA) {
                    S0();
                }
                if (((Boolean) a(l4.f14409V2)).booleanValue() && !zA) {
                    O();
                    if (o.a()) {
                        O().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                    }
                    T0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private r N0() {
        if (!e4.f(f15685D0)) {
            return null;
        }
        try {
            return new r(this);
        } catch (Throwable th) {
            o.b("AppLovinSdk", "Failed to initialize Privacy Sandbox Service", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O0() {
        Long l9 = (Long) a(l4.f14471e3);
        if (l9.longValue() >= 0 && this.f15734i.compareAndSet(false, true)) {
            u7.a(l9.longValue(), false, this, new x(1, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q0() {
        if (!G0()) {
            c("Initializing SDK in non-MAX environment...");
            return;
        }
        if (!this.f15742n0.compareAndSet(false, true)) {
            c("Consent flow is already shown. Initializing SDK in MAX environment...");
        } else if (!y().j()) {
            c("Consent flow is not enabled. Initializing SDK in MAX environment...");
        } else {
            y().a(u0(), new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0() {
        n3 n3VarC0 = c0();
        n3VarC0.a(new d(n3VarC0));
    }

    private Map W() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) a(l4.f14431Y3)));
        } catch (JSONException unused) {
            return Collections.emptyMap();
        }
    }

    public static Context o() {
        return f15685D0;
    }

    public a1 A() {
        Object a1Var = this.f15713V.get();
        if (a1Var == null) {
            synchronized (this.f15713V) {
                try {
                    a1Var = this.f15713V.get();
                    if (a1Var == null) {
                        a1Var = new a1(this);
                        this.f15713V.set(a1Var);
                    }
                } finally {
                }
            }
        }
        if (a1Var == this.f15713V) {
            a1Var = null;
        }
        return (a1) a1Var;
    }

    public l B() {
        Object lVar = this.f15691A.get();
        if (lVar == null) {
            synchronized (this.f15691A) {
                try {
                    lVar = this.f15691A.get();
                    if (lVar == null) {
                        lVar = new l(this);
                        this.f15691A.set(lVar);
                    }
                } finally {
                }
            }
        }
        if (lVar == this.f15691A) {
            lVar = null;
        }
        return (l) lVar;
    }

    public boolean B0() {
        boolean z3;
        synchronized (this.l0) {
            z3 = this.f15748q0;
        }
        return z3;
    }

    public e1 C() {
        Object e1Var = this.f15697E.get();
        if (e1Var == null) {
            synchronized (this.f15697E) {
                try {
                    e1Var = this.f15697E.get();
                    if (e1Var == null) {
                        e1Var = new e1(this);
                        this.f15697E.set(e1Var);
                    }
                } finally {
                }
            }
        }
        if (e1Var == this.f15697E) {
            e1Var = null;
        }
        return (e1) e1Var;
    }

    public boolean C0() {
        return this.f15750r0;
    }

    public String D() {
        return this.f15756u0;
    }

    public boolean D0() {
        boolean z3;
        synchronized (this.f15760w0) {
            z3 = this.f15758v0 != null;
        }
        return z3;
    }

    public m1 E() {
        return this.f15755u;
    }

    public boolean E0() {
        boolean z3;
        synchronized (this.l0) {
            z3 = this.f15746p0;
        }
        return z3;
    }

    public String F() {
        return w0().d();
    }

    public EventServiceImpl G() {
        Object eventServiceImpl = this.f15743o.get();
        if (eventServiceImpl == null) {
            synchronized (this.f15743o) {
                try {
                    eventServiceImpl = this.f15743o.get();
                    if (eventServiceImpl == null) {
                        eventServiceImpl = new EventServiceImpl(this);
                        this.f15743o.set(eventServiceImpl);
                    }
                } finally {
                }
            }
        }
        if (eventServiceImpl == this.f15743o) {
            eventServiceImpl = null;
        }
        return (EventServiceImpl) eventServiceImpl;
    }

    public boolean G0() {
        return StringUtils.containsIgnoreCase(V(), AppLovinMediationProvider.MAX);
    }

    public m H() {
        Object mVar = this.H.get();
        if (mVar == null) {
            synchronized (this.H) {
                try {
                    mVar = this.H.get();
                    if (mVar == null) {
                        mVar = new m(this);
                        this.H.set(mVar);
                    }
                } finally {
                }
            }
        }
        if (mVar == this.H) {
            mVar = null;
        }
        return (m) mVar;
    }

    public boolean H0() {
        return a7.a("com.unity3d.player.UnityPlayerActivity");
    }

    public n I() {
        Object nVar = this.f15701J.get();
        if (nVar == null) {
            synchronized (this.f15701J) {
                try {
                    nVar = this.f15701J.get();
                    if (nVar == null) {
                        nVar = new n(this);
                        this.f15701J.set(nVar);
                    }
                } finally {
                }
            }
        }
        if (nVar == this.f15701J) {
            nVar = null;
        }
        return (n) nVar;
    }

    public Activity J() {
        WeakReference weakReference;
        if (!((Boolean) a(l4.f14531m4)).booleanValue() || (weakReference = this.f15722c) == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public AppLovinSdkInitializationConfiguration K() {
        return this.f15758v0;
    }

    public long L() {
        return this.f15724d;
    }

    public Long M() {
        return this.f15730g;
    }

    public void M0() {
        b(false);
    }

    public long N() {
        return this.f15728f;
    }

    public o O() {
        return this.f15749r;
    }

    public r2 P() {
        return this.f15753t;
    }

    public void P0() {
        if (StringUtils.isValidString(this.f15738l)) {
            return;
        }
        this.f15738l = AppLovinMediationProvider.MAX;
    }

    public com.applovin.impl.mediation.d Q() {
        Object dVar = this.f15733h0.get();
        if (dVar == null) {
            synchronized (this.f15733h0) {
                try {
                    dVar = this.f15733h0.get();
                    if (dVar == null) {
                        dVar = new com.applovin.impl.mediation.d(this);
                        this.f15733h0.set(dVar);
                    }
                } finally {
                }
            }
        }
        if (dVar == this.f15733h0) {
            dVar = null;
        }
        return (com.applovin.impl.mediation.d) dVar;
    }

    public com.applovin.impl.mediation.e R() {
        return this.f15735i0;
    }

    public void R0() {
        u().a();
    }

    public com.applovin.impl.mediation.f S() {
        Object fVar = this.f15723c0.get();
        if (fVar == null) {
            synchronized (this.f15723c0) {
                try {
                    fVar = this.f15723c0.get();
                    if (fVar == null) {
                        fVar = new com.applovin.impl.mediation.f(this);
                        this.f15723c0.set(fVar);
                    }
                } finally {
                }
            }
        }
        if (fVar == this.f15723c0) {
            fVar = null;
        }
        return (com.applovin.impl.mediation.f) fVar;
    }

    public void S0() {
        synchronized (this.l0) {
            this.f15746p0 = true;
            q0().f();
            d();
        }
    }

    public com.applovin.impl.mediation.g T() {
        Object gVar = this.f15721b0.get();
        if (gVar == null) {
            synchronized (this.f15721b0) {
                try {
                    gVar = this.f15721b0.get();
                    if (gVar == null) {
                        gVar = new com.applovin.impl.mediation.g(this);
                        this.f15721b0.set(gVar);
                    }
                } finally {
                }
            }
        }
        if (gVar == this.f15721b0) {
            gVar = null;
        }
        return (com.applovin.impl.mediation.g) gVar;
    }

    public f3 U() {
        Object f3Var = this.f15729f0.get();
        if (f3Var == null) {
            synchronized (this.f15729f0) {
                try {
                    f3Var = this.f15729f0.get();
                    if (f3Var == null) {
                        f3Var = new f3(this);
                        this.f15729f0.set(f3Var);
                    }
                } finally {
                }
            }
        }
        if (f3Var == this.f15729f0) {
            f3Var = null;
        }
        return (f3) f3Var;
    }

    public void U0() {
        o.h("AppLovinSdk", "Resetting SDK state...");
        o0().a();
        o0().e();
        if (this.f15740m0.compareAndSet(true, false)) {
            S0();
        } else {
            this.f15740m0.set(true);
        }
    }

    public String V() {
        return this.f15738l;
    }

    public void V0() {
        if (StringUtils.isValidString(this.f15756u0)) {
            return;
        }
        this.f15756u0 = AppLovinMediationProvider.MAX;
        O();
        if (o.a()) {
            O().a("AppLovinSdk", "Detected mediation provider: MAX");
        }
    }

    public void W0() {
        z().n();
    }

    public MediationServiceImpl X() {
        Object mediationServiceImpl = this.f15725d0.get();
        if (mediationServiceImpl == null) {
            synchronized (this.f15725d0) {
                try {
                    mediationServiceImpl = this.f15725d0.get();
                    if (mediationServiceImpl == null) {
                        mediationServiceImpl = new MediationServiceImpl(this);
                        this.f15725d0.set(mediationServiceImpl);
                    }
                } finally {
                }
            }
        }
        if (mediationServiceImpl == this.f15725d0) {
            mediationServiceImpl = null;
        }
        return (MediationServiceImpl) mediationServiceImpl;
    }

    public void X0() {
        a((Map) null);
    }

    public j3 Y() {
        Object j3Var = this.f15765z.get();
        if (j3Var == null) {
            synchronized (this.f15765z) {
                try {
                    j3Var = this.f15765z.get();
                    if (j3Var == null) {
                        j3Var = new j3(this);
                        this.f15765z.set(j3Var);
                    }
                } finally {
                }
            }
        }
        if (j3Var == this.f15765z) {
            j3Var = null;
        }
        return (j3) j3Var;
    }

    public void Y0() {
        if (AppLovinMediationProvider.ADMOB.equalsIgnoreCase(this.f15738l) && ((Boolean) a(l4.f14280C3)).booleanValue()) {
            String str = (String) a(l4.f14272B3);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            String str2 = AppLovinSdk.VERSION;
            sb2.append(str2);
            sb2.append(".");
            if (str.startsWith(sb2.toString())) {
                return;
            }
            String strI = AbstractC4549a.i("Mismatched AdMob adapter (", str, ") and AppLovin SDK (", str2, ") versions detected, which may cause compatibility issues.");
            o.h("AppLovinSdk", strI);
            AppLovinSdkUtils.runOnUiThread(true, new u(3, this, strI));
        }
    }

    public k3 Z() {
        Object k3Var = this.f15727e0.get();
        if (k3Var == null) {
            synchronized (this.f15727e0) {
                try {
                    k3Var = this.f15727e0.get();
                    if (k3Var == null) {
                        k3Var = new k3();
                        this.f15727e0.set(k3Var);
                    }
                } finally {
                }
            }
        }
        if (k3Var == this.f15727e0) {
            k3Var = null;
        }
        return (k3) k3Var;
    }

    public p a0() {
        Object pVar = this.f15731g0.get();
        if (pVar == null) {
            synchronized (this.f15731g0) {
                try {
                    pVar = this.f15731g0.get();
                    if (pVar == null) {
                        pVar = new p(this);
                        this.f15731g0.set(pVar);
                    }
                } finally {
                }
            }
        }
        if (pVar == this.f15731g0) {
            pVar = null;
        }
        return (p) pVar;
    }

    public AppLovinNativeAdService b0() {
        Object appLovinNativeAdService = this.f15741n.get();
        if (appLovinNativeAdService == null) {
            synchronized (this.f15741n) {
                try {
                    appLovinNativeAdService = this.f15741n.get();
                    if (appLovinNativeAdService == null) {
                        appLovinNativeAdService = new AppLovinNativeAdService(this);
                        this.f15741n.set(appLovinNativeAdService);
                    }
                } finally {
                }
            }
        }
        if (appLovinNativeAdService == this.f15741n) {
            appLovinNativeAdService = null;
        }
        return (AppLovinNativeAdService) appLovinNativeAdService;
    }

    public n3 c0() {
        Object n3Var = this.f15704M.get();
        if (n3Var == null) {
            synchronized (this.f15704M) {
                try {
                    n3Var = this.f15704M.get();
                    if (n3Var == null) {
                        n3Var = new n3(o());
                        this.f15704M.set(n3Var);
                    }
                } finally {
                }
            }
        }
        if (n3Var == this.f15704M) {
            n3Var = null;
        }
        return (n3) n3Var;
    }

    public w3 d0() {
        Object w3Var = this.f15711T.get();
        if (w3Var == null) {
            synchronized (this.f15711T) {
                try {
                    w3Var = this.f15711T.get();
                    if (w3Var == null) {
                        w3Var = new w3(this);
                        this.f15711T.set(w3Var);
                    }
                } finally {
                }
            }
        }
        if (w3Var == this.f15711T) {
            w3Var = null;
        }
        return (w3) w3Var;
    }

    public com.applovin.impl.sdk.network.b e0() {
        Object bVar = this.f15717Z.get();
        if (bVar == null) {
            synchronized (this.f15717Z) {
                try {
                    bVar = this.f15717Z.get();
                    if (bVar == null) {
                        bVar = new com.applovin.impl.sdk.network.b(this);
                        this.f15717Z.set(bVar);
                    }
                } finally {
                }
            }
        }
        if (bVar == this.f15717Z) {
            bVar = null;
        }
        return (com.applovin.impl.sdk.network.b) bVar;
    }

    public PostbackServiceImpl f0() {
        Object postbackServiceImpl = this.f15716Y.get();
        if (postbackServiceImpl == null) {
            synchronized (this.f15716Y) {
                try {
                    postbackServiceImpl = this.f15716Y.get();
                    if (postbackServiceImpl == null) {
                        postbackServiceImpl = new PostbackServiceImpl(this);
                        this.f15716Y.set(postbackServiceImpl);
                    }
                } finally {
                }
            }
        }
        if (postbackServiceImpl == this.f15716Y) {
            postbackServiceImpl = null;
        }
        return (PostbackServiceImpl) postbackServiceImpl;
    }

    public r g0() {
        Object objN0 = this.f15693B.get();
        if (objN0 == null) {
            synchronized (this.f15693B) {
                try {
                    objN0 = this.f15693B.get();
                    if (objN0 == null) {
                        objN0 = N0();
                        if (objN0 == null) {
                            objN0 = this.f15693B;
                        }
                        this.f15693B.set(objN0);
                    }
                } finally {
                }
            }
        }
        if (objN0 == this.f15693B) {
            objN0 = null;
        }
        return (r) objN0;
    }

    public String h0() {
        return w0().a();
    }

    public String i0() {
        return this.f15718a;
    }

    public MaxSegmentCollectionImpl j0() {
        return (MaxSegmentCollectionImpl) this.k;
    }

    public Map k0() {
        MaxSegmentCollectionImpl maxSegmentCollectionImplJ0 = j0();
        if (maxSegmentCollectionImplJ0 == null) {
            return null;
        }
        return maxSegmentCollectionImplJ0.getJsonData();
    }

    public k4 l0() {
        Object k4Var = this.f15706O.get();
        if (k4Var == null) {
            synchronized (this.f15706O) {
                try {
                    k4Var = this.f15706O.get();
                    if (k4Var == null) {
                        k4Var = new k4(this);
                        this.f15706O.set(k4Var);
                    }
                } finally {
                }
            }
        }
        if (k4Var == this.f15706O) {
            k4Var = null;
        }
        return (k4) k4Var;
    }

    public SessionTracker m0() {
        Object sessionTracker = this.f15700I.get();
        if (sessionTracker == null) {
            synchronized (this.f15700I) {
                try {
                    sessionTracker = this.f15700I.get();
                    if (sessionTracker == null) {
                        sessionTracker = new SessionTracker(this);
                        this.f15700I.set(sessionTracker);
                    }
                } finally {
                }
            }
        }
        if (sessionTracker == this.f15700I) {
            sessionTracker = null;
        }
        return (SessionTracker) sessionTracker;
    }

    public AppLovinSdkSettings n0() {
        return this.j;
    }

    public m4 o0() {
        Object m4Var = this.f15761x.get();
        if (m4Var == null) {
            synchronized (this.f15761x) {
                try {
                    m4Var = this.f15761x.get();
                    if (m4Var == null) {
                        m4Var = new m4(this);
                        this.f15761x.set(m4Var);
                    }
                } finally {
                }
            }
        }
        if (m4Var == this.f15761x) {
            m4Var = null;
        }
        return (m4) m4Var;
    }

    public ArrayService p() {
        Object arrayService = this.f15712U.get();
        if (arrayService == null) {
            synchronized (this.f15712U) {
                try {
                    arrayService = this.f15712U.get();
                    if (arrayService == null) {
                        arrayService = new ArrayService(this);
                        this.f15712U.set(arrayService);
                    }
                } finally {
                }
            }
        }
        if (arrayService == this.f15712U) {
            arrayService = null;
        }
        return (ArrayService) arrayService;
    }

    public o4 p0() {
        Object o4Var = this.f15695C.get();
        if (o4Var == null) {
            synchronized (this.f15695C) {
                try {
                    o4Var = this.f15695C.get();
                    if (o4Var == null) {
                        o4Var = new o4(this);
                        this.f15695C.set(o4Var);
                    }
                } finally {
                }
            }
        }
        if (o4Var == this.f15695C) {
            o4Var = null;
        }
        return (o4) o4Var;
    }

    public i q() {
        Object iVar = this.f15707P.get();
        if (iVar == null) {
            synchronized (this.f15707P) {
                try {
                    iVar = this.f15707P.get();
                    if (iVar == null) {
                        iVar = new i(this);
                        this.f15707P.set(iVar);
                    }
                } finally {
                }
            }
        }
        if (iVar == this.f15707P) {
            iVar = null;
        }
        return (i) iVar;
    }

    public r5 q0() {
        Object r5Var = this.f15759w.get();
        if (r5Var == null) {
            synchronized (this.f15759w) {
                try {
                    r5Var = this.f15759w.get();
                    if (r5Var == null) {
                        r5Var = new r5(this);
                        this.f15759w.set(r5Var);
                    }
                } finally {
                }
            }
        }
        if (r5Var == this.f15759w) {
            r5Var = null;
        }
        return (r5) r5Var;
    }

    public String r() {
        return this.f15720b;
    }

    public m6 r0() {
        Object m6Var = this.f15709R.get();
        if (m6Var == null) {
            synchronized (this.f15709R) {
                try {
                    m6Var = this.f15709R.get();
                    if (m6Var == null) {
                        m6Var = new m6(this);
                        this.f15709R.set(m6Var);
                    }
                } finally {
                }
            }
        }
        if (m6Var == this.f15709R) {
            m6Var = null;
        }
        return (m6) m6Var;
    }

    public String s() {
        return w0().b();
    }

    public s6 s0() {
        Object s6Var = this.f15736j0.get();
        if (s6Var == null) {
            synchronized (this.f15736j0) {
                try {
                    s6Var = this.f15736j0.get();
                    if (s6Var == null) {
                        s6Var = new s6(this);
                        this.f15736j0.set(s6Var);
                    }
                } finally {
                }
            }
        }
        if (s6Var == this.f15736j0) {
            s6Var = null;
        }
        return (s6) s6Var;
    }

    public CmpServiceImpl t() {
        Object cmpServiceImpl = this.f15745p.get();
        if (cmpServiceImpl == null) {
            synchronized (this.f15745p) {
                try {
                    cmpServiceImpl = this.f15745p.get();
                    if (cmpServiceImpl == null) {
                        cmpServiceImpl = new CmpServiceImpl(this);
                        this.f15745p.set(cmpServiceImpl);
                    }
                } finally {
                }
            }
        }
        if (cmpServiceImpl == this.f15745p) {
            cmpServiceImpl = null;
        }
        return (CmpServiceImpl) cmpServiceImpl;
    }

    public long t0() {
        if (this.f15732h == 0) {
            return -1L;
        }
        return System.currentTimeMillis() - this.f15732h;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CoreSdk{sdkKey='");
        sb2.append(this.f15718a);
        sb2.append("', enabled=");
        sb2.append(this.f15748q0);
        sb2.append(", isFirstSession=");
        return Z1.a.o(sb2, this.f15750r0, '}');
    }

    public j u() {
        Object jVar = this.f15705N.get();
        if (jVar == null) {
            synchronized (this.f15705N) {
                try {
                    jVar = this.f15705N.get();
                    if (jVar == null) {
                        jVar = new j(this);
                        this.f15705N.set(jVar);
                    }
                } finally {
                }
            }
        }
        if (jVar == this.f15705N) {
            jVar = null;
        }
        return (j) jVar;
    }

    public Activity u0() {
        Activity activityB = a(o()).b();
        return activityB != null ? activityB : J();
    }

    public String v() {
        return w0().c();
    }

    public y6 v0() {
        return this.f15757v;
    }

    public SdkConfigurationImpl w() {
        return this.f15762x0;
    }

    public z6 w0() {
        Object z6Var = this.f15696D.get();
        if (z6Var == null) {
            synchronized (this.f15696D) {
                try {
                    z6Var = this.f15696D.get();
                    if (z6Var == null) {
                        z6Var = new z6(this);
                        this.f15696D.set(z6Var);
                    }
                } finally {
                }
            }
        }
        if (z6Var == this.f15696D) {
            z6Var = null;
        }
        return (z6) z6Var;
    }

    public C1108m0 x() {
        Object c1108m0 = this.f15763y.get();
        if (c1108m0 == null) {
            synchronized (this.f15763y) {
                try {
                    c1108m0 = this.f15763y.get();
                    if (c1108m0 == null) {
                        c1108m0 = new C1108m0(this);
                        this.f15763y.set(c1108m0);
                    }
                } finally {
                }
            }
        }
        if (c1108m0 == this.f15763y) {
            c1108m0 = null;
        }
        return (C1108m0) c1108m0;
    }

    public y7 x0() {
        Object y7Var = this.f15703L.get();
        if (y7Var == null) {
            synchronized (this.f15703L) {
                try {
                    y7Var = this.f15703L.get();
                    if (y7Var == null) {
                        y7Var = new y7(this);
                        this.f15703L.set(y7Var);
                    }
                } finally {
                }
            }
        }
        if (y7Var == this.f15703L) {
            y7Var = null;
        }
        return (y7) y7Var;
    }

    public C1114p0 y() {
        Object c1114p0 = this.f15708Q.get();
        if (c1114p0 == null) {
            synchronized (this.f15708Q) {
                try {
                    c1114p0 = this.f15708Q.get();
                    if (c1114p0 == null) {
                        c1114p0 = new C1114p0(this);
                        this.f15708Q.set(c1114p0);
                    }
                } finally {
                }
            }
        }
        if (c1114p0 == this.f15708Q) {
            c1114p0 = null;
        }
        return (C1114p0) c1114p0;
    }

    public AppLovinSdk y0() {
        return this.f15747q;
    }

    public C1133z0 z() {
        Object c1133z0 = this.f15710S.get();
        if (c1133z0 == null) {
            synchronized (this.f15710S) {
                try {
                    c1133z0 = this.f15710S.get();
                    if (c1133z0 == null) {
                        c1133z0 = new C1133z0(this);
                        this.f15710S.set(c1133z0);
                    }
                } finally {
                }
            }
        }
        if (c1133z0 == this.f15710S) {
            c1133z0 = null;
        }
        return (C1133z0) c1133z0;
    }

    public boolean z0() {
        return this.f15752s0;
    }

    private void d() {
        r5 r5VarQ0 = q0();
        int i7 = this.f15754t0 + 1;
        this.f15754t0 = i7;
        r5VarQ0.a((w4) new h5(i7, this, new a()), r5.b.CORE);
    }

    public static long n() {
        return f15687F0;
    }

    public C1087c e() {
        return a(f15685D0);
    }

    public com.applovin.impl.sdk.a f() {
        Object aVar = this.f15699G.get();
        if (aVar == null) {
            synchronized (this.f15699G) {
                try {
                    aVar = this.f15699G.get();
                    if (aVar == null) {
                        aVar = new com.applovin.impl.sdk.a(this);
                        this.f15699G.set(aVar);
                    }
                } finally {
                }
            }
        }
        if (aVar == this.f15699G) {
            aVar = null;
        }
        return (com.applovin.impl.sdk.a) aVar;
    }

    public C1093f g() {
        return this.f15751s;
    }

    public com.applovin.impl.sdk.d h() {
        Object dVar = this.f15714W.get();
        if (dVar == null) {
            synchronized (this.f15714W) {
                try {
                    dVar = this.f15714W.get();
                    if (dVar == null) {
                        dVar = new com.applovin.impl.sdk.d(this);
                        this.f15714W.set(dVar);
                    }
                } finally {
                }
            }
        }
        if (dVar == this.f15714W) {
            dVar = null;
        }
        return (com.applovin.impl.sdk.d) dVar;
    }

    public e i() {
        Object eVar = this.f15698F.get();
        if (eVar == null) {
            synchronized (this.f15698F) {
                try {
                    eVar = this.f15698F.get();
                    if (eVar == null) {
                        eVar = new e(this);
                        this.f15698F.set(eVar);
                    }
                } finally {
                }
            }
        }
        if (eVar == this.f15698F) {
            eVar = null;
        }
        return (e) eVar;
    }

    public C1099i j() {
        Object c1099i = this.f15719a0.get();
        if (c1099i == null) {
            synchronized (this.f15719a0) {
                try {
                    c1099i = this.f15719a0.get();
                    if (c1099i == null) {
                        c1099i = new C1099i(this);
                        this.f15719a0.set(c1099i);
                    }
                } finally {
                }
            }
        }
        if (c1099i == this.f15719a0) {
            c1099i = null;
        }
        return (C1099i) c1099i;
    }

    public AppLovinAdServiceImpl k() {
        Object appLovinAdServiceImpl = this.f15739m.get();
        if (appLovinAdServiceImpl == null) {
            synchronized (this.f15739m) {
                try {
                    appLovinAdServiceImpl = this.f15739m.get();
                    if (appLovinAdServiceImpl == null) {
                        appLovinAdServiceImpl = new AppLovinAdServiceImpl(this);
                        this.f15739m.set(appLovinAdServiceImpl);
                    }
                } finally {
                }
            }
        }
        if (appLovinAdServiceImpl == this.f15739m) {
            appLovinAdServiceImpl = null;
        }
        return (AppLovinAdServiceImpl) appLovinAdServiceImpl;
    }

    public g l() {
        Object gVar = this.f15702K.get();
        if (gVar == null) {
            synchronized (this.f15702K) {
                try {
                    gVar = this.f15702K.get();
                    if (gVar == null) {
                        gVar = new g(this);
                        this.f15702K.set(gVar);
                    }
                } finally {
                }
            }
        }
        if (gVar == this.f15702K) {
            gVar = null;
        }
        return (g) gVar;
    }

    public h m() {
        Object hVar = this.f15715X.get();
        if (hVar == null) {
            synchronized (this.f15715X) {
                try {
                    hVar = this.f15715X.get();
                    if (hVar == null) {
                        hVar = new h(this);
                        this.f15715X.set(hVar);
                    }
                } finally {
                }
            }
        }
        if (hVar == this.f15715X) {
            hVar = null;
        }
        return (h) hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(JSONObject jSONObject) {
        if (JsonUtils.isValid(jSONObject)) {
            this.f15732h = System.currentTimeMillis();
            AbstractC1110n0.c(jSONObject, this);
            AbstractC1110n0.b(jSONObject, this);
            AbstractC1110n0.a(jSONObject, this);
            b3.f(jSONObject, this);
            b3.d(jSONObject, this);
            b3.e(jSONObject, this);
            b3.g(jSONObject, this);
        }
    }

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        f15685D0 = context.getApplicationContext();
        f15686E0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration) {
        A0();
        this.j.attachAppLovinSdk(this);
        String pluginVersion = appLovinSdkInitializationConfiguration.getPluginVersion();
        if (pluginVersion != null) {
            o.g("AppLovinSdk", "Setting plugin version: ".concat(pluginVersion));
            o0().a(l4.f14272B3, pluginVersion);
        }
        if (appLovinSdkInitializationConfiguration.isExceptionHandlerEnabled() && ((Boolean) a(l4.f14574s)).booleanValue()) {
            AppLovinExceptionHandler.shared().addSdk(this);
            AppLovinExceptionHandler.shared().enable();
        }
        r5 r5VarQ0 = q0();
        w4 w4Var = this.f15692A0;
        r5.b bVar = r5.b.CORE;
        r5VarQ0.a(w4Var, bVar);
        q0().a(this.f15694B0, bVar);
    }

    public void a(AppLovinSdk appLovinSdk) {
        this.f15747q = appLovinSdk;
    }

    public static String a(String str) {
        return a(str, (List) null);
    }

    public static String a(int i7) {
        return a(i7, (List) null);
    }

    public static String a(String str, List list) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Context contextO = o();
        return a(contextO.getResources().getIdentifier(str, "string", contextO.getPackageName()), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        O();
        if (o.a()) {
            O().a("AppLovinSdk", str);
        }
        q0().a(new q5(this));
    }

    public static String a(int i7, List list) {
        String string = o().getResources().getString(i7);
        return list != null ? String.format(string, list.toArray()) : string;
    }

    public void c() {
        synchronized (this.l0) {
            try {
                if (!this.f15746p0 && !this.f15748q0) {
                    S0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        Iterator it = JsonUtils.getList(jSONObject, "error_messages", Collections.emptyList()).iterator();
        while (it.hasNext()) {
            o.h("AppLovinSdk", (String) it.next());
        }
    }

    public static C1087c a(Context context) {
        if (f15689H0 == null) {
            synchronized (f15690I0) {
                try {
                    if (f15689H0 == null) {
                        f15689H0 = new C1087c(context);
                    }
                } finally {
                }
            }
        }
        return f15689H0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        if (!a7.c(this)) {
            E().a(y1.f16357w0, "adapterVersionMismatch", Z1.a.r("details", AppLovinMediationProvider.ADMOB, "error_message", str));
            return;
        }
        throw new IllegalStateException(str);
    }

    public List c(l4 l4Var) {
        return o0().c(l4Var);
    }

    public void c(n4 n4Var) {
        p0().b(n4Var);
    }

    public void a(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration, AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        synchronized (this.f15760w0) {
            try {
                if (this.f15758v0 != null) {
                    o.h("AppLovinSdk", "AppLovin SDK already initialized with configuration: " + this.f15758v0 + ". Ignoring the provided initialization configuration.");
                    if (!B0() || sdkInitializationListener == null) {
                        return;
                    }
                    AppLovinSdkUtils.runOnUiThread(new w(this, sdkInitializationListener, 0));
                    return;
                }
                this.f15726e = System.currentTimeMillis();
                this.f15758v0 = appLovinSdkInitializationConfiguration;
                this.f15764y0 = sdkInitializationListener;
                this.f15718a = appLovinSdkInitializationConfiguration.getSdkKey();
                this.f15720b = appLovinSdkInitializationConfiguration.getAxonEventKey();
                this.f15738l = appLovinSdkInitializationConfiguration.getMediationProvider();
                this.k = appLovinSdkInitializationConfiguration.getSegmentCollection();
                a7.a((Runnable) new u(2, this, appLovinSdkInitializationConfiguration));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(boolean z3) {
        AppLovinSdk.SdkInitializationListener sdkInitializationListener;
        if (y().i() || (sdkInitializationListener = this.f15764y0) == null) {
            return;
        }
        if (B0()) {
            this.f15764y0 = null;
            this.f15766z0 = null;
            S().a(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS);
        } else {
            if (this.f15766z0 == sdkInitializationListener) {
                return;
            }
            S().a(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE);
            if (((Boolean) a(l4.f14550p)).booleanValue()) {
                this.f15764y0 = null;
            } else {
                this.f15766z0 = sdkInitializationListener;
            }
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putBoolean(jSONObject, "enabled", B0());
        JsonUtils.putBoolean(jSONObject, "timeout", z3);
        JsonUtils.putBoolean(jSONObject, "consent_flow_shown", this.f15744o0.get());
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f15726e;
        HashMap map = new HashMap();
        map.put("duration_ms", String.valueOf(jCurrentTimeMillis));
        map.put("details", jSONObject.toString());
        this.f15757v.d(y1.f16331i, map);
        AppLovinSdkUtils.runOnUiThreadDelayed(new w(this, sdkInitializationListener, 1), Math.max(0L, ((Long) a(l4.f14558q)).longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        sdkInitializationListener.onSdkInitialized(this.f15762x0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List a(JSONObject jSONObject) {
        List listAsList = Arrays.asList(JsonUtils.getString(jSONObject, "eaf", "").split(","));
        ArrayList arrayList = new ArrayList(listAsList.size());
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            MaxAdFormat fromString = MaxAdFormat.formatFromString((String) it.next());
            if (fromString != null) {
                arrayList.add(fromString);
            }
        }
        return arrayList;
    }

    public void a(boolean z3) {
        synchronized (this.l0) {
            this.f15746p0 = false;
            this.f15748q0 = z3;
        }
        if (z3) {
            List listA = l3.a(this);
            if (listA.isEmpty()) {
                q0().e();
                M0();
                return;
            }
            Long l9 = (Long) a(g3.f13956L6);
            f6 f6Var = new f6(this, true, "timeoutInitAdapters", new x(0, this));
            O();
            if (o.a()) {
                O().a("AppLovinSdk", "Waiting for required adapters to init: " + listA + " - timing out in " + l9 + "ms...");
            }
            q0().a(f6Var, r5.b.TIMEOUT, l9.longValue(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        O();
        if (o.a()) {
            O().a("AppLovinSdk", "Calling back publisher's initialization completion handler...");
        }
        sdkInitializationListener.onSdkInitialized(this.f15762x0);
    }

    public List b(l4 l4Var) {
        return o0().b(l4Var);
    }

    public void b(n4 n4Var, Object obj) {
        p0().b(n4Var, obj);
    }

    public Object b(n4 n4Var) {
        return p0().a(n4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        r12 = r4.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r12.hasNext() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        r13 = (java.util.Map.Entry) r12.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008b, code lost:
    
        if (r11.startsWith((java.lang.String) r13.getKey()) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
    
        r15.f15756u0 = (java.lang.String) r13.getValue();
        O();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009c, code lost:
    
        if (com.applovin.impl.sdk.o.a() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        O().a("AppLovinSdk", "Detected mediation provider: " + r15.f15756u0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b8, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bd, code lost:
    
        if (r6.booleanValue() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bf, code lost:
    
        r2.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c2, code lost:
    
        r8 = java.lang.Integer.valueOf(r8.intValue() - 1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b() {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.k.b():java.lang.String");
    }

    public void a(a3 a3Var) {
        if (q0().d()) {
            return;
        }
        List listA = l3.a(this);
        if (listA.size() <= 0 || !S().a().containsAll(listA)) {
            return;
        }
        O();
        if (o.a()) {
            O().a("AppLovinSdk", "All required adapters initialized");
        }
        q0().e();
        M0();
    }

    public boolean a(MaxAdFormat maxAdFormat) {
        List list = this.f15737k0;
        return (list == null || list.size() <= 0 || this.f15737k0.contains(maxAdFormat)) ? false : true;
    }

    public void a() {
        String str = (String) p0().a(n4.f15106g, null);
        if (StringUtils.isValidString(str)) {
            if (AppLovinSdk.VERSION_CODE < a7.g(str)) {
                o.h("AppLovinSdk", com.mbridge.msdk.video.bt.component.e.j(new StringBuilder("Current version ("), AppLovinSdk.VERSION, ") is older than earlier installed version (", str, "), which may cause compatibility issues."));
            }
        }
    }

    public Object a(l4 l4Var) {
        return o0().a(l4Var);
    }

    public boolean a(l4 l4Var, MaxAdFormat maxAdFormat) {
        return b(l4Var).contains(maxAdFormat);
    }

    public void a(Map map) {
        U().a(map);
    }

    public void a(Uri uri) {
        C().a(uri);
    }

    public void a(String str, Object obj, SharedPreferences.Editor editor) {
        p0().a(str, obj, editor);
    }

    public Object a(n4 n4Var) {
        return a(n4Var, (Object) null);
    }

    public Object a(n4 n4Var, Object obj) {
        return p0().a(n4Var, obj);
    }

    public Object a(String str, Object obj, Class cls, SharedPreferences sharedPreferences) {
        return o4.a(str, obj, cls, sharedPreferences);
    }

    public void a(SharedPreferences sharedPreferences) {
        p0().a(sharedPreferences);
    }
}
