package com.applovin.mediation.ads;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.r;
import com.applovin.impl.r7;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxAdViewConfiguration;
import com.applovin.sdk.AppLovinSdk;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MaxAdViewImpl f16454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f16455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16456c;

    public MaxAdView(String str) {
        this(str, (MaxAdViewConfiguration) null);
    }

    private void a(String str, MaxAdFormat maxAdFormat, MaxAdViewConfiguration maxAdViewConfiguration, int i7, Context context) {
        View view = new View(context.getApplicationContext());
        this.f16455b = view;
        view.setBackgroundColor(0);
        addView(this.f16455b);
        this.f16455b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f16456c = getVisibility();
        this.f16454a = new MaxAdViewImpl(str.trim(), maxAdFormat, maxAdViewConfiguration, this, this.f16455b, context);
        setGravity(i7);
        if (getBackground() instanceof ColorDrawable) {
            setBackgroundColor(((ColorDrawable) getBackground()).getColor());
        }
        super.setBackgroundColor(0);
    }

    public void destroy() {
        this.f16454a.logApiCall("destroy()");
        this.f16454a.destroy();
    }

    public MaxAdFormat getAdFormat() {
        return this.f16454a.getAdFormat();
    }

    public String getAdUnitId() {
        return this.f16454a.getAdUnitId();
    }

    public String getPlacement() {
        this.f16454a.logApiCall("getPlacement()");
        return this.f16454a.getPlacement();
    }

    public void loadAd() {
        this.f16454a.logApiCall("loadAd()");
        this.f16454a.loadAd();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        if (isInEditMode()) {
            return;
        }
        this.f16454a.logApiCall("onWindowVisibilityChanged(visibility=" + i7 + ")");
        if (this.f16454a != null && r7.a(this.f16456c, i7)) {
            this.f16454a.onWindowVisibilityChanged(i7);
        }
        this.f16456c = i7;
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f16454a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f16454a.setAdReviewListener(maxAdReviewListener);
    }

    @Override // android.view.View
    public void setAlpha(float f5) {
        this.f16454a.logApiCall("setAlpha(alpha=" + f5 + ")");
        View view = this.f16455b;
        if (view != null) {
            view.setAlpha(f5);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        this.f16454a.logApiCall("setBackgroundColor(color=" + i7 + ")");
        MaxAdViewImpl maxAdViewImpl = this.f16454a;
        if (maxAdViewImpl != null) {
            maxAdViewImpl.setPublisherBackgroundColor(i7);
        }
        View view = this.f16455b;
        if (view != null) {
            view.setBackgroundColor(i7);
        }
    }

    public void setCustomData(String str) {
        this.f16454a.logApiCall("setCustomData(value=" + str + ")");
        this.f16454a.setCustomData(str);
    }

    public void setExtraParameter(String str, String str2) {
        this.f16454a.logApiCall(AbstractC4549a.i("setExtraParameter(key=", str, ", value=", str2, ")"));
        this.f16454a.setExtraParameter(str, str2);
    }

    public void setListener(MaxAdViewAdListener maxAdViewAdListener) {
        this.f16454a.logApiCall("setListener(listener=" + maxAdViewAdListener + ")");
        this.f16454a.setListener(maxAdViewAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f16454a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f16454a.setLocalExtraParameter(str, obj);
    }

    public void setPlacement(String str) {
        this.f16454a.logApiCall("setPlacement(placement=" + str + ")");
        this.f16454a.setPlacement(str);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f16454a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f16454a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f16454a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f16454a.setRevenueListener(maxAdRevenueListener);
    }

    public void startAutoRefresh() {
        this.f16454a.logApiCall("startAutoRefresh()");
        this.f16454a.startAutoRefresh();
    }

    public void stopAutoRefresh() {
        this.f16454a.logApiCall("stopAutoRefresh()");
        this.f16454a.stopAutoRefresh();
    }

    @Override // android.view.View
    public String toString() {
        MaxAdViewImpl maxAdViewImpl = this.f16454a;
        return maxAdViewImpl != null ? maxAdViewImpl.toString() : "MaxAdView";
    }

    public MaxAdView(String str, MaxAdFormat maxAdFormat) {
        this(str, maxAdFormat, (MaxAdViewConfiguration) null);
    }

    public MaxAdView(String str, MaxAdViewConfiguration maxAdViewConfiguration) {
        this(str, r.a(k.o()), maxAdViewConfiguration);
    }

    public MaxAdView(String str, MaxAdFormat maxAdFormat, MaxAdViewConfiguration maxAdViewConfiguration) {
        super(k.o());
        a.logApiCall("MaxAdView", "MaxAdView(adUnitId=" + str + ", adFormat=" + maxAdFormat + ", configuration=" + maxAdViewConfiguration + ")");
        a(str, maxAdFormat, maxAdViewConfiguration, 49, k.o());
    }

    public MaxAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaxAdView(Context context, AttributeSet attributeSet, int i7) {
        MaxAdFormat maxAdFormatA;
        super(context, attributeSet, i7);
        String strA = r.a(context, attributeSet, AppLovinAdView.NAMESPACE, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
        String strA2 = r.a(context, attributeSet, AppLovinAdView.NAMESPACE, "adFormat");
        if (StringUtils.isValidString(strA2)) {
            maxAdFormatA = MaxAdFormat.formatFromString(strA2);
        } else {
            maxAdFormatA = r.a(context);
        }
        MaxAdFormat maxAdFormat = maxAdFormatA;
        int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 49);
        if (strA != null) {
            if (!TextUtils.isEmpty(strA)) {
                if (isInEditMode()) {
                    a(context);
                    return;
                } else {
                    a(strA, maxAdFormat, null, attributeIntValue, context);
                    return;
                }
            }
            throw new IllegalArgumentException("Empty ad unit ID specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    private void a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i7 = displayMetrics.widthPixels;
        int i9 = displayMetrics.heightPixels;
        TextView textView = new TextView(context);
        textView.setBackgroundColor(Color.rgb(220, 220, 220));
        textView.setTextColor(-16777216);
        textView.setText("AppLovin MAX Ad");
        textView.setGravity(17);
        addView(textView, i7, i9);
    }

    @Deprecated
    public MaxAdView(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    @Deprecated
    public MaxAdView(String str, AppLovinSdk appLovinSdk, Context context) {
        this(str, r.a(context), context);
    }

    @Deprecated
    public MaxAdView(String str, MaxAdFormat maxAdFormat, Context context) {
        this(str, maxAdFormat, AppLovinSdk.getInstance(context), context);
    }

    @Deprecated
    public MaxAdView(String str, MaxAdFormat maxAdFormat, AppLovinSdk appLovinSdk, Context context) {
        super(context);
        a.logApiCall("MaxAdView", "MaxAdView(adUnitId=" + str + ", adFormat=" + maxAdFormat + ")");
        a(str, maxAdFormat, null, 49, context);
    }
}
