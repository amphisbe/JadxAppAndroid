package com.kwai.network.framework.adCommon.model;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.kwai.network.a.t7;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class KNAdInfo extends t7 implements Serializable {
    public static final long serialVersionUID = -907427957882594816L;

    @Nullable
    public List<AdTrackInfo> adTrackInfo;
    public long campaignId;
    public long creativeId;
    public int knAdType;

    @Nullable
    public KNPackInfo knPackInfo;
    public String price;
    public int sourceType;
    public long unitId;

    @Keep
    public KNAdInfo() {
    }
}
