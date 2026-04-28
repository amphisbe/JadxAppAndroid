package com.ss.ttvideoengine.source;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class DirectUrlSource implements StrategySource {
    public static final int KEY_LITE_EDITION = 1;
    private static final int KEY_PRO_EDITION = 2;
    private final int codecStrategy;
    private final boolean smartUrlEnabled;
    private final int smartUrlVersion;
    private final Object tag;
    private final List<UrlItem> urlItems;

    @NonNull
    private final String vid;

    public static class Builder {
        private int codecStrategy;
        private boolean smartUrlEnabled;
        private Object tag;

        @Nullable
        private String vid;
        private final List<UrlItem> items = new ArrayList();
        private int smartUrlVersion = 1;

        public Builder addItem(@NonNull UrlItem urlItem) {
            if (urlItem == null) {
                throw new NullPointerException("urlItem = null");
            }
            this.items.add(urlItem);
            return this;
        }

        public DirectUrlSource build() {
            if (this.items.isEmpty()) {
                throw new IllegalArgumentException("items is empty");
            }
            return new DirectUrlSource(this);
        }

        public Builder setCodecStrategy(int i7) {
            this.codecStrategy = i7;
            return this;
        }

        public Builder setSmartUrlEnabled(boolean z3) {
            this.smartUrlEnabled = z3;
            return this;
        }

        public Builder setSmartUrlVersion(int i7) {
            this.smartUrlVersion = i7;
            return this;
        }

        public Builder setTag(Object obj) {
            this.tag = obj;
            return this;
        }

        public Builder setVid(@Nullable String str) {
            this.vid = str;
            return this;
        }
    }

    public static class UrlItem {

        @Nullable
        private final String cacheKey;

        @Nullable
        private final String encodeType;

        @Nullable
        private final String playAuth;
        private final long urlExpiredTime;

        @Nullable
        private final String[] urlExpires;

        @NonNull
        private final String[] urls;

        public static class Builder {

            @Nullable
            private String cacheKey;

            @Nullable
            private String encodeType;

            @Nullable
            private String playAuth;
            private long urlExpiredTime;
            private String[] urlExpires;
            private String[] urls;

            public Builder() {
            }

            private static void checkUrls(String[] strArr) {
                if (strArr == null) {
                    throw new NullPointerException("urls = null");
                }
                if (strArr.length == 0) {
                    throw new IllegalArgumentException("urls is empty");
                }
                if (TextUtils.isEmpty(strArr[0])) {
                    throw new IllegalArgumentException("urls[0] = null");
                }
            }

            public UrlItem build() {
                checkUrls(this.urls);
                return new UrlItem(this);
            }

            public Builder setCacheKey(@Nullable String str) {
                this.cacheKey = str;
                return this;
            }

            public Builder setEncodeType(@Nullable String str) {
                this.encodeType = str;
                return this;
            }

            public Builder setPlayAuth(@Nullable String str) {
                this.playAuth = str;
                return this;
            }

            public Builder setUrl(@NonNull String str) {
                if (str == null) {
                    throw new NullPointerException("url = null");
                }
                this.urls = new String[]{str};
                return this;
            }

            public Builder setUrlExpire(@NonNull String str) {
                if (str == null) {
                    throw new NullPointerException("expire = null");
                }
                this.urlExpires = new String[]{str};
                return this;
            }

            public Builder setUrlExpiredTime(long j) {
                this.urlExpiredTime = j;
                return this;
            }

            public Builder setUrlExpires(@Nullable String[] strArr) {
                this.urlExpires = strArr;
                return this;
            }

            public Builder setUrls(@NonNull String[] strArr) {
                checkUrls(strArr);
                this.urls = strArr;
                return this;
            }

            public Builder(UrlItem urlItem) {
                this.urls = urlItem.urls;
                this.urlExpires = urlItem.urlExpires;
                this.urlExpiredTime = urlItem.urlExpiredTime;
                this.cacheKey = urlItem.cacheKey;
                this.playAuth = urlItem.playAuth;
                this.encodeType = urlItem.encodeType;
            }
        }

        @Nullable
        public String getCacheKey() {
            return this.cacheKey;
        }

        @Nullable
        public String getEncodeType() {
            return this.encodeType;
        }

        @Nullable
        public String getPlayAuth() {
            return this.playAuth;
        }

        @NonNull
        public String getUrl() {
            return this.urls[0];
        }

        public String getUrlExpire() {
            String[] strArr = this.urlExpires;
            if (strArr != null) {
                return strArr[0];
            }
            return null;
        }

        public long getUrlExpiredTime() {
            return this.urlExpiredTime;
        }

        public String[] getUrlExpires() {
            return this.urlExpires;
        }

        public String[] getUrls() {
            return this.urls;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("UrlItem{urls='");
            sb2.append(Arrays.toString(this.urls));
            sb2.append("', urlExpires='");
            sb2.append(this.urlExpires);
            sb2.append("', cacheKey='");
            sb2.append(this.cacheKey);
            sb2.append("', playAuth='");
            sb2.append(this.playAuth);
            sb2.append("', encodeType='");
            return e.i(sb2, this.encodeType, "'}");
        }

        private UrlItem(Builder builder) {
            String[] unused = builder.urls;
            this.urls = builder.urls;
            this.urlExpires = builder.urlExpires;
            this.urlExpiredTime = builder.urlExpiredTime;
            this.cacheKey = builder.cacheKey;
            this.playAuth = builder.playAuth;
            this.encodeType = builder.encodeType;
        }
    }

    @NonNull
    public List<UrlItem> allItems() {
        return Collections.unmodifiableList(this.urlItems);
    }

    @Override // com.ss.ttvideoengine.source.Source
    public int codecStrategy() {
        return this.codecStrategy;
    }

    @Nullable
    public UrlItem findItemByEncodeType(String str) {
        for (UrlItem urlItem : this.urlItems) {
            if (TextUtils.equals(urlItem.encodeType, str)) {
                return urlItem;
            }
        }
        return null;
    }

    @Nullable
    public UrlItem firstItem() {
        if (this.urlItems.isEmpty()) {
            return null;
        }
        return this.urlItems.get(0);
    }

    public boolean isEmpty() {
        return this.urlItems.isEmpty();
    }

    public boolean isSmartUrlEnabled() {
        return this.smartUrlEnabled;
    }

    public boolean isSmartUrlValid() {
        int i7;
        return this.smartUrlEnabled && ((i7 = this.smartUrlVersion) == 2 || i7 == 1);
    }

    public int smartUrlVersion() {
        return this.smartUrlVersion;
    }

    @Override // com.ss.ttvideoengine.source.Source
    public Object tag() {
        return this.tag;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DirectUrlSource{vid='");
        sb2.append(this.vid);
        sb2.append("', urlItems=");
        sb2.append(this.urlItems);
        sb2.append(", codecStrategy=");
        sb2.append(this.codecStrategy);
        sb2.append(", smartUrlEnabled=");
        sb2.append(this.smartUrlEnabled);
        sb2.append(", smartUrlVersion=");
        return e.h(sb2, this.smartUrlVersion, '}');
    }

    @Override // com.ss.ttvideoengine.source.Source
    public Source.Type type() {
        return Source.Type.DIRECT_URL_SOURCE;
    }

    @Override // com.ss.ttvideoengine.source.Source
    @NonNull
    public String vid() {
        return this.vid;
    }

    private DirectUrlSource(Builder builder) {
        ArrayList arrayList = new ArrayList();
        this.urlItems = arrayList;
        this.vid = builder.vid == null ? UUID.randomUUID().toString() : builder.vid;
        arrayList.addAll(builder.items);
        this.codecStrategy = builder.codecStrategy;
        this.smartUrlEnabled = builder.smartUrlEnabled;
        this.smartUrlVersion = builder.smartUrlVersion;
        this.tag = builder.tag;
    }
}
