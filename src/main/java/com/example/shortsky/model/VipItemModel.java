package com.example.shortsky.model;

import com.android.billingclient.api.ProductDetails;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011JV\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0014J\u001a\u0010!\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0011R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010*R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b/\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b0\u0010\u0011R$\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u00109\u001a\u00020\r2\u0006\u00108\u001a\u00020\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b9\u0010\u000f\"\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/example/shortsky/model/VipItemModel;", "Lh0/a;", "", "id", "", InAppPurchaseMetaData.KEY_PRODUCT_ID, CampaignEx.JSON_KEY_TITLE, CampaignEx.JSON_KEY_DESC, "price", "flag", "type", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "isShowFlag", "()Z", "getTypeStr", "()Ljava/lang/String;", "isShowType", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/example/shortsky/model/VipItemModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "setId", "(I)V", "Ljava/lang/String;", "getProductId", "setProductId", "(Ljava/lang/String;)V", "getTitle", "getDesc", "getPrice", "setPrice", "getFlag", "getType", "Lcom/android/billingclient/api/ProductDetails;", "productDetail", "Lcom/android/billingclient/api/ProductDetails;", "getProductDetail", "()Lcom/android/billingclient/api/ProductDetails;", "setProductDetail", "(Lcom/android/billingclient/api/ProductDetails;)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "isSelected", "Z", "setSelected", "(Z)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VipItemModel extends AbstractC3562a {
    private final String desc;
    private final String flag;
    private int id;
    private boolean isSelected;
    private String price;
    private ProductDetails productDetail;
    private String productId;
    private final String title;
    private final String type;

    public /* synthetic */ VipItemModel(int i7, String str, String str2, String str3, String str4, String str5, String str6, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? "" : str, str2, str3, (i9 & 16) != 0 ? "" : str4, (i9 & 32) != 0 ? "" : str5, (i9 & 64) != 0 ? "" : str6);
    }

    public static /* synthetic */ VipItemModel copy$default(VipItemModel vipItemModel, int i7, String str, String str2, String str3, String str4, String str5, String str6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = vipItemModel.id;
        }
        if ((i9 & 2) != 0) {
            str = vipItemModel.productId;
        }
        String str7 = str;
        if ((i9 & 4) != 0) {
            str2 = vipItemModel.title;
        }
        String str8 = str2;
        if ((i9 & 8) != 0) {
            str3 = vipItemModel.desc;
        }
        String str9 = str3;
        if ((i9 & 16) != 0) {
            str4 = vipItemModel.price;
        }
        String str10 = str4;
        if ((i9 & 32) != 0) {
            str5 = vipItemModel.flag;
        }
        String str11 = str5;
        if ((i9 & 64) != 0) {
            str6 = vipItemModel.type;
        }
        return vipItemModel.copy(i7, str7, str8, str9, str10, str11, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFlag() {
        return this.flag;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final VipItemModel copy(int id, String productId, String title, String desc, String price, String flag, String type) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(type, "type");
        return new VipItemModel(id, productId, title, desc, price, flag, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipItemModel)) {
            return false;
        }
        VipItemModel vipItemModel = (VipItemModel) other;
        return this.id == vipItemModel.id && Intrinsics.areEqual(this.productId, vipItemModel.productId) && Intrinsics.areEqual(this.title, vipItemModel.title) && Intrinsics.areEqual(this.desc, vipItemModel.desc) && Intrinsics.areEqual(this.price, vipItemModel.price) && Intrinsics.areEqual(this.flag, vipItemModel.flag) && Intrinsics.areEqual(this.type, vipItemModel.type);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getFlag() {
        return this.flag;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPrice() {
        return this.price;
    }

    public final ProductDetails getProductDetail() {
        return this.productDetail;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final String getTypeStr() {
        return this.type.length() == 0 ? "" : Z1.a.l("/", this.type);
    }

    public int hashCode() {
        return this.type.hashCode() + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.productId), 31, this.title), 31, this.desc), 31, this.price), 31, this.flag);
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final boolean isShowFlag() {
        return this.flag.length() > 0;
    }

    public final boolean isShowType() {
        return getTypeStr().length() > 0;
    }

    public final void setId(int i7) {
        this.id = i7;
    }

    public final void setPrice(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.price = str;
    }

    public final void setProductDetail(ProductDetails productDetails) {
        this.productDetail = productDetails;
    }

    public final void setProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.productId = str;
    }

    public final void setSelected(boolean z3) {
        this.isSelected = z3;
        notifyChange();
    }

    public String toString() {
        int i7 = this.id;
        String str = this.productId;
        String str2 = this.title;
        String str3 = this.desc;
        String str4 = this.price;
        String str5 = this.flag;
        String str6 = this.type;
        StringBuilder sbP = Z1.a.p(i7, "VipItemModel(id=", ", productId=", str, ", title=");
        AbstractC3879d.w(sbP, str2, ", desc=", str3, ", price=");
        AbstractC3879d.w(sbP, str4, ", flag=", str5, ", type=");
        return e.i(sbP, str6, ")");
    }

    public VipItemModel(int i7, String productId, String title, String desc, String price, String flag, String type) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = i7;
        this.productId = productId;
        this.title = title;
        this.desc = desc;
        this.price = price;
        this.flag = flag;
        this.type = type;
    }
}
