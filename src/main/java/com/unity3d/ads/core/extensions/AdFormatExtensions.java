package com.unity3d.ads.core.extensions;

import A0.f;
import X8.d;
import com.unity3d.ads.AdFormat;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lgatewayprotocol/v1/InitializationResponseOuterClass$AdFormat;", "LX8/d;", "toUnityAdFormat", "(Lgatewayprotocol/v1/InitializationResponseOuterClass$AdFormat;)LX8/d;", "Lcom/unity3d/ads/AdFormat;", "toProtoAdFormat", "(Lcom/unity3d/ads/AdFormat;)Lgatewayprotocol/v1/InitializationResponseOuterClass$AdFormat;", "(Lcom/unity3d/ads/AdFormat;)LX8/d;", "unity-ads_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AdFormatExtensions {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[InitializationResponseOuterClass.AdFormat.values().length];
            try {
                iArr[InitializationResponseOuterClass.AdFormat.AD_FORMAT_REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitializationResponseOuterClass.AdFormat.AD_FORMAT_INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitializationResponseOuterClass.AdFormat.AD_FORMAT_BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AdFormat.values().length];
            try {
                iArr2[AdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final InitializationResponseOuterClass.AdFormat toProtoAdFormat(AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$1[adFormat.ordinal()];
        if (i7 == 1) {
            return InitializationResponseOuterClass.AdFormat.AD_FORMAT_BANNER;
        }
        if (i7 == 2) {
            return InitializationResponseOuterClass.AdFormat.AD_FORMAT_INTERSTITIAL;
        }
        if (i7 == 3) {
            return InitializationResponseOuterClass.AdFormat.AD_FORMAT_REWARDED;
        }
        throw new f();
    }

    public static final d toUnityAdFormat(InitializationResponseOuterClass.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$0[adFormat.ordinal()];
        if (i7 == 1) {
            return d.f8490b;
        }
        if (i7 == 2) {
            return d.f8489a;
        }
        if (i7 != 3) {
            return null;
        }
        return d.f8491c;
    }

    public static final d toUnityAdFormat(AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$1[adFormat.ordinal()];
        if (i7 == 1) {
            return d.f8491c;
        }
        if (i7 == 2) {
            return d.f8489a;
        }
        if (i7 == 3) {
            return d.f8490b;
        }
        throw new f();
    }
}
