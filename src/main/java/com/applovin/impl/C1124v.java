package com.applovin.impl;

import android.content.Context;
import com.amazon.aps.ads.Aps;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.applovin.mediation.MaxAdFormat;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1124v implements DTBAdCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaxAdFormat f16088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f16089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DTBAdRequest f16090c;

    /* JADX INFO: renamed from: com.applovin.impl.v$a */
    public interface a {
        void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat);

        void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat);
    }

    public C1124v(C1126w c1126w, MaxAdFormat maxAdFormat, Context context, a aVar) {
        this(Arrays.asList(c1126w.a()), maxAdFormat, context, aVar);
    }

    public void a() {
        DTBAdRequest dTBAdRequest = this.f16090c;
        if (dTBAdRequest == null) {
            this.f16089b.onAdLoadFailed(null, this.f16088a);
        } else {
            dTBAdRequest.loadAd(this);
        }
    }

    public void onFailure(AdError adError) {
        this.f16089b.onAdLoadFailed(adError, this.f16088a);
    }

    public void onSuccess(DTBAdResponse dTBAdResponse) {
        this.f16089b.onAdResponseLoaded(dTBAdResponse, this.f16088a);
    }

    public C1124v(List list, MaxAdFormat maxAdFormat, Context context, a aVar) {
        this.f16088a = maxAdFormat;
        this.f16089b = aVar;
        try {
            DTBAdSize[] dTBAdSizeArr = new DTBAdSize[list.size()];
            for (int i7 = 0; i7 < list.size(); i7++) {
                Object obj = list.get(i7);
                if (obj instanceof DTBAdSize) {
                    dTBAdSizeArr[i7] = (DTBAdSize) obj;
                }
            }
            if (a7.a(Aps.getSdkVersion(), "10.0.0") >= 0) {
                Class<?> cls = Class.forName("com.amazon.aps.ads.model.ApsAdNetwork");
                Class<?> cls2 = Class.forName("com.amazon.device.ads.DTBAdNetworkInfo");
                this.f16090c = (DTBAdRequest) DTBAdRequest.class.getConstructor(Context.class, cls2).newInstance(context.getApplicationContext(), cls2.getConstructor(cls).newInstance(cls.getField("MAX").get(null)));
            } else {
                this.f16090c = (DTBAdRequest) DTBAdRequest.class.getConstructor(null).newInstance(null);
            }
            this.f16090c.setSizes(dTBAdSizeArr);
        } catch (Throwable unused) {
        }
    }
}
