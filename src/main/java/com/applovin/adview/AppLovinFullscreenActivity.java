package com.applovin.adview;

import B.RunnableC0324a;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.window.OnBackInvokedCallback;
import c0.RunnableC1022d;
import com.applovin.impl.AbstractC1089d;
import com.applovin.impl.AbstractC1095g;
import com.applovin.impl.AbstractC1104k0;
import com.applovin.impl.C1088c0;
import com.applovin.impl.C1091e;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.h2;
import com.applovin.impl.i1;
import com.applovin.impl.l4;
import com.applovin.impl.n4;
import com.applovin.impl.r1;
import com.applovin.impl.r7;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinFullscreenActivity extends Activity implements i1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Set f13343i = Collections.newSetFromMap(new WeakHashMap());
    private static final Object j = new Object();
    public static h2 parentInterstitialWrapper;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f13344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r1 f13345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f13346c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.applovin.impl.adview.activity.a f13347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f13348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C1088c0 f13350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f13351h;

    public static class b implements OnBackInvokedCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f13353a;

        public b(Runnable runnable) {
            this.f13353a = runnable;
        }

        public void onBackInvoked() {
            this.f13353a.run();
        }
    }

    @Override // com.applovin.impl.i1
    public void dismiss(String str) {
        if (AbstractC1104k0.j() && this.f13348e != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f13348e);
            this.f13348e = null;
        }
        r1 r1Var = this.f13345b;
        if (r1Var != null) {
            r1Var.a(str);
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r1 r1Var = this.f13345b;
        if (r1Var != null) {
            r1Var.a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && parentInterstitialWrapper == null) {
            o.j("AppLovinFullscreenActivity", "Dismissing ad. Activity was destroyed while in background.");
            dismiss("activity_destroyed_while_in_background");
            return;
        }
        try {
            requestWindowFeature(1);
        } catch (Throwable th) {
            o.c("AppLovinFullscreenActivity", "Failed to request window feature", th);
        }
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(16777216);
        getWindow().addFlags(128);
        View viewFindViewById = findViewById(R.id.content);
        viewFindViewById.setBackgroundColor(-16777216);
        if (TextUtils.isEmpty(getIntent().getStringExtra("com.applovin.interstitial.sdk_key"))) {
            h2 h2Var = parentInterstitialWrapper;
            if (h2Var != null && h2Var.f() != null) {
                h2.a(parentInterstitialWrapper.f(), parentInterstitialWrapper.c(), "Empty SDK key", (Throwable) null, this);
            }
            finish();
            return;
        }
        k kVarA = AppLovinSdk.getInstance(this).a();
        this.f13344a = kVarA;
        this.f13349f = ((Boolean) kVarA.a(l4.f14561q2)).booleanValue();
        viewFindViewById.setFitsSystemWindows(true);
        if (AbstractC1104k0.b()) {
            r7.a(viewFindViewById, this.f13344a);
        }
        h2 h2Var2 = parentInterstitialWrapper;
        if (h2Var2 != null && h2Var2.f() != null) {
            com.applovin.impl.sdk.ad.b bVarF = parentInterstitialWrapper.f();
            if (bVarF.C0()) {
                AbstractC1095g.a(bVarF, this, this.f13344a);
            }
        }
        AbstractC1089d.a(this.f13349f, this);
        if (AbstractC1104k0.j() && ((Boolean) this.f13344a.a(l4.f14298E5)).booleanValue()) {
            this.f13348e = new b(new RunnableC0324a(this, 13));
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f13348e);
        }
        a();
        b();
        Integer num = (Integer) this.f13344a.a(l4.f14467d6);
        if (num.intValue() > 0) {
            synchronized (j) {
                Set set = f13343i;
                set.add(this);
                a7.a("AppLovinFullscreenActivity", set.size(), num.intValue(), this.f13344a.E());
            }
        }
        h2 h2Var3 = parentInterstitialWrapper;
        if (h2Var3 != null) {
            r1.a(h2Var3.f(), parentInterstitialWrapper.b(), parentInterstitialWrapper.c(), parentInterstitialWrapper.d(), parentInterstitialWrapper.h(), this.f13344a, this, new a());
            return;
        }
        Intent intent = new Intent(this, (Class<?>) FullscreenAdService.class);
        com.applovin.impl.adview.activity.a aVar = new com.applovin.impl.adview.activity.a(this, this.f13344a);
        this.f13347d = aVar;
        bindService(intent, aVar, 1);
        if (AbstractC1104k0.h()) {
            String str = this.f13344a.n0().getExtraParameters().get("disable_set_data_dir_suffix");
            if (StringUtils.isValidString(str) && Boolean.parseBoolean(str)) {
                return;
            }
            try {
                WebView.setDataDirectorySuffix(String.valueOf(Process.myPid()));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        k kVar = this.f13344a;
        if (kVar != null && ((Boolean) kVar.a(l4.f14422X1)).booleanValue()) {
            this.f13344a.p0().b(n4.f15097J);
            this.f13344a.p0().b(n4.f15099L);
            this.f13344a.p0().b(n4.f15100M);
        }
        if (this.f13350g != null) {
            this.f13344a.p0().b(n4.f15098K);
            this.f13350g.a();
            this.f13350g = null;
        }
        com.applovin.impl.adview.activity.a aVar = this.f13347d;
        if (aVar != null) {
            try {
                unbindService(aVar);
            } catch (Throwable unused) {
            }
        }
        r1 r1Var = this.f13345b;
        if (r1Var != null) {
            if (r1Var.h()) {
                this.f13345b.s();
            } else {
                long jC = this.f13345b.c();
                if (jC >= 0) {
                    if (jC == 0) {
                        this.f13345b.d(true);
                    }
                    AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC1022d(4, this, parentInterstitialWrapper), jC);
                } else {
                    a(this.f13345b, false, false);
                }
            }
        }
        parentInterstitialWrapper = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i7, KeyEvent keyEvent) {
        r1 r1Var = this.f13345b;
        if (r1Var != null) {
            r1Var.a(i7, keyEvent);
        }
        return super.onKeyDown(i7, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        r1 r1Var = this.f13345b;
        if (r1Var != null) {
            r1Var.t();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        r1 r1Var;
        try {
            super.onResume();
            if (this.f13346c.get() || (r1Var = this.f13345b) == null) {
                return;
            }
            r1Var.u();
        } catch (IllegalArgumentException e2) {
            this.f13344a.O();
            if (o.a()) {
                this.f13344a.O().a("AppLovinFullscreenActivity", "Error was encountered in onResume().", e2);
            }
            this.f13344a.E().a("AppLovinFullscreenActivity", "onResume", e2);
            dismiss("activity_on_resume_error");
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        r1 r1Var = this.f13345b;
        if (r1Var != null) {
            r1Var.v();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z3) {
        if (this.f13345b != null) {
            if (!this.f13346c.getAndSet(false)) {
                this.f13345b.b(z3);
            }
            if (z3) {
                AbstractC1089d.a(this.f13349f, this);
            }
        }
        super.onWindowFocusChanged(z3);
    }

    public void setPresenter(r1 r1Var) {
        this.f13345b = r1Var;
    }

    public class a implements r1.f {
        public a() {
        }

        @Override // com.applovin.impl.r1.f
        public void a(r1 r1Var) {
            AppLovinFullscreenActivity.this.f13345b = r1Var;
            r1Var.x();
        }

        @Override // com.applovin.impl.r1.f
        public void a(String str, Throwable th) {
            com.applovin.impl.sdk.ad.b bVarF = AppLovinFullscreenActivity.parentInterstitialWrapper.f();
            h2.a(bVarF, AppLovinFullscreenActivity.parentInterstitialWrapper.c(), str, th, AppLovinFullscreenActivity.this);
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", "createAppLovinFullscreenActivity");
            CollectionUtils.putStringIfValid("error_message", str, mapHashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), mapHashMap);
            AppLovinFullscreenActivity.this.f13344a.g().a(y1.f16348s, bVarF, mapHashMap);
        }
    }

    private void b() {
        k kVar = this.f13344a;
        if (kVar == null || !((Boolean) kVar.a(l4.f14429Y1)).booleanValue()) {
            return;
        }
        Long l9 = (Long) this.f13344a.a(l4.f14436Z1);
        this.f13350g = C1088c0.a(l9.longValue(), true, this.f13344a, new RunnableC1022d(3, this, l9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        r1 r1Var = this.f13345b;
        if (r1Var != null) {
            r1Var.r();
        }
        if (a7.e(getApplicationContext())) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h2 h2Var) {
        boolean z3 = this.f13345b.z();
        boolean z7 = false;
        if (z3) {
            boolean zI = h2Var.i();
            if (!zI) {
                this.f13345b.d(false);
            }
            z7 = zI;
        }
        a(this.f13345b, z3, z7);
    }

    private void a(r1 r1Var, boolean z3, boolean z7) {
        r1Var.a("activity_destroyed_by_app_relaunch");
        if (this.f13344a != null) {
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", "onDestroyAppLovinFullScreenActivity");
            h2 h2Var = parentInterstitialWrapper;
            com.applovin.impl.sdk.ad.b bVarF = h2Var != null ? h2Var.f() : null;
            mapHashMap.putAll(a2.a((AppLovinAdImpl) bVarF));
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putBoolean(jSONObject, "reshow_attempted", z3);
            JsonUtils.putBoolean(jSONObject, "reshow_success", z7);
            if (bVarF != null) {
                JsonUtils.putInt(jSONObject, "reshow_count", bVarF.b0());
            }
            mapHashMap.put("details", jSONObject.toString());
            this.f13344a.E().d(y1.f16333j0, mapHashMap);
        }
        r1Var.s();
    }

    private void a() {
        h2 h2Var;
        k kVar = this.f13344a;
        if (kVar == null || !((Boolean) kVar.a(l4.f14422X1)).booleanValue() || (h2Var = parentInterstitialWrapper) == null || h2Var.f() == null) {
            return;
        }
        com.applovin.impl.sdk.ad.b bVarF = parentInterstitialWrapper.f();
        List listJ = bVarF.j();
        if (CollectionUtils.isEmpty(listJ)) {
            return;
        }
        C1091e c1091e = (C1091e) listJ.get(0);
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_url", c1091e.c());
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_backup_url", c1091e.a());
        this.f13344a.p0().b(n4.f15099L, jSONObject.toString());
        this.f13344a.p0().b(n4.f15097J, Long.valueOf(System.currentTimeMillis()));
        this.f13344a.p0().b(n4.f15100M, CollectionUtils.toJsonString(a2.a((AppLovinAdImpl) bVarF), JsonUtils.EMPTY_JSON));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l9) {
        this.f13351h = l9.longValue() + this.f13351h;
        this.f13344a.p0().b(n4.f15098K, Long.valueOf(this.f13351h));
    }
}
