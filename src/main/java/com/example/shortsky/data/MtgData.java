package com.example.shortsky.data;

import K9.w;
import Z1.a;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.bytedance.vodsetting.Module;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.video.bt.component.e;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.model.Cookie;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/example/shortsky/data/MtgData;", "", Module.ResponseKey.Code, "", "data", "Lcom/example/shortsky/data/MtgData$Data;", "msg", "", "<init>", "(ILcom/example/shortsky/data/MtgData$Data;Ljava/lang/String;)V", "getCode", "()I", "getData", "()Lcom/example/shortsky/data/MtgData$Data;", "getMsg", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Data", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MtgData {

    @InterfaceC0981b(Module.ResponseKey.Code)
    private final int code;

    @InterfaceC0981b("data")
    private final Data data;

    @InterfaceC0981b("msg")
    private final String msg;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/example/shortsky/data/MtgData$Data;", "", "limit", "", "list", "", "Lcom/example/shortsky/data/MtgData$Data$Item8;", "page", "total", "<init>", "(ILjava/util/List;II)V", "getLimit", "()I", "getList", "()Ljava/util/List;", "getPage", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "Item8", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Data {

        @InterfaceC0981b("limit")
        private final int limit;

        @InterfaceC0981b("list")
        private final List<Item8> list;

        @InterfaceC0981b("page")
        private final int page;

        @InterfaceC0981b("total")
        private final int total;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\bE\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bó\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0007HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003Jõ\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010O\u001a\u00020P2\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010R\u001a\u00020\u0007HÖ\u0001J\t\u0010S\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001fR\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0016\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001fR\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0016\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0016\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001fR\u0016\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001fR\u0016\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001f¨\u0006T"}, d2 = {"Lcom/example/shortsky/data/MtgData$Data$Item8;", "", "aliveInStore", "", "appSize", "bundleId", "campaignId", "", "campaignName", "category", "", "createdTs", "currency", "dailyBudget", "description", RewardPlus.ICON, "isCoppa", "maintainBy", "marketType", "minVersion", "openDailyBudget", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "platform", "previewUrl", KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PRODUCTNAME, "promotionType", "rta", NotificationCompat.CATEGORY_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAliveInStore", "()Ljava/lang/String;", "getAppSize", "getBundleId", "getCampaignId", "()I", "getCampaignName", "getCategory", "()Ljava/util/List;", "getCreatedTs", "getCurrency", "getDailyBudget", "getDescription", "getIcon", "getMaintainBy", "getMarketType", "getMinVersion", "getOpenDailyBudget", "getPackageName", "getPlatform", "getPreviewUrl", "getProductName", "getPromotionType", "getRta", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Item8 {

            @InterfaceC0981b("alive_in_store")
            private final String aliveInStore;

            @InterfaceC0981b(CampaignEx.JSON_KEY_APP_SIZE)
            private final String appSize;

            @InterfaceC0981b("bundle_id")
            private final String bundleId;

            @InterfaceC0981b("campaign_id")
            private final int campaignId;

            @InterfaceC0981b("campaign_name")
            private final String campaignName;

            @InterfaceC0981b("category")
            private final List<String> category;

            @InterfaceC0981b("created_ts")
            private final String createdTs;

            @InterfaceC0981b("currency")
            private final String currency;

            @InterfaceC0981b("daily_budget")
            private final int dailyBudget;

            @InterfaceC0981b("description")
            private final String description;

            @InterfaceC0981b(RewardPlus.ICON)
            private final String icon;

            @InterfaceC0981b(Cookie.COPPA_STATUS_KEY)
            private final String isCoppa;

            @InterfaceC0981b("maintain_by")
            private final String maintainBy;

            @InterfaceC0981b("market_type")
            private final String marketType;

            @InterfaceC0981b("min_version")
            private final String minVersion;

            @InterfaceC0981b("open_daily_budget")
            private final String openDailyBudget;

            @InterfaceC0981b(CampaignEx.JSON_KEY_PACKAGE_NAME)
            private final String packageName;

            @InterfaceC0981b("platform")
            private final String platform;

            @InterfaceC0981b("preview_url")
            private final String previewUrl;

            @InterfaceC0981b("product_name")
            private final String productName;

            @InterfaceC0981b("promotion_type")
            private final String promotionType;

            @InterfaceC0981b("rta")
            private final String rta;

            @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
            private final String status;

            public Item8() {
                this(null, null, null, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAliveInStore() {
                return this.aliveInStore;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* JADX INFO: renamed from: component11, reason: from getter */
            public final String getIcon() {
                return this.icon;
            }

            /* JADX INFO: renamed from: component12, reason: from getter */
            public final String getIsCoppa() {
                return this.isCoppa;
            }

            /* JADX INFO: renamed from: component13, reason: from getter */
            public final String getMaintainBy() {
                return this.maintainBy;
            }

            /* JADX INFO: renamed from: component14, reason: from getter */
            public final String getMarketType() {
                return this.marketType;
            }

            /* JADX INFO: renamed from: component15, reason: from getter */
            public final String getMinVersion() {
                return this.minVersion;
            }

            /* JADX INFO: renamed from: component16, reason: from getter */
            public final String getOpenDailyBudget() {
                return this.openDailyBudget;
            }

            /* JADX INFO: renamed from: component17, reason: from getter */
            public final String getPackageName() {
                return this.packageName;
            }

            /* JADX INFO: renamed from: component18, reason: from getter */
            public final String getPlatform() {
                return this.platform;
            }

            /* JADX INFO: renamed from: component19, reason: from getter */
            public final String getPreviewUrl() {
                return this.previewUrl;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAppSize() {
                return this.appSize;
            }

            /* JADX INFO: renamed from: component20, reason: from getter */
            public final String getProductName() {
                return this.productName;
            }

            /* JADX INFO: renamed from: component21, reason: from getter */
            public final String getPromotionType() {
                return this.promotionType;
            }

            /* JADX INFO: renamed from: component22, reason: from getter */
            public final String getRta() {
                return this.rta;
            }

            /* JADX INFO: renamed from: component23, reason: from getter */
            public final String getStatus() {
                return this.status;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getBundleId() {
                return this.bundleId;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getCampaignId() {
                return this.campaignId;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getCampaignName() {
                return this.campaignName;
            }

            public final List<String> component6() {
                return this.category;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getCreatedTs() {
                return this.createdTs;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getCurrency() {
                return this.currency;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final int getDailyBudget() {
                return this.dailyBudget;
            }

            public final Item8 copy(String aliveInStore, String appSize, String bundleId, int campaignId, String campaignName, List<String> category, String createdTs, String currency, int dailyBudget, String description, String icon, String isCoppa, String maintainBy, String marketType, String minVersion, String openDailyBudget, String packageName, String platform, String previewUrl, String productName, String promotionType, String rta, String status) {
                Intrinsics.checkNotNullParameter(aliveInStore, "aliveInStore");
                Intrinsics.checkNotNullParameter(appSize, "appSize");
                Intrinsics.checkNotNullParameter(bundleId, "bundleId");
                Intrinsics.checkNotNullParameter(campaignName, "campaignName");
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(createdTs, "createdTs");
                Intrinsics.checkNotNullParameter(currency, "currency");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(isCoppa, "isCoppa");
                Intrinsics.checkNotNullParameter(maintainBy, "maintainBy");
                Intrinsics.checkNotNullParameter(marketType, "marketType");
                Intrinsics.checkNotNullParameter(minVersion, "minVersion");
                Intrinsics.checkNotNullParameter(openDailyBudget, "openDailyBudget");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(previewUrl, "previewUrl");
                Intrinsics.checkNotNullParameter(productName, "productName");
                Intrinsics.checkNotNullParameter(promotionType, "promotionType");
                Intrinsics.checkNotNullParameter(rta, "rta");
                Intrinsics.checkNotNullParameter(status, "status");
                return new Item8(aliveInStore, appSize, bundleId, campaignId, campaignName, category, createdTs, currency, dailyBudget, description, icon, isCoppa, maintainBy, marketType, minVersion, openDailyBudget, packageName, platform, previewUrl, productName, promotionType, rta, status);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Item8)) {
                    return false;
                }
                Item8 item8 = (Item8) other;
                return Intrinsics.areEqual(this.aliveInStore, item8.aliveInStore) && Intrinsics.areEqual(this.appSize, item8.appSize) && Intrinsics.areEqual(this.bundleId, item8.bundleId) && this.campaignId == item8.campaignId && Intrinsics.areEqual(this.campaignName, item8.campaignName) && Intrinsics.areEqual(this.category, item8.category) && Intrinsics.areEqual(this.createdTs, item8.createdTs) && Intrinsics.areEqual(this.currency, item8.currency) && this.dailyBudget == item8.dailyBudget && Intrinsics.areEqual(this.description, item8.description) && Intrinsics.areEqual(this.icon, item8.icon) && Intrinsics.areEqual(this.isCoppa, item8.isCoppa) && Intrinsics.areEqual(this.maintainBy, item8.maintainBy) && Intrinsics.areEqual(this.marketType, item8.marketType) && Intrinsics.areEqual(this.minVersion, item8.minVersion) && Intrinsics.areEqual(this.openDailyBudget, item8.openDailyBudget) && Intrinsics.areEqual(this.packageName, item8.packageName) && Intrinsics.areEqual(this.platform, item8.platform) && Intrinsics.areEqual(this.previewUrl, item8.previewUrl) && Intrinsics.areEqual(this.productName, item8.productName) && Intrinsics.areEqual(this.promotionType, item8.promotionType) && Intrinsics.areEqual(this.rta, item8.rta) && Intrinsics.areEqual(this.status, item8.status);
            }

            public final String getAliveInStore() {
                return this.aliveInStore;
            }

            public final String getAppSize() {
                return this.appSize;
            }

            public final String getBundleId() {
                return this.bundleId;
            }

            public final int getCampaignId() {
                return this.campaignId;
            }

            public final String getCampaignName() {
                return this.campaignName;
            }

            public final List<String> getCategory() {
                return this.category;
            }

            public final String getCreatedTs() {
                return this.createdTs;
            }

            public final String getCurrency() {
                return this.currency;
            }

            public final int getDailyBudget() {
                return this.dailyBudget;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getIcon() {
                return this.icon;
            }

            public final String getMaintainBy() {
                return this.maintainBy;
            }

            public final String getMarketType() {
                return this.marketType;
            }

            public final String getMinVersion() {
                return this.minVersion;
            }

            public final String getOpenDailyBudget() {
                return this.openDailyBudget;
            }

            public final String getPackageName() {
                return this.packageName;
            }

            public final String getPlatform() {
                return this.platform;
            }

            public final String getPreviewUrl() {
                return this.previewUrl;
            }

            public final String getProductName() {
                return this.productName;
            }

            public final String getPromotionType() {
                return this.promotionType;
            }

            public final String getRta() {
                return this.rta;
            }

            public final String getStatus() {
                return this.status;
            }

            public int hashCode() {
                return this.status.hashCode() + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(e.a(this.dailyBudget, AbstractC3879d.f(AbstractC3879d.f(AbstractC4549a.d(this.category, AbstractC3879d.f(e.a(this.campaignId, AbstractC3879d.f(AbstractC3879d.f(this.aliveInStore.hashCode() * 31, 31, this.appSize), 31, this.bundleId), 31), 31, this.campaignName), 31), 31, this.createdTs), 31, this.currency), 31), 31, this.description), 31, this.icon), 31, this.isCoppa), 31, this.maintainBy), 31, this.marketType), 31, this.minVersion), 31, this.openDailyBudget), 31, this.packageName), 31, this.platform), 31, this.previewUrl), 31, this.productName), 31, this.promotionType), 31, this.rta);
            }

            public final String isCoppa() {
                return this.isCoppa;
            }

            public String toString() {
                String str = this.aliveInStore;
                String str2 = this.appSize;
                String str3 = this.bundleId;
                int i7 = this.campaignId;
                String str4 = this.campaignName;
                List<String> list = this.category;
                String str5 = this.createdTs;
                String str6 = this.currency;
                int i9 = this.dailyBudget;
                String str7 = this.description;
                String str8 = this.icon;
                String str9 = this.isCoppa;
                String str10 = this.maintainBy;
                String str11 = this.marketType;
                String str12 = this.minVersion;
                String str13 = this.openDailyBudget;
                String str14 = this.packageName;
                String str15 = this.platform;
                String str16 = this.previewUrl;
                String str17 = this.productName;
                String str18 = this.promotionType;
                String str19 = this.rta;
                String str20 = this.status;
                StringBuilder sbQ = a.q("Item8(aliveInStore=", str, ", appSize=", str2, ", bundleId=");
                AbstractC3879d.u(i7, str3, ", campaignId=", ", campaignName=", sbQ);
                sbQ.append(str4);
                sbQ.append(", category=");
                sbQ.append(list);
                sbQ.append(", createdTs=");
                AbstractC3879d.w(sbQ, str5, ", currency=", str6, ", dailyBudget=");
                AbstractC4653o.c(i9, ", description=", str7, ", icon=", sbQ);
                AbstractC3879d.w(sbQ, str8, ", isCoppa=", str9, ", maintainBy=");
                AbstractC3879d.w(sbQ, str10, ", marketType=", str11, ", minVersion=");
                AbstractC3879d.w(sbQ, str12, ", openDailyBudget=", str13, ", packageName=");
                AbstractC3879d.w(sbQ, str14, ", platform=", str15, ", previewUrl=");
                AbstractC3879d.w(sbQ, str16, ", productName=", str17, ", promotionType=");
                AbstractC3879d.w(sbQ, str18, ", rta=", str19, ", status=");
                return e.i(sbQ, str20, ")");
            }

            public Item8(String aliveInStore, String appSize, String bundleId, int i7, String campaignName, List<String> category, String createdTs, String currency, int i9, String description, String icon, String isCoppa, String maintainBy, String marketType, String minVersion, String openDailyBudget, String packageName, String platform, String previewUrl, String productName, String promotionType, String rta, String status) {
                Intrinsics.checkNotNullParameter(aliveInStore, "aliveInStore");
                Intrinsics.checkNotNullParameter(appSize, "appSize");
                Intrinsics.checkNotNullParameter(bundleId, "bundleId");
                Intrinsics.checkNotNullParameter(campaignName, "campaignName");
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(createdTs, "createdTs");
                Intrinsics.checkNotNullParameter(currency, "currency");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(isCoppa, "isCoppa");
                Intrinsics.checkNotNullParameter(maintainBy, "maintainBy");
                Intrinsics.checkNotNullParameter(marketType, "marketType");
                Intrinsics.checkNotNullParameter(minVersion, "minVersion");
                Intrinsics.checkNotNullParameter(openDailyBudget, "openDailyBudget");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(previewUrl, "previewUrl");
                Intrinsics.checkNotNullParameter(productName, "productName");
                Intrinsics.checkNotNullParameter(promotionType, "promotionType");
                Intrinsics.checkNotNullParameter(rta, "rta");
                Intrinsics.checkNotNullParameter(status, "status");
                this.aliveInStore = aliveInStore;
                this.appSize = appSize;
                this.bundleId = bundleId;
                this.campaignId = i7;
                this.campaignName = campaignName;
                this.category = category;
                this.createdTs = createdTs;
                this.currency = currency;
                this.dailyBudget = i9;
                this.description = description;
                this.icon = icon;
                this.isCoppa = isCoppa;
                this.maintainBy = maintainBy;
                this.marketType = marketType;
                this.minVersion = minVersion;
                this.openDailyBudget = openDailyBudget;
                this.packageName = packageName;
                this.platform = platform;
                this.previewUrl = previewUrl;
                this.productName = productName;
                this.promotionType = promotionType;
                this.rta = rta;
                this.status = status;
            }

            public /* synthetic */ Item8(String str, String str2, String str3, int i7, String str4, List list, String str5, String str6, int i9, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? 0 : i7, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? w.f4882a : list, (i10 & 64) != 0 ? "" : str5, (i10 & 128) != 0 ? "" : str6, (i10 & 256) == 0 ? i9 : 0, (i10 & 512) != 0 ? "" : str7, (i10 & 1024) != 0 ? "" : str8, (i10 & 2048) != 0 ? "" : str9, (i10 & 4096) != 0 ? "" : str10, (i10 & 8192) != 0 ? "" : str11, (i10 & 16384) != 0 ? "" : str12, (i10 & 32768) != 0 ? "" : str13, (i10 & 65536) != 0 ? "" : str14, (i10 & 131072) != 0 ? "" : str15, (i10 & 262144) != 0 ? "" : str16, (i10 & 524288) != 0 ? "" : str17, (i10 & 1048576) != 0 ? "" : str18, (i10 & 2097152) != 0 ? "" : str19, (i10 & 4194304) != 0 ? "" : str20);
            }
        }

        public Data() {
            this(0, null, 0, 0, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data data, int i7, List list, int i9, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i7 = data.limit;
            }
            if ((i11 & 2) != 0) {
                list = data.list;
            }
            if ((i11 & 4) != 0) {
                i9 = data.page;
            }
            if ((i11 & 8) != 0) {
                i10 = data.total;
            }
            return data.copy(i7, list, i9, i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLimit() {
            return this.limit;
        }

        public final List<Item8> component2() {
            return this.list;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getPage() {
            return this.page;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        public final Data copy(int limit, List<Item8> list, int page, int total) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new Data(limit, list, page, total);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return this.limit == data.limit && Intrinsics.areEqual(this.list, data.list) && this.page == data.page && this.total == data.total;
        }

        public final int getLimit() {
            return this.limit;
        }

        public final List<Item8> getList() {
            return this.list;
        }

        public final int getPage() {
            return this.page;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return Integer.hashCode(this.total) + e.a(this.page, AbstractC4549a.d(this.list, Integer.hashCode(this.limit) * 31, 31), 31);
        }

        public String toString() {
            return "Data(limit=" + this.limit + ", list=" + this.list + ", page=" + this.page + ", total=" + this.total + ")";
        }

        public Data(int i7, List<Item8> list, int i9, int i10) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.limit = i7;
            this.list = list;
            this.page = i9;
            this.total = i10;
        }

        public /* synthetic */ Data(int i7, List list, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? w.f4882a : list, (i11 & 4) != 0 ? 0 : i9, (i11 & 8) != 0 ? 0 : i10);
        }
    }

    public MtgData() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ MtgData copy$default(MtgData mtgData, int i7, Data data, String str, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = mtgData.code;
        }
        if ((i9 & 2) != 0) {
            data = mtgData.data;
        }
        if ((i9 & 4) != 0) {
            str = mtgData.msg;
        }
        return mtgData.copy(i7, data, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    public final MtgData copy(int code, Data data, String msg) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new MtgData(code, data, msg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MtgData)) {
            return false;
        }
        MtgData mtgData = (MtgData) other;
        return this.code == mtgData.code && Intrinsics.areEqual(this.data, mtgData.data) && Intrinsics.areEqual(this.msg, mtgData.msg);
    }

    public final int getCode() {
        return this.code;
    }

    public final Data getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        return this.msg.hashCode() + ((this.data.hashCode() + (Integer.hashCode(this.code) * 31)) * 31);
    }

    public String toString() {
        int i7 = this.code;
        Data data = this.data;
        String str = this.msg;
        StringBuilder sb2 = new StringBuilder("MtgData(code=");
        sb2.append(i7);
        sb2.append(", data=");
        sb2.append(data);
        sb2.append(", msg=");
        return e.i(sb2, str, ")");
    }

    public MtgData(int i7, Data data, String msg) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = i7;
        this.data = data;
        this.msg = msg;
    }

    public /* synthetic */ MtgData(int i7, Data data, String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? new Data(0, null, 0, 0, 15, null) : data, (i9 & 4) != 0 ? "" : str);
    }
}
