package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.impl.C1108m0;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.v2;
import com.applovin.mediation.MaxDebuggerActivity;
import com.applovin.sdk.AppLovinSdkUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f3 implements C1108m0.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static WeakReference f13917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final AtomicBoolean f13918m = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f13920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f13921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e3 f13922d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13925g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13927i;
    private Map j;
    private final C1084a0 k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f13923e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f13924f = new AtomicBoolean();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f13926h = 2;

    public class a extends AbstractC1085b {
        public a() {
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxDebuggerActivity) {
                com.applovin.impl.sdk.o.g("AppLovinSdk", "Started mediation debugger");
                if (!f3.this.c() || f3.f13917l.get() != activity) {
                    MaxDebuggerActivity maxDebuggerActivity = (MaxDebuggerActivity) activity;
                    WeakReference unused = f3.f13917l = new WeakReference(maxDebuggerActivity);
                    maxDebuggerActivity.setListAdapter(f3.this.f13922d, f3.this.f13919a.e());
                }
                f3.f13918m.set(false);
            }
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxDebuggerActivity) {
                com.applovin.impl.sdk.o.g("AppLovinSdk", "Mediation debugger destroyed");
                WeakReference unused = f3.f13917l = null;
            }
        }
    }

    public f3(com.applovin.impl.sdk.k kVar) {
        this.f13919a = kVar;
        this.f13920b = kVar.O();
        Context contextO = com.applovin.impl.sdk.k.o();
        this.f13921c = contextO;
        e3 e3Var = new e3(contextO);
        this.f13922d = e3Var;
        this.k = new C1084a0(kVar, e3Var);
    }

    private void f() {
        this.f13919a.e().a(new a());
    }

    public boolean g() {
        return this.f13925g;
    }

    public void h() {
        a((Map) null);
    }

    public String toString() {
        return "MediationDebuggerService{, listAdapter=" + this.f13922d + "}";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        WeakReference weakReference = f13917l;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        Activity activityU0 = this.f13919a.u0();
        if (activityU0 == null || activityU0.isFinishing()) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "MAX Mediation Debugger has flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this log will only be shown in your development builds. Live apps will not be affected.");
        } else {
            new AlertDialog.Builder(activityU0).setTitle("Review Integration Errors").setMessage("Looks like MAX Mediation Debugger flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this prompt will only be shown in your development builds. Live apps will not be affected.").setPositiveButton("Show Mediation Debugger", new O(this, 0)).setNegativeButton("DISMISS", (DialogInterface.OnClickListener) null).create().show();
        }
    }

    public void e() {
        if (this.f13924f.compareAndSet(false, true)) {
            this.f13919a.q0().a((w4) new k5(this, this.f13919a), r5.b.OTHER);
        }
    }

    public void a(boolean z3, int i7) {
        this.f13925g = z3;
        this.f13926h = i7;
    }

    public void a(Map map) {
        this.j = map;
        e();
        if (!c() && f13918m.compareAndSet(false, true)) {
            if (!this.f13927i) {
                f();
                this.f13927i = true;
            }
            Intent intent = new Intent(this.f13921c, (Class<?>) MaxDebuggerActivity.class);
            intent.setFlags(com.ss.ttm.player.C.ENCODING_PCM_MU_LAW);
            com.applovin.impl.sdk.o.g("AppLovinSdk", "Starting mediation debugger...");
            this.f13921c.startActivity(intent);
            return;
        }
        com.applovin.impl.sdk.o.h("AppLovinSdk", "Mediation debugger is already showing");
    }

    public List a(String str) {
        Map map = this.j;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return (List) this.j.get(str);
    }

    private void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v2 v2Var = (v2) it.next();
            if (v2Var.A() && v2Var.q() == v2.a.INVALID_INTEGRATION) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new P(this, 1), TimeUnit.SECONDS.toMillis(2L));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i7) {
        h();
    }

    private List a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        JSONArray jSONArrayU = Z1.a.u("networks", jSONObject);
        ArrayList arrayList = new ArrayList(jSONArrayU.length());
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null);
            if (jSONObject2 != null) {
                v2 v2Var = new v2(jSONObject2, kVar);
                arrayList.add(v2Var);
                this.f13923e.put(v2Var.b(), v2Var);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private List a(JSONObject jSONObject, List list, com.applovin.impl.sdk.k kVar) {
        JSONArray jSONArrayU = Z1.a.u("ad_units", jSONObject);
        ArrayList arrayList = new ArrayList(jSONArrayU.length());
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new C1107m(jSONObject2, this.f13923e, kVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private List a(List list, com.applovin.impl.sdk.k kVar) {
        List<String> adUnitIds = kVar.K() != null ? kVar.K().getAdUnitIds() : null;
        if (adUnitIds != null && !adUnitIds.isEmpty()) {
            ArrayList arrayList = new ArrayList(adUnitIds.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1107m c1107m = (C1107m) it.next();
                if (adUnitIds.contains(c1107m.c())) {
                    arrayList.add(c1107m);
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    private List a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        for (String str : JsonUtils.getList(jSONObject, "required_app_ads_txt_entries", new ArrayList())) {
            C1132z c1132z = new C1132z(str);
            if (c1132z.h()) {
                arrayList.add(c1132z);
            } else if (com.applovin.impl.sdk.o.a()) {
                this.f13920b.b("MediationDebuggerService", "app-ads.txt entry passed down for validation is misformatted: " + str);
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.C1108m0.e
    public void a(String str, JSONObject jSONObject, int i7) {
        List listA = a(jSONObject, this.f13919a);
        List listA2 = a(jSONObject, listA, this.f13919a);
        List listA3 = a(listA2, this.f13919a);
        List listA4 = a(jSONObject);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "alert", (JSONObject) null);
        this.f13922d.a(listA, listA2, listA3, listA4, JsonUtils.getString(jSONObject2, CampaignEx.JSON_KEY_TITLE, null), JsonUtils.getString(jSONObject2, PglCryptUtils.KEY_MESSAGE, null), JsonUtils.getString(jSONObject, "account_id", null), JsonUtils.getBoolean(jSONObject, "should_display_cmp_details", Boolean.TRUE).booleanValue(), this.f13919a);
        if (!listA4.isEmpty()) {
            this.k.a();
        }
        if (g()) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new P(this, 0), TimeUnit.SECONDS.toMillis(this.f13926h));
        } else {
            a(listA);
        }
    }

    @Override // com.applovin.impl.C1108m0.e
    public void a(String str, int i7, String str2, JSONObject jSONObject) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f13920b.b("MediationDebuggerService", "Unable to fetch mediation debugger info: server returned " + i7);
        }
        com.applovin.impl.sdk.o.h("AppLovinSdk", "Unable to show mediation debugger.");
        this.f13919a.E().a("fetchMediationDebuggerInfo", str, i7, str2);
        this.f13922d.a(null, null, null, null, null, null, null, false, this.f13919a);
        this.f13924f.set(false);
    }
}
