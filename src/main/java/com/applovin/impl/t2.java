package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t2 extends q2 implements o1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Bundle f15978t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicReference f15979u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AtomicBoolean f15980v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicBoolean f15981w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f15982x;

    public t2(Map map, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        super(map, jSONObject, jSONObject2, null, kVar);
        this.f15978t = new Bundle();
        this.f15981w = new AtomicBoolean();
        this.f15979u = new AtomicReference();
        this.f15980v = new AtomicBoolean();
    }

    private long d0() {
        long jA = a("ad_expiration_ms", -1L);
        return jA < 0 ? b("ad_expiration_ms", ((Long) this.f13512a.a(g3.f13989o7)).longValue()) : jA;
    }

    @Override // com.applovin.impl.q2
    public q2 a(com.applovin.impl.mediation.h hVar) {
        return new t2(this, hVar);
    }

    public void c0() {
        this.f15980v.set(true);
    }

    public long e0() {
        return a("ahdm", ((Long) this.f13512a.a(g3.i7)).longValue());
    }

    public long f0() {
        long jA = a("ad_hidden_on_ad_dismiss_callback_delay_ms", -1L);
        return jA >= 0 ? jA : b("ad_hidden_on_ad_dismiss_callback_delay_ms", ((Long) this.f13512a.a(g3.f13995w7)).longValue());
    }

    public long g0() {
        long jA = a("ad_hidden_timeout_ms", -1L);
        return jA >= 0 ? jA : b("ad_hidden_timeout_ms", ((Long) this.f13512a.a(g3.f13992t7)).longValue());
    }

    @Override // com.applovin.impl.o1
    public long getTimeToLiveMillis() {
        return d0() - (SystemClock.elapsedRealtime() - H());
    }

    public b4 h0() {
        return (b4) this.f15979u.getAndSet(null);
    }

    public long i0() {
        if (H() > 0) {
            return SystemClock.elapsedRealtime() - H();
        }
        return -1L;
    }

    public Bundle j0() {
        return this.f15978t;
    }

    public long k0() {
        long jA = a("fullscreen_display_delay_ms", -1L);
        return jA >= 0 ? jA : ((Long) this.f13512a.a(g3.f13983g7)).longValue();
    }

    public String l0() {
        return b("mcode", "");
    }

    public AtomicBoolean m0() {
        return this.f15981w;
    }

    public boolean n0() {
        return this.f15980v.get();
    }

    public boolean o0() {
        if (a("schedule_ad_hidden_on_ad_dismiss", Boolean.FALSE).booleanValue()) {
            return true;
        }
        return b("schedule_ad_hidden_on_ad_dismiss", (Boolean) this.f13512a.a(g3.f13993u7)).booleanValue();
    }

    public boolean p0() {
        if (a("schedule_ad_hidden_on_single_task_app_relaunch", Boolean.FALSE).booleanValue()) {
            return true;
        }
        return b("schedule_ad_hidden_on_single_task_app_relaunch", (Boolean) this.f13512a.a(g3.f13994v7)).booleanValue();
    }

    public boolean q0() {
        return a("susaode", (Boolean) this.f13512a.a(g3.f13984h7)).booleanValue();
    }

    @Override // com.applovin.impl.o1
    public void setExpired() {
        this.f15982x = true;
    }

    @Override // com.applovin.impl.q2
    public void a(Bundle bundle) {
        Bundle bundle2;
        super.a(bundle);
        if (bundle == null || (bundle2 = bundle.getBundle("applovin_ad_view_info")) == null) {
            return;
        }
        this.f15978t.putBundle("applovin_ad_view_info", bundle2);
    }

    public void a(b4 b4Var) {
        this.f15979u.set(b4Var);
    }

    private t2(t2 t2Var, com.applovin.impl.mediation.h hVar) {
        super(t2Var.i(), t2Var.a(), t2Var.g(), hVar, t2Var.f13512a);
        this.f15978t = new Bundle();
        this.f15981w = new AtomicBoolean();
        this.f15979u = t2Var.f15979u;
        this.f15980v = t2Var.f15980v;
    }
}
