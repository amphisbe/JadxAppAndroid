package com.applovin.impl.mediation;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.view.Lifecycle;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.q2;
import com.applovin.impl.t2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15031a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediationServiceImpl f15032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f15033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f15034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a.InterfaceC0025a f15035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f15036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f15037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f15038h;

    public /* synthetic */ l(MediationServiceImpl mediationServiceImpl, h hVar, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, q2 q2Var, Activity activity, a.InterfaceC0025a interfaceC0025a) {
        this.f15032b = mediationServiceImpl;
        this.f15033c = hVar;
        this.f15036f = str;
        this.f15037g = maxAdapterParametersImpl;
        this.f15038h = q2Var;
        this.f15034d = activity;
        this.f15035e = interfaceC0025a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15031a) {
            case 0:
                this.f15032b.a(this.f15033c, (String) this.f15036f, (MaxAdapterParametersImpl) this.f15037g, (q2) this.f15038h, this.f15034d, this.f15035e);
                break;
            default:
                this.f15032b.a((t2) this.f15036f, this.f15033c, (ViewGroup) this.f15037g, (Lifecycle) this.f15038h, this.f15034d, this.f15035e);
                break;
        }
    }

    public /* synthetic */ l(MediationServiceImpl mediationServiceImpl, t2 t2Var, h hVar, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, a.InterfaceC0025a interfaceC0025a) {
        this.f15032b = mediationServiceImpl;
        this.f15036f = t2Var;
        this.f15033c = hVar;
        this.f15037g = viewGroup;
        this.f15038h = lifecycle;
        this.f15034d = activity;
        this.f15035e = interfaceC0025a;
    }
}
