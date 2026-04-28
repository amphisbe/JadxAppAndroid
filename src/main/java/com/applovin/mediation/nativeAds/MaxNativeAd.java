package com.applovin.mediation.nativeAds;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.applovin.impl.mediation.nativeAds.MaxNativeAdImpl;
import com.applovin.mediation.MaxAdFormat;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaxNativeAd extends MaxNativeAdImpl {
    private static final float MINIMUM_STARS_TO_RENDER = 3.0f;
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final MaxAdFormat format;
    private final MaxNativeAdImage icon;
    private final View iconView;
    private boolean isExpired;
    private final MaxNativeAdImage mainImage;
    private final float mediaContentAspectRatio;
    private final View mediaView;
    private MaxNativeAdView nativeAdView;
    private final View optionsView;
    private final Double starRating;
    private final String title;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MaxAdFormat f16464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f16466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f16467d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f16468e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private MaxNativeAdImage f16469f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private View f16470g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private View f16471h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private View f16472i;
        private MaxNativeAdImage j;
        private float k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Double f16473l;

        public MaxNativeAd build() {
            return new MaxNativeAd(this);
        }

        public Builder setAdFormat(MaxAdFormat maxAdFormat) {
            this.f16464a = maxAdFormat;
            return this;
        }

        public Builder setAdvertiser(String str) {
            this.f16466c = str;
            return this;
        }

        public Builder setBody(String str) {
            this.f16467d = str;
            return this;
        }

        public Builder setCallToAction(String str) {
            this.f16468e = str;
            return this;
        }

        public Builder setIcon(MaxNativeAdImage maxNativeAdImage) {
            this.f16469f = maxNativeAdImage;
            return this;
        }

        public Builder setIconView(View view) {
            this.f16470g = view;
            return this;
        }

        public Builder setMainImage(MaxNativeAdImage maxNativeAdImage) {
            this.j = maxNativeAdImage;
            return this;
        }

        public Builder setMediaContentAspectRatio(float f5) {
            this.k = f5;
            return this;
        }

        public Builder setMediaView(View view) {
            this.f16472i = view;
            return this;
        }

        public Builder setOptionsView(View view) {
            this.f16471h = view;
            return this;
        }

        public Builder setStarRating(Double d9) {
            this.f16473l = d9;
            return this;
        }

        public Builder setTitle(String str) {
            this.f16465b = str;
            return this;
        }
    }

    public MaxNativeAd(Builder builder) {
        this.format = builder.f16464a;
        this.title = builder.f16465b;
        this.advertiser = builder.f16466c;
        this.body = builder.f16467d;
        this.callToAction = builder.f16468e;
        this.icon = builder.f16469f;
        this.iconView = builder.f16470g;
        this.optionsView = builder.f16471h;
        this.mediaView = builder.f16472i;
        this.mainImage = builder.j;
        this.mediaContentAspectRatio = builder.k;
        Double d9 = builder.f16473l;
        this.starRating = (d9 == null || d9.doubleValue() < 3.0d) ? null : d9;
    }

    public final String getAdvertiser() {
        return this.advertiser;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getCallToAction() {
        return this.callToAction;
    }

    public final MaxAdFormat getFormat() {
        return this.format;
    }

    public final MaxNativeAdImage getIcon() {
        return this.icon;
    }

    public final View getIconView() {
        return this.iconView;
    }

    public final MaxNativeAdImage getMainImage() {
        return this.mainImage;
    }

    public final float getMediaContentAspectRatio() {
        return this.mediaContentAspectRatio;
    }

    public final View getMediaView() {
        return this.mediaView;
    }

    public final View getOptionsView() {
        return this.optionsView;
    }

    public final Double getStarRating() {
        return this.starRating;
    }

    public final String getTitle() {
        return this.title;
    }

    public boolean isContainerClickable() {
        return false;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public void performClick() {
        Button callToActionButton;
        MaxNativeAdView maxNativeAdView = this.nativeAdView;
        if (maxNativeAdView == null || (callToActionButton = maxNativeAdView.getCallToActionButton()) == null) {
            return;
        }
        callToActionButton.performClick();
    }

    public boolean prepareForInteraction(List<View> list, ViewGroup viewGroup) {
        return false;
    }

    @Deprecated
    public void prepareViewForInteraction(MaxNativeAdView maxNativeAdView) {
    }

    public void setExpired() {
        this.isExpired = true;
    }

    public void setNativeAdView(MaxNativeAdView maxNativeAdView) {
        this.nativeAdView = maxNativeAdView;
    }

    public boolean shouldPrepareViewForInteractionOnMainThread() {
        return true;
    }

    public static class MaxNativeAdImage {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable f16474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f16475b;

        public MaxNativeAdImage(Drawable drawable) {
            this.f16474a = drawable;
        }

        public Drawable getDrawable() {
            return this.f16474a;
        }

        public Uri getUri() {
            return this.f16475b;
        }

        public MaxNativeAdImage(Uri uri) {
            this.f16475b = uri;
        }
    }
}
