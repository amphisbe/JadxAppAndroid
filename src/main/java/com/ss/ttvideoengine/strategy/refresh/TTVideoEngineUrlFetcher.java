package com.ss.ttvideoengine.strategy.refresh;

import androidx.annotation.NonNull;
import com.ss.ttvideoengine.TTVideoEngine;

/* JADX INFO: loaded from: classes4.dex */
public interface TTVideoEngineUrlFetcher extends TTVideoEngineFetcher<UrlRequest, UrlResult> {

    public interface Factory {
        TTVideoEngineUrlFetcher create(@NonNull TTVideoEngine tTVideoEngine);
    }

    public static class UrlRequest {
        public final String cacheKey;
        public final String url;
        public final String vid;

        public UrlRequest(String str, String str2, String str3) {
            this.vid = str;
            this.cacheKey = str2;
            this.url = str3;
        }

        public static String dump(UrlRequest urlRequest) {
            if (urlRequest == null) {
                return null;
            }
            return urlRequest.vid + " " + urlRequest.cacheKey + " " + urlRequest.url;
        }
    }

    public static class UrlResult {
        public final long expireTimeInMS;
        public final String url;

        public UrlResult(String str, long j) {
            this.url = str;
            this.expireTimeInMS = j;
        }

        public static String dump(UrlResult urlResult) {
            if (urlResult == null) {
                return null;
            }
            return urlResult.url + " " + urlResult.expireTimeInMS;
        }
    }
}
