package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1131y0 extends k2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.applovin.impl.sdk.k f16279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f16280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f16281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f16282h;

    /* JADX INFO: renamed from: com.applovin.impl.y0$a */
    public enum a {
        RECENT_ADS,
        COUNT
    }

    public C1131y0(Context context) {
        super(context);
        this.f16281g = new AtomicBoolean();
        this.f16282h = new ArrayList();
    }

    public void a(List list, com.applovin.impl.sdk.k kVar) {
        Activity activityU0;
        this.f16279e = kVar;
        this.f16280f = list;
        if (!(this.f14214a instanceof Activity) && (activityU0 = kVar.u0()) != null) {
            this.f14214a = activityU0;
        }
        if (list != null && this.f16281g.compareAndSet(false, true)) {
            this.f16282h = a(this.f16280f);
        }
        AppLovinSdkUtils.runOnUiThread(new M(this, 11));
    }

    @Override // com.applovin.impl.k2
    public int b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.k2
    public List c(int i7) {
        return this.f16282h;
    }

    public List d() {
        return this.f16280f;
    }

    public com.applovin.impl.sdk.k e() {
        return this.f16279e;
    }

    public boolean f() {
        return this.f16282h.size() == 0;
    }

    public void g() {
        this.f16281g.compareAndSet(true, false);
    }

    public String toString() {
        return "CreativeDebuggerListAdapter{isInitialized=" + this.f16281g.get() + "}";
    }

    @Override // com.applovin.impl.k2
    public int d(int i7) {
        return this.f16282h.size();
    }

    @Override // com.applovin.impl.k2
    public j2 e(int i7) {
        return new j4("RECENT ADS");
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new k1((l1) it.next(), this.f14214a));
        }
        return arrayList;
    }
}
