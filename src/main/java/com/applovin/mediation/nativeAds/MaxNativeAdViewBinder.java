package com.applovin.mediation.nativeAds;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class MaxNativeAdViewBinder {
    protected final int advertiserTextViewId;
    protected final int bodyTextViewId;
    protected final int callToActionButtonId;
    protected final int iconContentViewId;
    protected final int iconImageViewId;
    protected final int layoutResourceId;
    protected final View mainView;
    protected final int mediaContentFrameLayoutId;
    protected final int mediaContentViewGroupId;
    protected final int optionsContentFrameLayoutId;
    protected final int optionsContentViewGroupId;
    protected final int starRatingContentViewGroupId;
    protected final String templateType;
    protected final int titleTextViewId;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f16491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f16494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f16496f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16497g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f16498h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f16499i;
        private int j;
        private int k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f16500l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f16501m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f16502n;

        public Builder(View view) {
            this(-1, view);
        }

        public MaxNativeAdViewBinder build() {
            return new MaxNativeAdViewBinder(this.f16491a, this.f16492b, this.f16493c, this.f16494d, this.f16495e, this.f16496f, this.f16497g, this.j, this.f16498h, this.f16499i, this.k, this.f16500l, this.f16501m, this.f16502n);
        }

        public Builder setAdvertiserTextViewId(int i7) {
            this.f16494d = i7;
            return this;
        }

        public Builder setBodyTextViewId(int i7) {
            this.f16495e = i7;
            return this;
        }

        public Builder setCallToActionButtonId(int i7) {
            this.f16501m = i7;
            return this;
        }

        @Deprecated
        public Builder setIconContentViewId(int i7) {
            this.f16497g = i7;
            return this;
        }

        public Builder setIconImageViewId(int i7) {
            this.f16496f = i7;
            return this;
        }

        @Deprecated
        public Builder setMediaContentFrameLayoutId(int i7) {
            this.f16500l = i7;
            return this;
        }

        public Builder setMediaContentViewGroupId(int i7) {
            this.k = i7;
            return this;
        }

        @Deprecated
        public Builder setOptionsContentFrameLayoutId(int i7) {
            this.f16499i = i7;
            return this;
        }

        public Builder setOptionsContentViewGroupId(int i7) {
            this.f16498h = i7;
            return this;
        }

        public Builder setStarRatingContentViewGroupId(int i7) {
            this.j = i7;
            return this;
        }

        public Builder setTemplateType(String str) {
            this.f16502n = str;
            return this;
        }

        public Builder setTitleTextViewId(int i7) {
            this.f16493c = i7;
            return this;
        }

        public Builder(int i7) {
            this(i7, null);
        }

        private Builder(int i7, View view) {
            this.f16493c = -1;
            this.f16494d = -1;
            this.f16495e = -1;
            this.f16496f = -1;
            this.f16497g = -1;
            this.f16498h = -1;
            this.f16499i = -1;
            this.j = -1;
            this.k = -1;
            this.f16500l = -1;
            this.f16501m = -1;
            this.f16492b = i7;
            this.f16491a = view;
        }
    }

    private MaxNativeAdViewBinder(View view, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, String str) {
        this.mainView = view;
        this.layoutResourceId = i7;
        this.titleTextViewId = i9;
        this.advertiserTextViewId = i10;
        this.bodyTextViewId = i11;
        this.iconImageViewId = i12;
        this.iconContentViewId = i13;
        this.starRatingContentViewGroupId = i14;
        this.optionsContentViewGroupId = i15;
        this.optionsContentFrameLayoutId = i16;
        this.mediaContentViewGroupId = i17;
        this.mediaContentFrameLayoutId = i18;
        this.callToActionButtonId = i19;
        this.templateType = str;
    }
}
