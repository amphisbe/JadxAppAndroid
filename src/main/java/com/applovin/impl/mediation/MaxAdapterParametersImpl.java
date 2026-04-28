package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.a3;
import com.applovin.impl.q2;
import com.applovin.impl.r4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdapterParametersImpl implements MaxAdapterResponseParameters, MaxAdapterSignalCollectionParameters, MaxAdapterInitializationParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f14731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f14732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f14733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f14734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f14735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f14736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f14738i;
    private String j;
    private long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MaxAdFormat f14739l;

    private MaxAdapterParametersImpl() {
    }

    public static MaxAdapterParametersImpl a(q2 q2Var) {
        MaxAdapterParametersImpl maxAdapterParametersImplA = a((a3) q2Var);
        maxAdapterParametersImplA.f14738i = q2Var.P();
        maxAdapterParametersImplA.j = q2Var.E();
        maxAdapterParametersImplA.k = q2Var.D();
        return maxAdapterParametersImplA;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters
    public MaxAdFormat getAdFormat() {
        return this.f14739l;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public String getAdUnitId() {
        return this.f14730a;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public long getBidExpirationMillis() {
        return this.k;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getBidResponse() {
        return this.j;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public String getConsentString() {
        return this.f14736g;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getCustomParameters() {
        return this.f14733d;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Map<String, Object> getLocalExtraParameters() {
        return this.f14731b;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getServerParameters() {
        return this.f14732c;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getThirdPartyAdPlacementId() {
        return this.f14738i;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Boolean hasUserConsent() {
        return this.f14734e;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Boolean isAgeRestrictedUser() {
        return null;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Boolean isDoNotSell() {
        return this.f14735f;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public boolean isTesting() {
        return this.f14737h;
    }

    public static MaxAdapterParametersImpl a(r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        MaxAdapterParametersImpl maxAdapterParametersImplA = a(r4Var);
        maxAdapterParametersImplA.f14730a = str;
        maxAdapterParametersImplA.f14739l = maxAdFormat;
        return maxAdapterParametersImplA;
    }

    public static MaxAdapterParametersImpl a(a3 a3Var) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = new MaxAdapterParametersImpl();
        maxAdapterParametersImpl.f14730a = a3Var.getAdUnitId();
        maxAdapterParametersImpl.f14734e = a3Var.n();
        maxAdapterParametersImpl.f14735f = a3Var.o();
        maxAdapterParametersImpl.f14736g = a3Var.d();
        maxAdapterParametersImpl.f14731b = a3Var.i();
        maxAdapterParametersImpl.f14732c = a3Var.l();
        maxAdapterParametersImpl.f14733d = a3Var.f();
        maxAdapterParametersImpl.f14737h = a3Var.p();
        return maxAdapterParametersImpl;
    }
}
