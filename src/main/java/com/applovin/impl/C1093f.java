package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.y1;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1093f extends z1 {
    public C1093f(com.applovin.impl.sdk.k kVar) {
        super(kVar, y1.b.AD);
    }

    public void a(y1 y1Var, com.applovin.impl.sdk.ad.b bVar) {
        a(y1Var, bVar, new HashMap());
    }

    public void a(y1 y1Var, com.applovin.impl.sdk.ad.b bVar, Map map) {
        a(y1Var, bVar != null ? bVar.getAdZone() : null, bVar, null, map);
    }

    public void a(y1 y1Var, C1120t c1120t, AppLovinError appLovinError) {
        a(y1Var, c1120t, null, appLovinError, new HashMap());
    }

    private void a(y1 y1Var, C1120t c1120t, com.applovin.impl.sdk.ad.b bVar, AppLovinError appLovinError, Map map) {
        if (((Boolean) this.f16415a.a(l4.H)).booleanValue() && this.f16415a.G0()) {
            return;
        }
        if (bVar != null) {
            map.putAll(a2.a((AppLovinAdImpl) bVar));
        } else if (c1120t != null) {
            CollectionUtils.putStringIfValid("ad_zone_id", c1120t.e(), map);
            MaxAdFormat maxAdFormatD = c1120t.d();
            if (maxAdFormatD != null) {
                CollectionUtils.putStringIfValid("ad_format", maxAdFormatD.getLabel(), map);
            }
        }
        AppLovinAdSize appLovinAdSizeA = a(c1120t, bVar);
        if (appLovinAdSizeA != null) {
            CollectionUtils.putStringIfValid("ad_size", appLovinAdSizeA.getLabel(), map);
        }
        if (appLovinError != null) {
            CollectionUtils.putStringIfValid("error_message", appLovinError.getMessage(), map);
            CollectionUtils.putStringIfValid(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, String.valueOf(appLovinError.getCode()), map);
        }
        d(y1Var, map);
    }

    private AppLovinAdSize a(C1120t c1120t, com.applovin.impl.sdk.ad.b bVar) {
        AppLovinAdSize appLovinAdSizeF = c1120t != null ? c1120t.f() : null;
        if (appLovinAdSizeF != null) {
            return appLovinAdSizeF;
        }
        if (bVar != null) {
            return bVar.getSize();
        }
        return null;
    }
}
