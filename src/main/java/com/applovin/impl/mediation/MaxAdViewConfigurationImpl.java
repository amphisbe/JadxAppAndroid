package com.applovin.impl.mediation;

import com.applovin.mediation.MaxAdViewConfiguration;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdViewConfigurationImpl extends MaxAdViewConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaxAdViewConfiguration.AdaptiveType f14717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14719c;

    public static class BuilderImpl implements MaxAdViewConfiguration.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MaxAdViewConfiguration.AdaptiveType f14720a = MaxAdViewConfiguration.AdaptiveType.NONE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14721b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14722c = -1;

        @Override // com.applovin.mediation.MaxAdViewConfiguration.Builder
        public MaxAdViewConfiguration build() {
            return new MaxAdViewConfigurationImpl(this);
        }

        public MaxAdViewConfiguration.AdaptiveType getAdaptiveType() {
            return this.f14720a;
        }

        public int getAdaptiveWidth() {
            return this.f14721b;
        }

        public int getInlineMaximumHeight() {
            return this.f14722c;
        }

        @Override // com.applovin.mediation.MaxAdViewConfiguration.Builder
        public MaxAdViewConfiguration.Builder setAdaptiveType(MaxAdViewConfiguration.AdaptiveType adaptiveType) {
            com.applovin.impl.sdk.o.e("MaxAdViewConfiguration", "setAdaptiveType(adaptiveType=" + adaptiveType + ")");
            this.f14720a = adaptiveType;
            return this;
        }

        @Override // com.applovin.mediation.MaxAdViewConfiguration.Builder
        public MaxAdViewConfiguration.Builder setAdaptiveWidth(int i7) {
            com.applovin.impl.sdk.o.e("MaxAdViewConfiguration", "setAdaptiveWidth(adaptiveWidth=" + i7 + ")");
            this.f14721b = i7;
            return this;
        }

        @Override // com.applovin.mediation.MaxAdViewConfiguration.Builder
        public MaxAdViewConfiguration.Builder setInlineMaximumHeight(int i7) {
            com.applovin.impl.sdk.o.e("MaxAdViewConfiguration", "setInlineMaximumHeight(inlineMaximumHeight=" + i7 + ")");
            this.f14722c = i7;
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("MaxAdViewConfiguration.Builder{adaptiveType=");
            sb2.append(this.f14720a);
            sb2.append(", adaptiveWidth=");
            sb2.append(this.f14721b);
            sb2.append(", inlineMaximumHeight=");
            return AbstractC3879d.p(sb2, this.f14722c, "}");
        }
    }

    @Override // com.applovin.mediation.MaxAdViewConfiguration
    public MaxAdViewConfiguration.AdaptiveType getAdaptiveType() {
        return this.f14717a;
    }

    @Override // com.applovin.mediation.MaxAdViewConfiguration
    public int getAdaptiveWidth() {
        return this.f14718b;
    }

    @Override // com.applovin.mediation.MaxAdViewConfiguration
    public int getInlineMaximumHeight() {
        return this.f14719c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MaxAdViewConfiguration{adaptiveType=");
        sb2.append(this.f14717a);
        sb2.append(", adaptiveWidth=");
        sb2.append(this.f14718b);
        sb2.append(", inlineMaximumHeight=");
        return AbstractC3879d.p(sb2, this.f14719c, "}");
    }

    private MaxAdViewConfigurationImpl(BuilderImpl builderImpl) {
        this.f14717a = builderImpl.f14720a;
        this.f14718b = builderImpl.f14721b;
        this.f14719c = builderImpl.f14722c;
    }
}
