package com.facebook.ads;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdSizeApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdSize implements Serializable {
    private final int UNDEFINED;

    @Nullable
    private AdSizeApi mAdSizeApi;
    private final int mInitHeight;
    private final int mInitSizeType;
    private final int mInitWidth;

    @Deprecated
    public static final AdSize BANNER_320_50 = new AdSize(4);
    public static final AdSize INTERSTITIAL = new AdSize(100);
    public static final AdSize BANNER_HEIGHT_50 = new AdSize(5);
    public static final AdSize BANNER_HEIGHT_90 = new AdSize(6);
    public static final AdSize RECTANGLE_HEIGHT_250 = new AdSize(7);

    public AdSize(int i7, int i9) {
        this.UNDEFINED = -1;
        this.mInitSizeType = -1;
        this.mInitWidth = i7;
        this.mInitHeight = i9;
    }

    public static AdSize fromWidthAndHeight(int i7, int i9) {
        AdSize adSize = INTERSTITIAL;
        if (adSize.getHeight() == i9 && adSize.getWidth() == i7) {
            return adSize;
        }
        AdSize adSize2 = BANNER_320_50;
        if (adSize2.getHeight() == i9 && adSize2.getWidth() == i7) {
            return adSize2;
        }
        AdSize adSize3 = BANNER_HEIGHT_50;
        if (adSize3.getHeight() == i9 && adSize3.getWidth() == i7) {
            return adSize3;
        }
        AdSize adSize4 = BANNER_HEIGHT_90;
        if (adSize4.getHeight() == i9 && adSize4.getWidth() == i7) {
            return adSize4;
        }
        AdSize adSize5 = RECTANGLE_HEIGHT_250;
        if (adSize5.getHeight() == i9 && adSize5.getWidth() == i7) {
            return adSize5;
        }
        throw new IllegalArgumentException("Can't create AdSize using this width = " + i7 + " && height = " + i9);
    }

    private AdSizeApi getAdSizeApi(int i7) {
        if (this.mAdSizeApi == null) {
            this.mAdSizeApi = DynamicLoaderFactory.makeLoaderUnsafe().createAdSizeApi(i7);
        }
        return this.mAdSizeApi;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AdSize adSize = (AdSize) obj;
        return getWidth() == adSize.getWidth() && getHeight() == adSize.getHeight();
    }

    public int getHeight() {
        int i7 = this.mInitSizeType;
        return i7 != -1 ? getAdSizeApi(i7).getHeight() : this.mInitHeight;
    }

    public int getWidth() {
        int i7 = this.mInitSizeType;
        return i7 != -1 ? getAdSizeApi(i7).getWidth() : this.mInitWidth;
    }

    public int hashCode() {
        return getHeight() + (getWidth() * 31);
    }

    private AdSize(int i7) {
        this.UNDEFINED = -1;
        this.mInitSizeType = i7;
        this.mInitWidth = -1;
        this.mInitHeight = -1;
    }
}
