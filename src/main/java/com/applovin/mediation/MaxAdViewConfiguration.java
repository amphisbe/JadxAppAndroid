package com.applovin.mediation;

import com.applovin.impl.mediation.MaxAdViewConfigurationImpl;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX INFO: loaded from: classes.dex */
public abstract class MaxAdViewConfiguration {

    public enum AdaptiveType {
        NONE(DevicePublicKeyStringDef.NONE),
        ANCHORED("anchored"),
        INLINE("inline");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16445a;

        AdaptiveType(String str) {
            this.f16445a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f16445a;
        }
    }

    public interface Builder {
        MaxAdViewConfiguration build();

        Builder setAdaptiveType(AdaptiveType adaptiveType);

        Builder setAdaptiveWidth(int i7);

        Builder setInlineMaximumHeight(int i7);
    }

    public static Builder builder() {
        return new MaxAdViewConfigurationImpl.BuilderImpl();
    }

    public abstract AdaptiveType getAdaptiveType();

    public abstract int getAdaptiveWidth();

    public abstract int getInlineMaximumHeight();
}
