package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.example.shortsky.model.VideoModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001tBï\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0006\u0010U\u001a\u00020VJ\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0007HÆ\u0003J\t\u0010[\u001a\u00020\u0007HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0007HÆ\u0003J\t\u0010^\u001a\u00020\u0007HÆ\u0003J\t\u0010_\u001a\u00020\rHÆ\u0003J\t\u0010`\u001a\u00020\u0007HÆ\u0003J\t\u0010a\u001a\u00020\rHÆ\u0003J\t\u0010b\u001a\u00020\u0007HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\rHÆ\u0003J\t\u0010f\u001a\u00020\u0007HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u001dHÆ\u0003Jñ\u0001\u0010n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u001dHÆ\u0001J\u0013\u0010o\u001a\u00020p2\b\u0010q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010r\u001a\u00020\u0003HÖ\u0001J\t\u0010s\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R\u001e\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R\u001e\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010)\"\u0004\b3\u0010+R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010)\"\u0004\b9\u0010+R\u001e\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00105\"\u0004\b;\u00107R\u001e\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010)\"\u0004\b=\u0010+R\u001e\u0010\u0011\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010!\"\u0004\b?\u0010#R\u001e\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010!\"\u0004\bA\u0010#R\u001e\u0010\u0013\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00105\"\u0004\bC\u00107R\u001e\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010)\"\u0004\bE\u0010+R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u001e\u0010\u0017\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010!\"\u0004\bI\u0010#R\u001e\u0010\u0018\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010#R\u001e\u0010\u0019\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010!\"\u0004\bM\u0010#R\u001e\u0010\u001a\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010!\"\u0004\bN\u0010#R\u001e\u0010\u001b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010!\"\u0004\bP\u0010#R\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T¨\u0006u"}, d2 = {"Lcom/example/shortsky/data/DramaDetailData;", "", "adNum", "", "adRemain", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "day7Count", "", CampaignEx.JSON_KEY_DESC, "episode", "factory", RewardPlus.ICON, "id", "", "name", "outId", "totalCount", "unlock", "collect", "collectNum", "popType", "ziXunInfo", "Lcom/example/shortsky/data/ZiXunInfo;", "coin", "todayAdUnlockNum", "todayAdUnlockedNum", "isVip", "dramaPlayReward", "shareObj", "Lcom/example/shortsky/data/DramaDetailData$ShareData;", "<init>", "(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;IIJLjava/lang/String;Lcom/example/shortsky/data/ZiXunInfo;IIIIILcom/example/shortsky/data/DramaDetailData$ShareData;)V", "getAdNum", "()I", "setAdNum", "(I)V", "getAdRemain", "setAdRemain", "getComplete", "setComplete", "getDay7Count", "()Ljava/lang/String;", "setDay7Count", "(Ljava/lang/String;)V", "getDesc", "setDesc", "getEpisode", "setEpisode", "getFactory", "setFactory", "getIcon", "setIcon", "getId", "()J", "setId", "(J)V", "getName", "setName", "getOutId", "setOutId", "getTotalCount", "setTotalCount", "getUnlock", "setUnlock", "getCollect", "setCollect", "getCollectNum", "setCollectNum", "getPopType", "setPopType", "getZiXunInfo", "()Lcom/example/shortsky/data/ZiXunInfo;", "getCoin", "setCoin", "getTodayAdUnlockNum", "setTodayAdUnlockNum", "getTodayAdUnlockedNum", "setTodayAdUnlockedNum", "setVip", "getDramaPlayReward", "setDramaPlayReward", "getShareObj", "()Lcom/example/shortsky/data/DramaDetailData$ShareData;", "setShareObj", "(Lcom/example/shortsky/data/DramaDetailData$ShareData;)V", "toVideoModel", "Lcom/example/shortsky/model/VideoModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "", "other", "hashCode", "toString", "ShareData", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DramaDetailData {

    @InterfaceC0981b("adNum")
    private int adNum;

    @InterfaceC0981b("adRemain")
    private int adRemain;

    @InterfaceC0981b("coin")
    private int coin;

    @InterfaceC0981b("collect")
    private int collect;

    @InterfaceC0981b("collectNum")
    private long collectNum;

    @InterfaceC0981b(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)
    private int complete;

    @InterfaceC0981b("day7Count")
    private String day7Count;

    @InterfaceC0981b(CampaignEx.JSON_KEY_DESC)
    private String desc;

    @InterfaceC0981b("drama_play_reward")
    private int dramaPlayReward;

    @InterfaceC0981b("episode")
    private int episode;

    @InterfaceC0981b("factory")
    private String factory;

    @InterfaceC0981b(RewardPlus.ICON)
    private String icon;

    @InterfaceC0981b("id")
    private long id;

    @InterfaceC0981b("isVip")
    private int isVip;

    @InterfaceC0981b("name")
    private String name;

    @InterfaceC0981b("outId")
    private long outId;

    @InterfaceC0981b("pop_type")
    private String popType;

    @InterfaceC0981b("share_obj")
    private ShareData shareObj;

    @InterfaceC0981b("todayAdUnlockNum")
    private int todayAdUnlockNum;

    @InterfaceC0981b("todayAdUnlockedNum")
    private int todayAdUnlockedNum;

    @InterfaceC0981b("totalCount")
    private String totalCount;

    @InterfaceC0981b("unlock")
    private int unlock;

    @InterfaceC0981b("zixun_obj")
    private final ZiXunInfo ziXunInfo;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/example/shortsky/data/DramaDetailData$ShareData;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShareData {

        @InterfaceC0981b("url")
        private String url;

        public ShareData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ShareData copy$default(ShareData shareData, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = shareData.url;
            }
            return shareData.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final ShareData copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new ShareData(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShareData) && Intrinsics.areEqual(this.url, ((ShareData) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public final void setUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.url = str;
        }

        public String toString() {
            return AbstractC4549a.g("ShareData(url=", this.url, ")");
        }

        public ShareData(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public /* synthetic */ ShareData(String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? "" : str);
        }
    }

    public DramaDetailData() {
        this(0, 0, 0, null, null, 0, null, null, 0L, null, 0L, null, 0, 0, 0L, null, null, 0, 0, 0, 0, 0, null, 8388607, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAdNum() {
        return this.adNum;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getOutId() {
        return this.outId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTotalCount() {
        return this.totalCount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getUnlock() {
        return this.unlock;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getCollect() {
        return this.collect;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final long getCollectNum() {
        return this.collectNum;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPopType() {
        return this.popType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ZiXunInfo getZiXunInfo() {
        return this.ziXunInfo;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getCoin() {
        return this.coin;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getTodayAdUnlockNum() {
        return this.todayAdUnlockNum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAdRemain() {
        return this.adRemain;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getTodayAdUnlockedNum() {
        return this.todayAdUnlockedNum;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getIsVip() {
        return this.isVip;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getDramaPlayReward() {
        return this.dramaPlayReward;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final ShareData getShareObj() {
        return this.shareObj;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getComplete() {
        return this.complete;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDay7Count() {
        return this.day7Count;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getEpisode() {
        return this.episode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFactory() {
        return this.factory;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final DramaDetailData copy(int adNum, int adRemain, int complete, String day7Count, String desc, int episode, String factory, String icon, long id, String name, long outId, String totalCount, int unlock, int collect, long collectNum, String popType, ZiXunInfo ziXunInfo, int coin, int todayAdUnlockNum, int todayAdUnlockedNum, int isVip, int dramaPlayReward, ShareData shareObj) {
        Intrinsics.checkNotNullParameter(day7Count, "day7Count");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(totalCount, "totalCount");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(shareObj, "shareObj");
        return new DramaDetailData(adNum, adRemain, complete, day7Count, desc, episode, factory, icon, id, name, outId, totalCount, unlock, collect, collectNum, popType, ziXunInfo, coin, todayAdUnlockNum, todayAdUnlockedNum, isVip, dramaPlayReward, shareObj);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DramaDetailData)) {
            return false;
        }
        DramaDetailData dramaDetailData = (DramaDetailData) other;
        return this.adNum == dramaDetailData.adNum && this.adRemain == dramaDetailData.adRemain && this.complete == dramaDetailData.complete && Intrinsics.areEqual(this.day7Count, dramaDetailData.day7Count) && Intrinsics.areEqual(this.desc, dramaDetailData.desc) && this.episode == dramaDetailData.episode && Intrinsics.areEqual(this.factory, dramaDetailData.factory) && Intrinsics.areEqual(this.icon, dramaDetailData.icon) && this.id == dramaDetailData.id && Intrinsics.areEqual(this.name, dramaDetailData.name) && this.outId == dramaDetailData.outId && Intrinsics.areEqual(this.totalCount, dramaDetailData.totalCount) && this.unlock == dramaDetailData.unlock && this.collect == dramaDetailData.collect && this.collectNum == dramaDetailData.collectNum && Intrinsics.areEqual(this.popType, dramaDetailData.popType) && Intrinsics.areEqual(this.ziXunInfo, dramaDetailData.ziXunInfo) && this.coin == dramaDetailData.coin && this.todayAdUnlockNum == dramaDetailData.todayAdUnlockNum && this.todayAdUnlockedNum == dramaDetailData.todayAdUnlockedNum && this.isVip == dramaDetailData.isVip && this.dramaPlayReward == dramaDetailData.dramaPlayReward && Intrinsics.areEqual(this.shareObj, dramaDetailData.shareObj);
    }

    public final int getAdNum() {
        return this.adNum;
    }

    public final int getAdRemain() {
        return this.adRemain;
    }

    public final int getCoin() {
        return this.coin;
    }

    public final int getCollect() {
        return this.collect;
    }

    public final long getCollectNum() {
        return this.collectNum;
    }

    public final int getComplete() {
        return this.complete;
    }

    public final String getDay7Count() {
        return this.day7Count;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getDramaPlayReward() {
        return this.dramaPlayReward;
    }

    public final int getEpisode() {
        return this.episode;
    }

    public final String getFactory() {
        return this.factory;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final long getOutId() {
        return this.outId;
    }

    public final String getPopType() {
        return this.popType;
    }

    public final ShareData getShareObj() {
        return this.shareObj;
    }

    public final int getTodayAdUnlockNum() {
        return this.todayAdUnlockNum;
    }

    public final int getTodayAdUnlockedNum() {
        return this.todayAdUnlockedNum;
    }

    public final String getTotalCount() {
        return this.totalCount;
    }

    public final int getUnlock() {
        return this.unlock;
    }

    public final ZiXunInfo getZiXunInfo() {
        return this.ziXunInfo;
    }

    public int hashCode() {
        int iF = AbstractC3879d.f(AbstractC4549a.c(this.collectNum, e.a(this.collect, e.a(this.unlock, AbstractC3879d.f(AbstractC4549a.c(this.outId, AbstractC3879d.f(AbstractC4549a.c(this.id, AbstractC3879d.f(AbstractC3879d.f(e.a(this.episode, AbstractC3879d.f(AbstractC3879d.f(e.a(this.complete, e.a(this.adRemain, Integer.hashCode(this.adNum) * 31, 31), 31), 31, this.day7Count), 31, this.desc), 31), 31, this.factory), 31, this.icon), 31), 31, this.name), 31), 31, this.totalCount), 31), 31), 31), 31, this.popType);
        ZiXunInfo ziXunInfo = this.ziXunInfo;
        return this.shareObj.hashCode() + e.a(this.dramaPlayReward, e.a(this.isVip, e.a(this.todayAdUnlockedNum, e.a(this.todayAdUnlockNum, e.a(this.coin, (iF + (ziXunInfo == null ? 0 : ziXunInfo.hashCode())) * 31, 31), 31), 31), 31), 31);
    }

    public final int isVip() {
        return this.isVip;
    }

    public final void setAdNum(int i7) {
        this.adNum = i7;
    }

    public final void setAdRemain(int i7) {
        this.adRemain = i7;
    }

    public final void setCoin(int i7) {
        this.coin = i7;
    }

    public final void setCollect(int i7) {
        this.collect = i7;
    }

    public final void setCollectNum(long j) {
        this.collectNum = j;
    }

    public final void setComplete(int i7) {
        this.complete = i7;
    }

    public final void setDay7Count(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.day7Count = str;
    }

    public final void setDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.desc = str;
    }

    public final void setDramaPlayReward(int i7) {
        this.dramaPlayReward = i7;
    }

    public final void setEpisode(int i7) {
        this.episode = i7;
    }

    public final void setFactory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.factory = str;
    }

    public final void setIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.icon = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setOutId(long j) {
        this.outId = j;
    }

    public final void setPopType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.popType = str;
    }

    public final void setShareObj(ShareData shareData) {
        Intrinsics.checkNotNullParameter(shareData, "<set-?>");
        this.shareObj = shareData;
    }

    public final void setTodayAdUnlockNum(int i7) {
        this.todayAdUnlockNum = i7;
    }

    public final void setTodayAdUnlockedNum(int i7) {
        this.todayAdUnlockedNum = i7;
    }

    public final void setTotalCount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.totalCount = str;
    }

    public final void setUnlock(int i7) {
        this.unlock = i7;
    }

    public final void setVip(int i7) {
        this.isVip = i7;
    }

    public String toString() {
        int i7 = this.adNum;
        int i9 = this.adRemain;
        int i10 = this.complete;
        String str = this.day7Count;
        String str2 = this.desc;
        int i11 = this.episode;
        String str3 = this.factory;
        String str4 = this.icon;
        long j = this.id;
        String str5 = this.name;
        long j9 = this.outId;
        String str6 = this.totalCount;
        int i12 = this.unlock;
        int i13 = this.collect;
        long j10 = this.collectNum;
        String str7 = this.popType;
        ZiXunInfo ziXunInfo = this.ziXunInfo;
        int i14 = this.coin;
        int i15 = this.todayAdUnlockNum;
        int i16 = this.todayAdUnlockedNum;
        int i17 = this.isVip;
        int i18 = this.dramaPlayReward;
        ShareData shareData = this.shareObj;
        StringBuilder sbS = AbstractC3879d.s("DramaDetailData(adNum=", i7, ", adRemain=", i9, ", complete=");
        AbstractC4653o.c(i10, ", day7Count=", str, ", desc=", sbS);
        AbstractC3879d.u(i11, str2, ", episode=", ", factory=", sbS);
        AbstractC3879d.w(sbS, str3, ", icon=", str4, ", id=");
        sbS.append(j);
        sbS.append(", name=");
        sbS.append(str5);
        AbstractC4549a.p(sbS, ", outId=", j9, ", totalCount=");
        AbstractC3879d.u(i12, str6, ", unlock=", ", collect=", sbS);
        sbS.append(i13);
        sbS.append(", collectNum=");
        sbS.append(j10);
        sbS.append(", popType=");
        sbS.append(str7);
        sbS.append(", ziXunInfo=");
        sbS.append(ziXunInfo);
        sbS.append(", coin=");
        sbS.append(i14);
        sbS.append(", todayAdUnlockNum=");
        sbS.append(i15);
        sbS.append(", todayAdUnlockedNum=");
        sbS.append(i16);
        sbS.append(", isVip=");
        sbS.append(i17);
        sbS.append(", dramaPlayReward=");
        sbS.append(i18);
        sbS.append(", shareObj=");
        sbS.append(shareData);
        sbS.append(")");
        return sbS.toString();
    }

    public final VideoModel toVideoModel() {
        boolean z3;
        boolean z7;
        long j = this.id;
        long j9 = this.outId;
        String str = this.name;
        String str2 = this.icon;
        String str3 = this.desc;
        int i7 = this.episode;
        boolean z10 = this.complete == 1;
        int i9 = this.unlock;
        boolean zAreEqual = Intrinsics.areEqual(this.popType, "info");
        int i10 = this.adNum;
        int i11 = this.adRemain;
        if (this.collect == 1) {
            z7 = true;
            z3 = z10;
        } else {
            z3 = z10;
            z7 = false;
        }
        return new VideoModel(j, j9, str, str2, str3, i7, z3, i9, zAreEqual ? 1 : 0, i10, i11, z7, this.collectNum, this.ziXunInfo, this.coin, this.todayAdUnlockNum, this.todayAdUnlockedNum, this.isVip == 1, !Intrinsics.areEqual(this.factory, "pangle"), this.factory, this.shareObj.getUrl());
    }

    public DramaDetailData(int i7, int i9, int i10, String day7Count, String desc, int i11, String factory, String icon, long j, String name, long j9, String totalCount, int i12, int i13, long j10, String popType, ZiXunInfo ziXunInfo, int i14, int i15, int i16, int i17, int i18, ShareData shareObj) {
        Intrinsics.checkNotNullParameter(day7Count, "day7Count");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(totalCount, "totalCount");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(shareObj, "shareObj");
        this.adNum = i7;
        this.adRemain = i9;
        this.complete = i10;
        this.day7Count = day7Count;
        this.desc = desc;
        this.episode = i11;
        this.factory = factory;
        this.icon = icon;
        this.id = j;
        this.name = name;
        this.outId = j9;
        this.totalCount = totalCount;
        this.unlock = i12;
        this.collect = i13;
        this.collectNum = j10;
        this.popType = popType;
        this.ziXunInfo = ziXunInfo;
        this.coin = i14;
        this.todayAdUnlockNum = i15;
        this.todayAdUnlockedNum = i16;
        this.isVip = i17;
        this.dramaPlayReward = i18;
        this.shareObj = shareObj;
    }

    public /* synthetic */ DramaDetailData(int i7, int i9, int i10, String str, String str2, int i11, String str3, String str4, long j, String str5, long j9, String str6, int i12, int i13, long j10, String str7, ZiXunInfo ziXunInfo, int i14, int i15, int i16, int i17, int i18, ShareData shareData, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        int i20;
        ShareData shareData2;
        int i21 = (i19 & 1) != 0 ? 0 : i7;
        int i22 = (i19 & 2) != 0 ? 0 : i9;
        int i23 = (i19 & 4) != 0 ? 0 : i10;
        String str8 = (i19 & 8) != 0 ? "" : str;
        String str9 = (i19 & 16) != 0 ? "" : str2;
        int i24 = (i19 & 32) != 0 ? 0 : i11;
        String str10 = (i19 & 64) != 0 ? "" : str3;
        String str11 = (i19 & 128) != 0 ? "" : str4;
        long j11 = (i19 & 256) != 0 ? 0L : j;
        String str12 = (i19 & 512) != 0 ? "" : str5;
        long j12 = (i19 & 1024) != 0 ? 0L : j9;
        String str13 = (i19 & 2048) == 0 ? str6 : "";
        int i25 = (i19 & 4096) != 0 ? 0 : i12;
        int i26 = (i19 & 8192) != 0 ? 0 : i13;
        long j13 = (i19 & 16384) != 0 ? 0L : j10;
        String str14 = (32768 & i19) != 0 ? "double" : str7;
        String str15 = null;
        byte b8 = 0;
        ZiXunInfo ziXunInfo2 = (i19 & 65536) != 0 ? null : ziXunInfo;
        int i27 = (i19 & 131072) != 0 ? 0 : i14;
        int i28 = (i19 & 262144) != 0 ? 0 : i15;
        int i29 = (i19 & 524288) != 0 ? 0 : i16;
        int i30 = (i19 & 1048576) != 0 ? 0 : i17;
        int i31 = (i19 & 2097152) != 0 ? 0 : i18;
        if ((i19 & 4194304) != 0) {
            i20 = i26;
            shareData2 = new ShareData(str15, 1, b8 == true ? 1 : 0);
        } else {
            i20 = i26;
            shareData2 = shareData;
        }
        this(i21, i22, i23, str8, str9, i24, str10, str11, j11, str12, j12, str13, i25, i20, j13, str14, ziXunInfo2, i27, i28, i29, i30, i31, shareData2);
    }
}
