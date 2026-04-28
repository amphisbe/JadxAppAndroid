package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import c0.RunnableC1022d;
import com.applovin.impl.a7;
import com.applovin.impl.b7;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.a;
import com.applovin.impl.sdk.network.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v5;
import com.applovin.impl.w4;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class b extends w4 implements a.InterfaceC0032a, AppLovinAdLoadListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final List f15822A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final List f15823B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONObject f15824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONObject f15825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinNativeAdLoadListener f15826i;
    private String j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f15827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Double f15828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f15829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Uri f15830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Uri f15831p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b7 f15832q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Uri f15833r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Uri f15834s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Uri f15835t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Uri f15836u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f15837v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f15838w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List f15839x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f15840y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List f15841z;

    public b(JSONObject jSONObject, JSONObject jSONObject2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, k kVar) {
        super("TaskRenderNativeAd", kVar);
        this.j = "";
        this.k = "";
        this.f15827l = "";
        this.f15828m = null;
        this.f15829n = "";
        this.f15830o = null;
        this.f15831p = null;
        this.f15833r = null;
        this.f15834s = null;
        this.f15835t = null;
        this.f15836u = null;
        this.f15837v = new ArrayList();
        this.f15838w = new ArrayList();
        this.f15839x = new ArrayList();
        this.f15840y = new ArrayList();
        this.f15841z = new ArrayList();
        this.f15822A = new ArrayList();
        this.f15823B = new ArrayList();
        this.f15824g = jSONObject;
        this.f15825h = jSONObject2;
        this.f15826i = appLovinNativeAdLoadListener;
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String string = JsonUtils.getString(jSONObject, "url", null);
        if (StringUtils.isValidString(string)) {
            this.f15835t = Uri.parse(string);
            if (o.a()) {
                this.f16227c.a(this.f16226b, "Processed click destination URL: " + this.f15835t);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "fallback", null);
        if (StringUtils.isValidString(string2)) {
            this.f15836u = Uri.parse(string2);
            if (o.a()) {
                this.f16227c.a(this.f16226b, "Processed click destination backup URL: " + this.f15836u);
            }
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "clicktrackers", null);
        if (jSONArray != null) {
            if (!JsonUtils.getBoolean(this.f15824g, "use_requests_for_native_ad_click_postbacks", (Boolean) this.f16225a.a(l4.f14324I2)).booleanValue()) {
                try {
                    this.f15837v.addAll(JsonUtils.toList(jSONArray));
                    if (o.a()) {
                        this.f16227c.a(this.f16226b, "Processed click tracking URLs: " + this.f15837v);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (o.a()) {
                        this.f16227c.a(this.f16226b, "Failed to render click tracking URLs", th);
                        return;
                    }
                    return;
                }
            }
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i7, null);
                if (objectAtIndex instanceof String) {
                    String str = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str)) {
                        this.f15839x.add(new e.a(this.f16225a).b(str).b(false).a(false).h(f()).a());
                    }
                }
            }
            if (o.a()) {
                this.f16227c.a(this.f16226b, "Processed click tracking requests: " + this.f15839x);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (o.a()) {
            this.f16227c.a(this.f16226b, "Preparing native ad view components...");
        }
        try {
            appLovinNativeAdImpl.setUpNativeAdViewComponents();
            if (o.a()) {
                this.f16227c.a(this.f16226b, "Successfully prepared native ad view components");
            }
            appLovinNativeAdImpl.getAdEventTracker().h();
            this.f15826i.onNativeAdLoaded(appLovinNativeAdImpl);
        } catch (Throwable th) {
            if (o.a()) {
                this.f16227c.a(this.f16226b, "Failed to prepare native ad view components", th);
            }
            b(th.getMessage());
            this.f16225a.E().a(this.f16226b, "prepareNativeComponents", th);
        }
    }

    private void c(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        AppLovinSdkUtils.runOnUiThread(new RunnableC1022d(8, this, appLovinNativeAdImpl));
    }

    private boolean f() {
        return JsonUtils.getBoolean(this.f15824g, "fire_native_ad_postbacks_from_webview", (Boolean) this.f16225a.a(l4.f14317H2)).booleanValue();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        if (o.a()) {
            this.f16227c.a(this.f16226b, "VAST ad rendered successfully");
        }
        this.f15832q = (b7) appLovinAd;
        e();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i7) {
        if (o.a()) {
            this.f16227c.b(this.f16226b, "VAST ad failed to render");
        }
        e();
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r32 = 0;
        String string = JsonUtils.getString(this.f15824g, "privacy_icon_url", null);
        if (URLUtil.isValidUrl(string)) {
            this.f15833r = Uri.parse(string);
        }
        String string2 = JsonUtils.getString(this.f15824g, CampaignEx.JSON_KEY_PRIVACY_URL, null);
        if (URLUtil.isValidUrl(string2)) {
            this.f15834s = Uri.parse(string2);
        }
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f15824g, "ortb_response", (JSONObject) null);
        if (jSONObject == null || jSONObject.length() == 0) {
            if (o.a()) {
                this.f16227c.b(this.f16226b, "No oRtb response provided: " + this.f15824g);
            }
            b("No oRtb response provided");
            return;
        }
        String string3 = JsonUtils.getString(jSONObject, "version", null);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, AppMeasurementSdk.ConditionalUserProperty.VALUE, (JSONObject) null);
        if (o.a()) {
            Z1.a.y("Rendering native ad for oRTB version: ", string3, this.f16227c, this.f16226b);
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "native", jSONObject2);
        a(JsonUtils.getJSONObject(jSONObject3, "link", (JSONObject) null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject3, "assets", null);
        if (jSONArray == null || jSONArray.length() == 0) {
            if (o.a()) {
                this.f16227c.b(this.f16226b, "Unable to retrieve assets - failing ad load: " + this.f15824g);
            }
            b("Unable to retrieve assets");
            return;
        }
        String str = "";
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONArray, i7, (JSONObject) null);
            if (jSONObject4.has(CampaignEx.JSON_KEY_TITLE)) {
                this.j = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, CampaignEx.JSON_KEY_TITLE, (JSONObject) null), MimeTypes.BASE_TYPE_TEXT, null);
                if (o.a()) {
                    this.f16227c.a(this.f16226b, "Processed title: " + this.j);
                }
            } else if (jSONObject4.has("link")) {
                a(JsonUtils.getJSONObject(jSONObject4, "link", (JSONObject) null));
            } else if (jSONObject4.has("img")) {
                int i9 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, "img", (JSONObject) null);
                int i10 = JsonUtils.getInt(jSONObject5, "type", -1);
                String string4 = JsonUtils.getString(jSONObject5, "url", null);
                if (i10 == 1 || 3 == i9) {
                    this.f15830o = Uri.parse(string4);
                    if (o.a()) {
                        this.f16227c.a(this.f16226b, "Processed icon URL: " + this.f15830o);
                    }
                } else if (i10 == 3 || 2 == i9) {
                    this.f15831p = Uri.parse(string4);
                    if (o.a()) {
                        this.f16227c.a(this.f16226b, "Processed main image URL: " + this.f15831p);
                    }
                } else {
                    if (o.a()) {
                        this.f16227c.k(this.f16226b, "Unrecognized image: " + jSONObject4);
                    }
                    int i11 = JsonUtils.getInt(jSONObject5, SRStrategy.MEDIAINFO_KEY_WIDTH, -1);
                    int i12 = JsonUtils.getInt(jSONObject5, "h", -1);
                    if (i11 <= 0 || i12 <= 0) {
                        if (o.a()) {
                            this.f16227c.k(this.f16226b, "Skipping...");
                        }
                    } else if (i11 / i12 > 1.0d) {
                        if (o.a()) {
                            this.f16227c.a(this.f16226b, AbstractC4549a.f("Inferring main image from ", i11, TextureRenderKeys.KEY_IS_X, i12, "..."));
                        }
                        this.f15831p = Uri.parse(string4);
                    } else {
                        if (o.a()) {
                            this.f16227c.a(this.f16226b, AbstractC4549a.f("Inferring icon image from ", i11, TextureRenderKeys.KEY_IS_X, i12, "..."));
                        }
                        this.f15830o = Uri.parse(string4);
                    }
                }
            } else if (jSONObject4.has("video")) {
                String string5 = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "video", (JSONObject) null), "vasttag", null);
                if (StringUtils.isValidString(string5)) {
                    if (o.a()) {
                        this.f16227c.a(this.f16226b, "Processed VAST video");
                    }
                } else if (o.a()) {
                    this.f16227c.k(this.f16226b, "Ignoring invalid \"vasttag\" for video: " + jSONObject4);
                }
                str = string5;
            } else if (jSONObject4.has("data")) {
                int i13 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject4, "data", (JSONObject) null);
                int i14 = JsonUtils.getInt(jSONObject6, "type", -1);
                String string6 = JsonUtils.getString(jSONObject6, AppMeasurementSdk.ConditionalUserProperty.VALUE, null);
                if (i14 == 1 || i13 == 8) {
                    this.k = string6;
                    if (o.a()) {
                        this.f16227c.a(this.f16226b, "Processed advertiser: " + this.k);
                    }
                } else if (i14 == 2 || i13 == 4) {
                    this.f15827l = string6;
                    if (o.a()) {
                        this.f16227c.a(this.f16226b, "Processed body: " + this.f15827l);
                    }
                } else if (i14 == 12 || i13 == 5) {
                    this.f15829n = string6;
                    if (o.a()) {
                        this.f16227c.a(this.f16226b, "Processed cta: " + this.f15829n);
                    }
                } else if (i14 == 3 || i13 == 6) {
                    double dA = a7.a(string6, -1.0d);
                    if (dA != -1.0d) {
                        this.f15828m = Double.valueOf(dA);
                        if (o.a()) {
                            this.f16227c.a(this.f16226b, "Processed star rating: " + this.f15828m);
                        }
                    } else if (o.a()) {
                        Z1.a.y("Received invalid star rating: ", string6, this.f16227c, this.f16226b);
                    }
                } else if (o.a()) {
                    this.f16227c.k(this.f16226b, "Skipping unsupported data: " + jSONObject4);
                }
            } else if (o.a()) {
                this.f16227c.b(this.f16226b, "Unsupported asset object: " + jSONObject4);
            }
        }
        String string7 = JsonUtils.getString(jSONObject3, "jstracker", null);
        if (StringUtils.isValidString(string7)) {
            this.f15838w.add(string7);
            if (o.a()) {
                Z1.a.y("Processed jstracker: ", string7, this.f16227c, this.f16226b);
            }
        }
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject3, "imptrackers", null);
        if (jSONArray2 != null) {
            for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray2, i15, null);
                if (objectAtIndex instanceof String) {
                    String str2 = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str2)) {
                        this.f15840y.add(new e.a(this.f16225a).b(str2).b(false).a(false).h(f()).a());
                        if (o.a()) {
                            Z1.a.y("Processed imptracker URL: ", str2, this.f16227c, this.f16226b);
                        }
                    }
                }
            }
        }
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject3, "eventtrackers", null);
        if (jSONArray3 != null) {
            int i16 = 0;
            while (i16 < jSONArray3.length()) {
                JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONArray3, i16, (JSONObject) r32);
                int i17 = JsonUtils.getInt(jSONObject7, NotificationCompat.CATEGORY_EVENT, -1);
                int i18 = JsonUtils.getInt(jSONObject7, "method", -1);
                String string8 = JsonUtils.getString(jSONObject7, "url", r32);
                if (!TextUtils.isEmpty(string8)) {
                    if (i18 == 1 || i18 == 2) {
                        if (i18 == 2 && string8.startsWith("<script")) {
                            this.f15838w.add(string8);
                        } else {
                            e eVarB = new e.a(this.f16225a).b(string8).b(false).a(false).h(f() || i18 == 2).a();
                            if (i17 == 1) {
                                this.f15840y.add(eVarB);
                                if (o.a()) {
                                    Z1.a.y("Processed impression URL: ", string8, this.f16227c, this.f16226b);
                                }
                            } else if (i17 == 2) {
                                this.f15841z.add(eVarB);
                                if (o.a()) {
                                    Z1.a.y("Processed viewable MRC50 URL: ", string8, this.f16227c, this.f16226b);
                                }
                            } else if (i17 == 3) {
                                this.f15822A.add(eVarB);
                                if (o.a()) {
                                    Z1.a.y("Processed viewable MRC100 URL: ", string8, this.f16227c, this.f16226b);
                                }
                            } else if (i17 == 4) {
                                this.f15823B.add(eVarB);
                                if (o.a()) {
                                    Z1.a.y("Processed viewable video 50 URL: ", string8, this.f16227c, this.f16226b);
                                }
                            } else if (i17 == 555) {
                                if (o.a()) {
                                    Z1.a.y("Ignoring processing of OMID URL: ", string8, this.f16227c, this.f16226b);
                                }
                            } else if (o.a()) {
                                this.f16227c.b(this.f16226b, "Unsupported event tracker: " + jSONObject7);
                            }
                        }
                    } else if (o.a()) {
                        this.f16227c.b(this.f16226b, "Unsupported method for event tracker: " + jSONObject7);
                    }
                }
                i16++;
                r32 = 0;
            }
        }
        if (!StringUtils.isValidString(str)) {
            e();
            return;
        }
        if (o.a()) {
            this.f16227c.a(this.f16226b, "Processing VAST video...");
        }
        this.f16225a.q0().a(v5.a(str, JsonUtils.shallowCopy(this.f15824g), JsonUtils.shallowCopy(this.f15825h), this, this.f16225a));
    }

    private void e() {
        AppLovinNativeAdImpl appLovinNativeAdImplBuild = new AppLovinNativeAdImpl.Builder(JsonUtils.shallowCopy(this.f15824g), JsonUtils.shallowCopy(this.f15825h), this.f16225a).setTitle(this.j).setAdvertiser(this.k).setBody(this.f15827l).setCallToAction(this.f15829n).setStarRating(this.f15828m).setIconUri(this.f15830o).setMainImageUri(this.f15831p).setPrivacyIconUri(this.f15833r).setVastAd(this.f15832q).setPrivacyDestinationUri(this.f15834s).setClickDestinationUri(this.f15835t).setClickDestinationBackupUri(this.f15836u).setClickTrackingUrls(this.f15837v).setJsTrackers(this.f15838w).setClickTrackingRequests(this.f15839x).setImpressionRequests(this.f15840y).setViewableMRC50Requests(this.f15841z).setViewableMRC100Requests(this.f15822A).setViewableVideo50Requests(this.f15823B).build();
        appLovinNativeAdImplBuild.getAdEventTracker().e();
        if (o.a()) {
            this.f16227c.a(this.f16226b, "Starting cache task for type: " + appLovinNativeAdImplBuild.getType() + "...");
        }
        this.f16225a.q0().a((w4) new a(appLovinNativeAdImplBuild, this.f16225a, this), r5.b.CORE);
    }

    private void b(String str) {
        this.f15826i.onNativeAdLoadFailed(new AppLovinError(-6, str));
    }

    @Override // com.applovin.impl.sdk.nativeAd.a.InterfaceC0032a
    public void a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (o.a()) {
            this.f16227c.a(this.f16226b, "Successfully cached and loaded ad");
        }
        c(appLovinNativeAdImpl);
    }
}
