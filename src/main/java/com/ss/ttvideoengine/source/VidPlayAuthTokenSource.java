package com.ss.ttvideoengine.source;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class VidPlayAuthTokenSource implements StrategySource {
    public static final List<String> DEFAULT_SUPPORTED_ENCODE_TYPES = Collections.unmodifiableList(Arrays.asList("h264", "h265", "h266"));
    public static final String TAG = "VidPlayAuthTokenSource";
    private final int codecStrategy;
    private final String encodeType;
    private final String playAuthToken;
    private final Resolution resolution;
    private final List<String> supportedEncodeTypes;
    private final Object tag;
    private final String vid;

    public static class Builder {
        private int codecStrategy;
        private String encodeType;
        private String playAuthToken;
        private Resolution resolution;
        private List<String> supportedEncodeTypes;
        private Object tag;
        private String vid;

        public Builder() {
        }

        public VidPlayAuthTokenSource build() {
            String str;
            if (this.vid == null) {
                throw new NullPointerException("vid is null");
            }
            if (this.playAuthToken == null) {
                throw new NullPointerException("playAuthToken is null");
            }
            if (this.resolution == null) {
                this.resolution = Resolution.Standard;
            }
            List<String> list = this.supportedEncodeTypes;
            if (list == null || (str = this.encodeType) == null || list.contains(str)) {
                List<String> list2 = this.supportedEncodeTypes;
                if (list2 == null || list2.isEmpty()) {
                    this.supportedEncodeTypes = VidPlayAuthTokenSource.DEFAULT_SUPPORTED_ENCODE_TYPES;
                }
                return new VidPlayAuthTokenSource(this);
            }
            throw new IllegalArgumentException("supportedEncodeTypes:" + this.supportedEncodeTypes + " must contains encodeType:" + this.encodeType);
        }

        public Builder setCodecStrategy(int i7) {
            this.codecStrategy = i7;
            return this;
        }

        public Builder setEncodeType(@Nullable String str) {
            this.encodeType = str;
            return this;
        }

        public Builder setPlayAuthToken(@NonNull String str) {
            if (str == null) {
                throw new NullPointerException("playAuthToken is null");
            }
            this.playAuthToken = str;
            return this;
        }

        public Builder setResolution(@Nullable Resolution resolution) {
            this.resolution = resolution;
            return this;
        }

        public Builder setSupportedEncodeTypes(@NonNull List<String> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("supportedEncodeTypes can't be null or empty!");
            }
            this.supportedEncodeTypes = new ArrayList(list);
            return this;
        }

        public Builder setTag(Object obj) {
            this.tag = obj;
            return this;
        }

        public Builder setVid(@NonNull String str) {
            if (str == null) {
                throw new NullPointerException("vid is null");
            }
            this.vid = str;
            return this;
        }

        public Builder(VidPlayAuthTokenSource vidPlayAuthTokenSource) {
            this.vid = vidPlayAuthTokenSource.vid;
            this.playAuthToken = vidPlayAuthTokenSource.playAuthToken;
            this.encodeType = vidPlayAuthTokenSource.encodeType;
            this.resolution = vidPlayAuthTokenSource.resolution;
            this.codecStrategy = vidPlayAuthTokenSource.codecStrategy;
        }
    }

    @Override // com.ss.ttvideoengine.source.Source
    public int codecStrategy() {
        return this.codecStrategy;
    }

    @Nullable
    public String encodeType() {
        return this.encodeType;
    }

    @NonNull
    public String playAuthToken() {
        return this.playAuthToken;
    }

    @NonNull
    public Resolution resolution() {
        return this.resolution;
    }

    public List<String> supportedEncodeTypes() {
        return Collections.unmodifiableList(this.supportedEncodeTypes);
    }

    @Override // com.ss.ttvideoengine.source.Source
    public Object tag() {
        return this.tag;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VidPlayAuthTokenSource{vid='");
        sb2.append(this.vid);
        sb2.append("', playAuthToken='");
        sb2.append(this.playAuthToken);
        sb2.append("', encodeType='");
        sb2.append(this.encodeType);
        sb2.append("', supportedEncodeTypes=");
        sb2.append(this.supportedEncodeTypes);
        sb2.append(", resolution=");
        sb2.append(this.resolution);
        sb2.append(", codecStrategy=");
        return e.h(sb2, this.codecStrategy, '}');
    }

    @Override // com.ss.ttvideoengine.source.Source
    public Source.Type type() {
        return Source.Type.VID_PLAY_AUTH_TOKEN_SOURCE;
    }

    @Override // com.ss.ttvideoengine.source.Source
    @NonNull
    public String vid() {
        return this.vid;
    }

    private VidPlayAuthTokenSource(Builder builder) {
        this.vid = builder.vid;
        this.playAuthToken = builder.playAuthToken;
        this.encodeType = builder.encodeType;
        this.supportedEncodeTypes = builder.supportedEncodeTypes;
        this.resolution = builder.resolution;
        this.codecStrategy = builder.codecStrategy;
        this.tag = builder.tag;
    }
}
