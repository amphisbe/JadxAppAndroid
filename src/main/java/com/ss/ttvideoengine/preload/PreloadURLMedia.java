package com.ss.ttvideoengine.preload;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.DataLoaderResourceProvider;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class PreloadURLMedia extends PreloadMedia {

    @Nullable
    private HashMap<String, String> mHeaders;

    @Nullable
    private DataLoaderResourceProvider mProvider;

    @Nullable
    private String[] mUrls;

    public PreloadURLMedia(String str, @Nullable String str2, long j, String[] strArr) {
        this.mProvider = null;
        this.mHeaders = null;
        this.mCacheKey = str;
        this.mVideoId = str2;
        this.mPreloadSize = j;
        this.mUrls = strArr;
    }

    public HashMap<String, String> customHeaders() {
        return this.mHeaders;
    }

    @Override // com.ss.ttvideoengine.preload.PreloadMedia
    public boolean equals(Object obj) {
        boolean z3 = false;
        if (obj == null) {
            return false;
        }
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof PreloadURLMedia)) {
            return false;
        }
        PreloadURLMedia preloadURLMedia = (PreloadURLMedia) obj;
        boolean z7 = this.mPreloadSize == preloadURLMedia.mPreloadSize && this.mCacheKey.equals(preloadURLMedia.mCacheKey);
        if (getCallBackListener() != null || preloadURLMedia.getCallBackListener() != null) {
            if (getCallBackListener() == null || preloadURLMedia.getCallBackListener() == null) {
                z7 = false;
            }
            if (z7) {
                z7 = z7 && getCallBackListener() == preloadURLMedia.getCallBackListener();
            }
        }
        DataLoaderResourceProvider dataLoaderResourceProvider = this.mProvider;
        if (dataLoaderResourceProvider == null && preloadURLMedia.mProvider == null) {
            return z7;
        }
        if (dataLoaderResourceProvider == null || preloadURLMedia.mProvider == null) {
            z7 = false;
        }
        if (!z7) {
            return z7;
        }
        if (z7 && dataLoaderResourceProvider == preloadURLMedia.mProvider) {
            z3 = true;
        }
        return z3;
    }

    @Nullable
    public DataLoaderResourceProvider getProvider() {
        return this.mProvider;
    }

    @Nullable
    public String[] getUrls() {
        return this.mUrls;
    }

    @Override // com.ss.ttvideoengine.preload.PreloadMedia
    public int hashCode() {
        int iHashCode = super.hashCode();
        if (this.mProvider != null) {
            iHashCode = Objects.hash(Integer.valueOf(super.hashCode()), this.mProvider);
        }
        String[] strArr = this.mUrls;
        return strArr != null ? (iHashCode * 31) + Arrays.hashCode(strArr) : iHashCode;
    }

    public void setCustomHeader(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mHeaders == null) {
            this.mHeaders = new HashMap<>();
        }
        this.mHeaders.put(str.substring(0, 1).toUpperCase() + str.substring(1), str2);
    }

    public void setProvider(@Nullable DataLoaderResourceProvider dataLoaderResourceProvider) {
        this.mProvider = dataLoaderResourceProvider;
    }

    public void setUrls(String[] strArr) {
        this.mUrls = strArr;
    }

    public PreloadURLMedia(String str, @Nullable String str2, long j, DataLoaderResourceProvider dataLoaderResourceProvider) {
        this.mUrls = null;
        this.mHeaders = null;
        this.mProvider = dataLoaderResourceProvider;
        this.mVideoId = str2;
        this.mPreloadSize = j;
        this.mCacheKey = str;
    }
}
