package com.example.shortsky.data;

import K9.w;
import b7.InterfaceC0981b;
import com.example.shortsky.common.language.e;
import com.example.shortsky.model.VipItemModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/example/shortsky/data/SubscriberVipData;", "", "dataList", "", "Lcom/example/shortsky/data/SubscriberVipData$VipData;", "manual", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "getManual", "()Ljava/lang/String;", "setManual", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "VipData", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SubscriberVipData {

    @InterfaceC0981b("dataList")
    private List<VipData> dataList;

    @InterfaceC0981b("manual")
    private String manual;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u0006H\u0002J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003JE\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006+"}, d2 = {"Lcom/example/shortsky/data/SubscriberVipData$VipData;", "", "id", "", "day", CampaignEx.JSON_KEY_TITLE, "", "brief", InAppPurchaseMetaData.KEY_PRODUCT_ID, "superValue", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()I", "setId", "(I)V", "getDay", "setDay", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getBrief", "setBrief", "getProductId", "setProductId", "getSuperValue", "setSuperValue", "toVipItemModel", "Lcom/example/shortsky/model/VipItemModel;", "getDayToType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class VipData {

        @InterfaceC0981b("brief")
        private String brief;

        @InterfaceC0981b("day")
        private int day;

        @InterfaceC0981b("id")
        private int id;

        @InterfaceC0981b(InAppPurchaseMetaData.KEY_PRODUCT_ID)
        private String productId;

        @InterfaceC0981b("superValue")
        private int superValue;

        @InterfaceC0981b(CampaignEx.JSON_KEY_TITLE)
        private String title;

        public VipData() {
            this(0, 0, null, null, null, 0, 63, null);
        }

        public static /* synthetic */ VipData copy$default(VipData vipData, int i7, int i9, String str, String str2, String str3, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i7 = vipData.id;
            }
            if ((i11 & 2) != 0) {
                i9 = vipData.day;
            }
            int i12 = i9;
            if ((i11 & 4) != 0) {
                str = vipData.title;
            }
            String str4 = str;
            if ((i11 & 8) != 0) {
                str2 = vipData.brief;
            }
            String str5 = str2;
            if ((i11 & 16) != 0) {
                str3 = vipData.productId;
            }
            String str6 = str3;
            if ((i11 & 32) != 0) {
                i10 = vipData.superValue;
            }
            return vipData.copy(i7, i12, str4, str5, str6, i10);
        }

        private final String getDayToType() {
            int i7 = this.day;
            return i7 != 7 ? i7 != 30 ? i7 != 90 ? i7 != 365 ? "" : e.a("year") : e.a("season") : e.a("month") : e.a("week");
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBrief() {
            return this.brief;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getSuperValue() {
            return this.superValue;
        }

        public final VipData copy(int id, int day, String title, String brief, String productId, int superValue) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(brief, "brief");
            Intrinsics.checkNotNullParameter(productId, "productId");
            return new VipData(id, day, title, brief, productId, superValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VipData)) {
                return false;
            }
            VipData vipData = (VipData) other;
            return this.id == vipData.id && this.day == vipData.day && Intrinsics.areEqual(this.title, vipData.title) && Intrinsics.areEqual(this.brief, vipData.brief) && Intrinsics.areEqual(this.productId, vipData.productId) && this.superValue == vipData.superValue;
        }

        public final String getBrief() {
            return this.brief;
        }

        public final int getDay() {
            return this.day;
        }

        public final int getId() {
            return this.id;
        }

        public final String getProductId() {
            return this.productId;
        }

        public final int getSuperValue() {
            return this.superValue;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return Integer.hashCode(this.superValue) + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(com.mbridge.msdk.video.bt.component.e.a(this.day, Integer.hashCode(this.id) * 31, 31), 31, this.title), 31, this.brief), 31, this.productId);
        }

        public final void setBrief(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.brief = str;
        }

        public final void setDay(int i7) {
            this.day = i7;
        }

        public final void setId(int i7) {
            this.id = i7;
        }

        public final void setProductId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.productId = str;
        }

        public final void setSuperValue(int i7) {
            this.superValue = i7;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }

        public String toString() {
            int i7 = this.id;
            int i9 = this.day;
            String str = this.title;
            String str2 = this.brief;
            String str3 = this.productId;
            int i10 = this.superValue;
            StringBuilder sbS = AbstractC3879d.s("VipData(id=", i7, ", day=", i9, ", title=");
            AbstractC3879d.w(sbS, str, ", brief=", str2, ", productId=");
            sbS.append(str3);
            sbS.append(", superValue=");
            sbS.append(i10);
            sbS.append(")");
            return sbS.toString();
        }

        public final VipItemModel toVipItemModel() {
            return new VipItemModel(this.id, this.productId, this.title, this.brief, null, this.superValue > 0 ? e.a("vip_subscript") : "", getDayToType(), 16, null);
        }

        public VipData(int i7, int i9, String title, String brief, String productId, int i10) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(brief, "brief");
            Intrinsics.checkNotNullParameter(productId, "productId");
            this.id = i7;
            this.day = i9;
            this.title = title;
            this.brief = brief;
            this.productId = productId;
            this.superValue = i10;
        }

        public /* synthetic */ VipData(int i7, int i9, String str, String str2, String str3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? 0 : i9, (i11 & 4) != 0 ? "" : str, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? 0 : i10);
        }
    }

    public SubscriberVipData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriberVipData copy$default(SubscriberVipData subscriberVipData, List list, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = subscriberVipData.dataList;
        }
        if ((i7 & 2) != 0) {
            str = subscriberVipData.manual;
        }
        return subscriberVipData.copy(list, str);
    }

    public final List<VipData> component1() {
        return this.dataList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getManual() {
        return this.manual;
    }

    public final SubscriberVipData copy(List<VipData> dataList, String manual) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(manual, "manual");
        return new SubscriberVipData(dataList, manual);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriberVipData)) {
            return false;
        }
        SubscriberVipData subscriberVipData = (SubscriberVipData) other;
        return Intrinsics.areEqual(this.dataList, subscriberVipData.dataList) && Intrinsics.areEqual(this.manual, subscriberVipData.manual);
    }

    public final List<VipData> getDataList() {
        return this.dataList;
    }

    public final String getManual() {
        return this.manual;
    }

    public int hashCode() {
        return this.manual.hashCode() + (this.dataList.hashCode() * 31);
    }

    public final void setDataList(List<VipData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    public final void setManual(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.manual = str;
    }

    public String toString() {
        return "SubscriberVipData(dataList=" + this.dataList + ", manual=" + this.manual + ")";
    }

    public SubscriberVipData(List<VipData> dataList, String manual) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(manual, "manual");
        this.dataList = dataList;
        this.manual = manual;
    }

    public /* synthetic */ SubscriberVipData(List list, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? w.f4882a : list, (i7 & 2) != 0 ? "" : str);
    }
}
