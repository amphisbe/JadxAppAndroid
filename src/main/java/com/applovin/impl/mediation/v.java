package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.mediation.h;
import com.applovin.impl.t2;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15072e;

    public /* synthetic */ v(int i7, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f15068a = i7;
        this.f15069b = obj;
        this.f15070c = obj2;
        this.f15071d = obj3;
        this.f15072e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15068a) {
            case 0:
                ((h.b) this.f15069b).a((t2) this.f15070c, (MaxReward) this.f15071d, (Bundle) this.f15072e);
                break;
            case 1:
                ((h.b) this.f15069b).a((Runnable) this.f15070c, (MaxAdListener) this.f15071d, (String) this.f15072e);
                break;
            case 2:
                ((MediationServiceImpl) this.f15069b).a((t2) this.f15070c, (Long) this.f15071d, (MaxAdListener) this.f15072e);
                break;
            case 3:
                ((h) this.f15069b).a((MaxAdapter.OnCompletionListener) this.f15070c, (MaxAdapterInitializationParameters) this.f15071d, (Activity) this.f15072e);
                break;
            default:
                ((h) this.f15069b).a((MaxAdapterResponseParameters) this.f15070c, (MaxAdFormat) this.f15071d, (Activity) this.f15072e);
                break;
        }
    }
}
