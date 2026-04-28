package com.kwai.network.framework.adCommon.model;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.kwai.network.a.t7;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class AdTrackInfo extends t7 implements Serializable {
    public static final long serialVersionUID = 7883306767002548978L;
    public int actionType;

    @Nullable
    public List<AdTrackUrl> adTrackUrl;

    @Keep
    public static class AdTrackUrl extends t7 implements Serializable {
        public static final long serialVersionUID = 5058763322929509789L;
        public String url;
        public int urlOpenType;

        @Keep
        public AdTrackUrl() {
        }
    }

    @Keep
    public AdTrackInfo() {
    }
}
