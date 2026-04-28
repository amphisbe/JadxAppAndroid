package com.applovin.impl.sdk;

import android.adservices.topics.GetTopicsRequest;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15951c;

    public /* synthetic */ u(int i7, Object obj, Object obj2) {
        this.f15949a = i7;
        this.f15951c = obj;
        this.f15950b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15949a) {
            case 0:
                ((AppLovinAdServiceImpl.c) this.f15951c).adReceived((com.applovin.impl.sdk.ad.b) this.f15950b);
                break;
            case 1:
                ((AppLovinAdLoadListener) this.f15951c).adReceived((com.applovin.impl.sdk.ad.b) this.f15950b);
                break;
            case 2:
                ((k) this.f15951c).a((AppLovinSdkInitializationConfiguration) this.f15950b);
                break;
            case 3:
                ((k) this.f15951c).b((String) this.f15950b);
                break;
            case 4:
                ((l) this.f15951c).b((AppLovinBidTokenCollectionListener) this.f15950b);
                break;
            case 5:
                ((n) this.f15951c).a((Long) this.f15950b);
                break;
            case 6:
                ((r) this.f15951c).a((GetTopicsRequest) this.f15950b);
                break;
            case 7:
                ((r) this.f15951c).a((List) this.f15950b);
                break;
            default:
                ((r) this.f15951c).a((String) this.f15950b);
                break;
        }
    }
}
