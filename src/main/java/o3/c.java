package O3;

import android.os.Bundle;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAdRevenue;
import com.adjust.sdk.AdjustEvent;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinSdk;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.example.shortsky.Config;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kwai.network.sdk.event.AllianceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import org.json.JSONException;
import org.json.JSONObject;
import y2.g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static void a(AdValue adValue, AdInfoModel adInfoModel, ResponseInfo responseInfo) {
        AdapterResponseInfo loadedAdapterResponseInfo;
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        AdjustAdRevenue adjustAdRevenue = new AdjustAdRevenue("admob_sdk");
        adjustAdRevenue.setRevenue(Double.valueOf(adValue.getValueMicros() / 1000000.0d), adValue.getCurrencyCode());
        if (responseInfo != null && (loadedAdapterResponseInfo = responseInfo.getLoadedAdapterResponseInfo()) != null) {
            adjustAdRevenue.setAdRevenueNetwork(loadedAdapterResponseInfo.getAdSourceName());
        }
        Adjust.trackAdRevenue(adjustAdRevenue);
        AdjustEvent adjustEvent = new AdjustEvent("gxxg9g");
        adjustEvent.addPartnerParameter("currency", adValue.getCurrencyCode());
        adjustEvent.addPartnerParameter(AppMeasurementSdk.ConditionalUserProperty.VALUE, String.valueOf(adValue.getValueMicros() / 1000000.0d));
        Adjust.trackEvent(adjustEvent);
        if (adInfoModel == null || adInfoModel.getTypeInt() != 1) {
            return;
        }
        Config config = Config.INSTANCE;
        config.setVideoAdRevenueNum(config.getVideoAdRevenueNum() < Integer.MAX_VALUE ? config.getVideoAdRevenueNum() + 1 : 0);
        AbstractC3777b.C();
    }

    public static void b(MaxAd ad, AdInfoModel adInfoModel) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        AdjustAdRevenue adjustAdRevenue = new AdjustAdRevenue("applovin_max_sdk");
        adjustAdRevenue.setRevenue(Double.valueOf(ad.getRevenue()), AllianceConstants.Currency.USD);
        adjustAdRevenue.setAdRevenueNetwork(ad.getNetworkName());
        adjustAdRevenue.setAdRevenueUnit(ad.getAdUnitId());
        adjustAdRevenue.setAdRevenuePlacement(ad.getPlacement());
        Adjust.trackAdRevenue(adjustAdRevenue);
        AdjustEvent adjustEvent = new AdjustEvent("gxxg9g");
        adjustEvent.addPartnerParameter("currency", AppLovinSdk.getInstance(com.example.shortsky.b.a()).getConfiguration().getCountryCode());
        adjustEvent.addPartnerParameter(AppMeasurementSdk.ConditionalUserProperty.VALUE, String.valueOf(ad.getRevenue()));
        Adjust.trackEvent(adjustEvent);
        if (adInfoModel == null || adInfoModel.getTypeInt() != 1) {
            return;
        }
        Config config = Config.INSTANCE;
        config.setVideoAdRevenueNum(config.getVideoAdRevenueNum() < Integer.MAX_VALUE ? config.getVideoAdRevenueNum() + 1 : 0);
        AbstractC3777b.C();
    }

    public static void c(String adFormat, String adUnitId, ResponseInfo responseInfo, AdValue adValue) {
        String str;
        String adSourceInstanceId;
        String adSourceName;
        String adSourceId;
        String adSourceInstanceName;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        AdapterResponseInfo loadedAdapterResponseInfo = responseInfo != null ? responseInfo.getLoadedAdapterResponseInfo() : null;
        Bundle responseExtras = responseInfo != null ? responseInfo.getResponseExtras() : null;
        JSONObject jSONObject = new JSONObject();
        long valueMicros = adValue.getValueMicros();
        String currencyCode = adValue.getCurrencyCode();
        Intrinsics.checkNotNullExpressionValue(currencyCode, "getCurrencyCode(...)");
        int precisionType = adValue.getPrecisionType();
        str = "";
        if (loadedAdapterResponseInfo != null) {
            adSourceName = loadedAdapterResponseInfo.getAdSourceName();
            adSourceId = loadedAdapterResponseInfo.getAdSourceId();
            adSourceInstanceName = loadedAdapterResponseInfo.getAdSourceInstanceName();
            adSourceInstanceId = loadedAdapterResponseInfo.getAdSourceInstanceId();
        } else {
            adSourceInstanceId = "";
            adSourceName = adSourceInstanceId;
            adSourceId = adSourceName;
            adSourceInstanceName = adSourceId;
        }
        if (responseExtras != null) {
            String string = responseExtras.getString("mediation_group_name");
            if (string == null) {
                string = "";
            }
            String string2 = responseExtras.getString("mediation_ab_test_name");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = responseExtras.getString("mediation_ab_test_variant");
            str = string3 != null ? string3 : "";
            str2 = string2;
            String str4 = string;
            str3 = str;
            str = str4;
        } else {
            str2 = "";
            str3 = str2;
        }
        try {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, valueMicros);
            jSONObject.put("currency_code", currencyCode);
            jSONObject.put("precision", precisionType);
            jSONObject.put("ad_unit_id", adUnitId);
            jSONObject.put("ad_source_name", adSourceName);
            jSONObject.put(CampaignEx.JSON_KEY_AD_SOURCE_ID, adSourceId);
            jSONObject.put("ad_source_instance_name", adSourceInstanceName);
            jSONObject.put("ad_source_instance_id", adSourceInstanceId);
            jSONObject.put("mediation_group_name", str);
            jSONObject.put("mediation_ab_test_name", str2);
            jSONObject.put("mediation_ab_test_variant", str3);
            jSONObject.put("device_ad_mediation_platform", "admob_sdk");
            jSONObject.put("ad_format", adFormat);
        } catch (JSONException unused) {
        }
        g.a("googlePagSdkAdRevenue: " + jSONObject);
        PAGSdk.setAdRevenue(jSONObject);
    }

    public static void d(MaxAd maxAd) {
        Intrinsics.checkNotNullParameter(maxAd, "maxAd");
        double revenue = maxAd.getRevenue();
        String countryCode = AppLovinSdk.getInstance(com.example.shortsky.b.a()).getConfiguration().getCountryCode();
        String networkName = maxAd.getNetworkName();
        String adUnitId = maxAd.getAdUnitId();
        String string = maxAd.getFormat().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String placement = maxAd.getPlacement();
        String networkPlacement = maxAd.getNetworkPlacement();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("revenue", revenue);
            jSONObject.put("country_code", countryCode);
            jSONObject.put("network_name", networkName);
            jSONObject.put("ad_unit_id", adUnitId);
            jSONObject.put("ad_format", string);
            jSONObject.put("placement", placement);
            jSONObject.put("network_placement", networkPlacement);
            jSONObject.put("device_ad_mediation_platform", "applovin_max_sdk");
        } catch (JSONException unused) {
        }
        g.a("pagSdkSendAdRevenue: " + jSONObject);
        PAGSdk.setAdRevenue(jSONObject);
    }

    public static void e(AppLovinCommunicatorMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (Intrinsics.areEqual("max_revenue_events", message.getTopic())) {
            Bundle messageData = message.getMessageData();
            Intrinsics.checkNotNullExpressionValue(messageData, "getMessageData(...)");
            double d9 = messageData.getDouble("revenue");
            String string = messageData.getString("country_code");
            String str = string == null ? "" : string;
            String string2 = messageData.getString("network_name");
            String str2 = string2 == null ? "" : string2;
            String string3 = messageData.getString("max_ad_unit_id");
            String str3 = string3 == null ? "" : string3;
            String string4 = messageData.getString("third_party_ad_placement_id");
            String str4 = string4 == null ? "" : string4;
            String string5 = messageData.getString("ad_format");
            String str5 = string5 == null ? "" : string5;
            String string6 = messageData.getString("id");
            String str6 = string6 == null ? "" : string6;
            String string7 = messageData.getString("user_segment");
            AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new b(str6, d9, str, str2, string7 == null ? "" : string7, str3, str4, str5, null), 3);
        }
    }
}
