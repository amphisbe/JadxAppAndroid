package com.example.shortsky.model;

import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00061"}, d2 = {"Lcom/example/shortsky/model/AdjInfoModel;", "", "trackerToken", "", "trackerName", "network", MBInterstitialActivity.INTENT_CAMAPIGN, "adgroup", "creative", "clickLabel", "costType", "costAmount", "costCurrency", "fbInstallReferrer", "jsonResponse", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTrackerToken", "()Ljava/lang/String;", "getTrackerName", "getNetwork", "getCampaign", "getAdgroup", "getCreative", "getClickLabel", "getCostType", "getCostAmount", "getCostCurrency", "getFbInstallReferrer", "getJsonResponse", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdjInfoModel {
    private final String adgroup;
    private final String campaign;
    private final String clickLabel;
    private final String costAmount;
    private final String costCurrency;
    private final String costType;
    private final String creative;
    private final String fbInstallReferrer;
    private final String jsonResponse;
    private final String network;
    private final String trackerName;
    private final String trackerToken;

    public AdjInfoModel(String trackerToken, String trackerName, String network, String campaign, String adgroup, String creative, String clickLabel, String costType, String costAmount, String costCurrency, String fbInstallReferrer, String jsonResponse) {
        Intrinsics.checkNotNullParameter(trackerToken, "trackerToken");
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(adgroup, "adgroup");
        Intrinsics.checkNotNullParameter(creative, "creative");
        Intrinsics.checkNotNullParameter(clickLabel, "clickLabel");
        Intrinsics.checkNotNullParameter(costType, "costType");
        Intrinsics.checkNotNullParameter(costAmount, "costAmount");
        Intrinsics.checkNotNullParameter(costCurrency, "costCurrency");
        Intrinsics.checkNotNullParameter(fbInstallReferrer, "fbInstallReferrer");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        this.trackerToken = trackerToken;
        this.trackerName = trackerName;
        this.network = network;
        this.campaign = campaign;
        this.adgroup = adgroup;
        this.creative = creative;
        this.clickLabel = clickLabel;
        this.costType = costType;
        this.costAmount = costAmount;
        this.costCurrency = costCurrency;
        this.fbInstallReferrer = fbInstallReferrer;
        this.jsonResponse = jsonResponse;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrackerToken() {
        return this.trackerToken;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCostCurrency() {
        return this.costCurrency;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFbInstallReferrer() {
        return this.fbInstallReferrer;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getJsonResponse() {
        return this.jsonResponse;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTrackerName() {
        return this.trackerName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCampaign() {
        return this.campaign;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAdgroup() {
        return this.adgroup;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCreative() {
        return this.creative;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClickLabel() {
        return this.clickLabel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCostType() {
        return this.costType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCostAmount() {
        return this.costAmount;
    }

    public final AdjInfoModel copy(String trackerToken, String trackerName, String network, String campaign, String adgroup, String creative, String clickLabel, String costType, String costAmount, String costCurrency, String fbInstallReferrer, String jsonResponse) {
        Intrinsics.checkNotNullParameter(trackerToken, "trackerToken");
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(adgroup, "adgroup");
        Intrinsics.checkNotNullParameter(creative, "creative");
        Intrinsics.checkNotNullParameter(clickLabel, "clickLabel");
        Intrinsics.checkNotNullParameter(costType, "costType");
        Intrinsics.checkNotNullParameter(costAmount, "costAmount");
        Intrinsics.checkNotNullParameter(costCurrency, "costCurrency");
        Intrinsics.checkNotNullParameter(fbInstallReferrer, "fbInstallReferrer");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        return new AdjInfoModel(trackerToken, trackerName, network, campaign, adgroup, creative, clickLabel, costType, costAmount, costCurrency, fbInstallReferrer, jsonResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdjInfoModel)) {
            return false;
        }
        AdjInfoModel adjInfoModel = (AdjInfoModel) other;
        return Intrinsics.areEqual(this.trackerToken, adjInfoModel.trackerToken) && Intrinsics.areEqual(this.trackerName, adjInfoModel.trackerName) && Intrinsics.areEqual(this.network, adjInfoModel.network) && Intrinsics.areEqual(this.campaign, adjInfoModel.campaign) && Intrinsics.areEqual(this.adgroup, adjInfoModel.adgroup) && Intrinsics.areEqual(this.creative, adjInfoModel.creative) && Intrinsics.areEqual(this.clickLabel, adjInfoModel.clickLabel) && Intrinsics.areEqual(this.costType, adjInfoModel.costType) && Intrinsics.areEqual(this.costAmount, adjInfoModel.costAmount) && Intrinsics.areEqual(this.costCurrency, adjInfoModel.costCurrency) && Intrinsics.areEqual(this.fbInstallReferrer, adjInfoModel.fbInstallReferrer) && Intrinsics.areEqual(this.jsonResponse, adjInfoModel.jsonResponse);
    }

    public final String getAdgroup() {
        return this.adgroup;
    }

    public final String getCampaign() {
        return this.campaign;
    }

    public final String getClickLabel() {
        return this.clickLabel;
    }

    public final String getCostAmount() {
        return this.costAmount;
    }

    public final String getCostCurrency() {
        return this.costCurrency;
    }

    public final String getCostType() {
        return this.costType;
    }

    public final String getCreative() {
        return this.creative;
    }

    public final String getFbInstallReferrer() {
        return this.fbInstallReferrer;
    }

    public final String getJsonResponse() {
        return this.jsonResponse;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final String getTrackerName() {
        return this.trackerName;
    }

    public final String getTrackerToken() {
        return this.trackerToken;
    }

    public int hashCode() {
        return this.jsonResponse.hashCode() + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(this.trackerToken.hashCode() * 31, 31, this.trackerName), 31, this.network), 31, this.campaign), 31, this.adgroup), 31, this.creative), 31, this.clickLabel), 31, this.costType), 31, this.costAmount), 31, this.costCurrency), 31, this.fbInstallReferrer);
    }

    public String toString() {
        String str = this.trackerToken;
        String str2 = this.trackerName;
        String str3 = this.network;
        String str4 = this.campaign;
        String str5 = this.adgroup;
        String str6 = this.creative;
        String str7 = this.clickLabel;
        String str8 = this.costType;
        String str9 = this.costAmount;
        String str10 = this.costCurrency;
        String str11 = this.fbInstallReferrer;
        String str12 = this.jsonResponse;
        StringBuilder sbQ = Z1.a.q("AdjInfoModel(trackerToken=", str, ", trackerName=", str2, ", network=");
        AbstractC3879d.w(sbQ, str3, ", campaign=", str4, ", adgroup=");
        AbstractC3879d.w(sbQ, str5, ", creative=", str6, ", clickLabel=");
        AbstractC3879d.w(sbQ, str7, ", costType=", str8, ", costAmount=");
        AbstractC3879d.w(sbQ, str9, ", costCurrency=", str10, ", fbInstallReferrer=");
        return e.j(sbQ, str11, ", jsonResponse=", str12, ")");
    }
}
