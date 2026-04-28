package com.applovin.impl;

import android.app.Activity;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinAdView;

/* JADX INFO: loaded from: classes.dex */
public class t1 extends q1 {
    public t1(com.applovin.impl.sdk.ad.b bVar, Activity activity, com.applovin.impl.sdk.k kVar) {
        super(bVar, activity, kVar);
    }

    @Override // com.applovin.impl.q1
    public /* bridge */ /* synthetic */ void a(com.applovin.impl.adview.g gVar) {
        super.a(gVar);
    }

    public void a(com.applovin.impl.adview.g gVar, com.applovin.impl.adview.k kVar, AppLovinAdView appLovinAdView, ViewGroup viewGroup) {
        this.f15280d.addView(appLovinAdView);
        if (gVar != null) {
            a(this.f15279c.o(), (this.f15279c.G0() ? 3 : 5) | 48, gVar);
        }
        if (kVar != null) {
            this.f15280d.addView(kVar, this.f15281e);
        }
        if (viewGroup != null) {
            viewGroup.addView(this.f15280d);
        } else {
            this.f15278b.setContentView(this.f15280d);
        }
    }
}
