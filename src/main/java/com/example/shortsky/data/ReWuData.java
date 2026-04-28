package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.example.shortsky.model.CommonBannerModel;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.WDReward;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\fHÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0003Jg\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006("}, d2 = {"Lcom/example/shortsky/data/ReWuData;", "", "yue", "Lcom/example/shortsky/data/Yue;", "qiandaoShuju", "Lcom/example/shortsky/data/QiandaoShuju;", "slideData", "", "Lcom/example/shortsky/model/CommonBannerModel;", "xinrenRenwu", "Lcom/example/shortsky/model/RewardTaskModel;", "meiriRenwu", "", "watchDramaRewardConfig", "Lcom/example/shortsky/model/WDReward;", "<init>", "(Lcom/example/shortsky/data/Yue;Lcom/example/shortsky/data/QiandaoShuju;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getYue", "()Lcom/example/shortsky/data/Yue;", "getQiandaoShuju", "()Lcom/example/shortsky/data/QiandaoShuju;", "getSlideData", "()Ljava/util/List;", "getXinrenRenwu", "getMeiriRenwu", "getWatchDramaRewardConfig", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReWuData {

    @InterfaceC0981b("meiri_renwu")
    private final List<RewardTaskModel> meiriRenwu;

    @InterfaceC0981b("qiandao_shuju")
    private final QiandaoShuju qiandaoShuju;

    @InterfaceC0981b("slide_data")
    private final List<CommonBannerModel> slideData;

    @InterfaceC0981b("watch_drama_reward_config")
    private final List<WDReward> watchDramaRewardConfig;

    @InterfaceC0981b("xinren_renwu")
    private final List<RewardTaskModel> xinrenRenwu;

    @InterfaceC0981b("yue")
    private final Yue yue;

    public ReWuData() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReWuData copy$default(ReWuData reWuData, Yue yue, QiandaoShuju qiandaoShuju, List list, List list2, List list3, List list4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            yue = reWuData.yue;
        }
        if ((i7 & 2) != 0) {
            qiandaoShuju = reWuData.qiandaoShuju;
        }
        QiandaoShuju qiandaoShuju2 = qiandaoShuju;
        if ((i7 & 4) != 0) {
            list = reWuData.slideData;
        }
        List list5 = list;
        if ((i7 & 8) != 0) {
            list2 = reWuData.xinrenRenwu;
        }
        List list6 = list2;
        if ((i7 & 16) != 0) {
            list3 = reWuData.meiriRenwu;
        }
        List list7 = list3;
        if ((i7 & 32) != 0) {
            list4 = reWuData.watchDramaRewardConfig;
        }
        return reWuData.copy(yue, qiandaoShuju2, list5, list6, list7, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Yue getYue() {
        return this.yue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QiandaoShuju getQiandaoShuju() {
        return this.qiandaoShuju;
    }

    public final List<CommonBannerModel> component3() {
        return this.slideData;
    }

    public final List<RewardTaskModel> component4() {
        return this.xinrenRenwu;
    }

    public final List<RewardTaskModel> component5() {
        return this.meiriRenwu;
    }

    public final List<WDReward> component6() {
        return this.watchDramaRewardConfig;
    }

    public final ReWuData copy(Yue yue, QiandaoShuju qiandaoShuju, List<CommonBannerModel> slideData, List<RewardTaskModel> xinrenRenwu, List<RewardTaskModel> meiriRenwu, List<WDReward> watchDramaRewardConfig) {
        Intrinsics.checkNotNullParameter(yue, "yue");
        return new ReWuData(yue, qiandaoShuju, slideData, xinrenRenwu, meiriRenwu, watchDramaRewardConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReWuData)) {
            return false;
        }
        ReWuData reWuData = (ReWuData) other;
        return Intrinsics.areEqual(this.yue, reWuData.yue) && Intrinsics.areEqual(this.qiandaoShuju, reWuData.qiandaoShuju) && Intrinsics.areEqual(this.slideData, reWuData.slideData) && Intrinsics.areEqual(this.xinrenRenwu, reWuData.xinrenRenwu) && Intrinsics.areEqual(this.meiriRenwu, reWuData.meiriRenwu) && Intrinsics.areEqual(this.watchDramaRewardConfig, reWuData.watchDramaRewardConfig);
    }

    public final List<RewardTaskModel> getMeiriRenwu() {
        return this.meiriRenwu;
    }

    public final QiandaoShuju getQiandaoShuju() {
        return this.qiandaoShuju;
    }

    public final List<CommonBannerModel> getSlideData() {
        return this.slideData;
    }

    public final List<WDReward> getWatchDramaRewardConfig() {
        return this.watchDramaRewardConfig;
    }

    public final List<RewardTaskModel> getXinrenRenwu() {
        return this.xinrenRenwu;
    }

    public final Yue getYue() {
        return this.yue;
    }

    public int hashCode() {
        int iHashCode = this.yue.hashCode() * 31;
        QiandaoShuju qiandaoShuju = this.qiandaoShuju;
        int iHashCode2 = (iHashCode + (qiandaoShuju == null ? 0 : qiandaoShuju.hashCode())) * 31;
        List<CommonBannerModel> list = this.slideData;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<RewardTaskModel> list2 = this.xinrenRenwu;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<RewardTaskModel> list3 = this.meiriRenwu;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<WDReward> list4 = this.watchDramaRewardConfig;
        return iHashCode5 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "ReWuData(yue=" + this.yue + ", qiandaoShuju=" + this.qiandaoShuju + ", slideData=" + this.slideData + ", xinrenRenwu=" + this.xinrenRenwu + ", meiriRenwu=" + this.meiriRenwu + ", watchDramaRewardConfig=" + this.watchDramaRewardConfig + ")";
    }

    public ReWuData(Yue yue, QiandaoShuju qiandaoShuju, List<CommonBannerModel> list, List<RewardTaskModel> list2, List<RewardTaskModel> list3, List<WDReward> list4) {
        Intrinsics.checkNotNullParameter(yue, "yue");
        this.yue = yue;
        this.qiandaoShuju = qiandaoShuju;
        this.slideData = list;
        this.xinrenRenwu = list2;
        this.meiriRenwu = list3;
        this.watchDramaRewardConfig = list4;
    }

    public /* synthetic */ ReWuData(Yue yue, QiandaoShuju qiandaoShuju, List list, List list2, List list3, List list4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new Yue(null, null, null, null, null, 31, null) : yue, (i7 & 2) != 0 ? null : qiandaoShuju, (i7 & 4) != 0 ? null : list, (i7 & 8) != 0 ? null : list2, (i7 & 16) != 0 ? null : list3, (i7 & 32) == 0 ? list4 : null);
    }
}
