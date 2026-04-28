package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.mediation.h;
import com.applovin.impl.q2;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15065d;

    public /* synthetic */ t(int i7, Object obj, Object obj2, Object obj3) {
        this.f15062a = i7;
        this.f15063b = obj;
        this.f15064c = obj2;
        this.f15065d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15062a) {
            case 0:
                ((h.b) this.f15063b).a((MaxError) this.f15064c, (Bundle) this.f15065d);
                break;
            case 1:
                ((h.c) this.f15063b).a((MaxAdapter.InitializationStatus) this.f15064c, (String) this.f15065d);
                break;
            case 2:
                ((h) this.f15063b).a((q2) this.f15064c, (Runnable) this.f15065d);
                break;
            default:
                ((h) this.f15063b).a((String) this.f15064c, (Runnable) this.f15065d);
                break;
        }
    }
}
