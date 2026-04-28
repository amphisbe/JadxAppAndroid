package com.example.shortsky.model;

import android.graphics.Color;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\u0003J\u0006\u0010\u001b\u001a\u00020\u0003J\u0006\u0010\u001c\u001a\u00020\u001dJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010(\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006,"}, d2 = {"Lcom/example/shortsky/model/RedeemRecordModel;", "", "id", "", "coin", "", "money", "createTime", "cardTypeId", "name", NotificationCompat.CATEGORY_STATUS, "statusStr", "refundCause", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getCoin", "()Ljava/lang/String;", "getMoney", "getCreateTime", "getCardTypeId", "getName", "getStatus", "getStatusStr", "getRefundCause", "coinColor", "stutusColor", "showRefundCause", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemRecordModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemRecordModel.kt\ncom/example/shortsky/model/RedeemRecordModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,60:1\n470#2:61\n470#2:62\n470#2:63\n470#2:64\n470#2:65\n470#2:66\n470#2:67\n470#2:68\n*S KotlinDebug\n*F\n+ 1 RedeemRecordModel.kt\ncom/example/shortsky/model/RedeemRecordModel\n*L\n41#1:61\n42#1:62\n43#1:63\n44#1:64\n50#1:65\n51#1:66\n52#1:67\n53#1:68\n*E\n"})
public final /* data */ class RedeemRecordModel {

    @InterfaceC0981b("card_type_id")
    private final int cardTypeId;

    @InterfaceC0981b("coin")
    private final String coin;

    @InterfaceC0981b("create_time")
    private final String createTime;

    @InterfaceC0981b("id")
    private final int id;

    @InterfaceC0981b("money")
    private final String money;

    @InterfaceC0981b("name")
    private final String name;

    @InterfaceC0981b("refund_cause")
    private final String refundCause;

    @InterfaceC0981b("state")
    private final int status;

    @InterfaceC0981b("status_str")
    private final String statusStr;

    public RedeemRecordModel() {
        this(0, null, null, null, 0, null, 0, null, null, 511, null);
    }

    public final int coinColor() {
        int i7 = this.status;
        if (i7 != 3 && i7 != 4 && i7 != 5) {
            return Color.parseColor("#F0F0F0");
        }
        return Color.parseColor("#FF6F17");
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCoin() {
        return this.coin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMoney() {
        return this.money;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCardTypeId() {
        return this.cardTypeId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatusStr() {
        return this.statusStr;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRefundCause() {
        return this.refundCause;
    }

    public final RedeemRecordModel copy(int id, String coin, String money, String createTime, int cardTypeId, String name, int status, String statusStr, String refundCause) {
        Intrinsics.checkNotNullParameter(coin, "coin");
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(statusStr, "statusStr");
        Intrinsics.checkNotNullParameter(refundCause, "refundCause");
        return new RedeemRecordModel(id, coin, money, createTime, cardTypeId, name, status, statusStr, refundCause);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemRecordModel)) {
            return false;
        }
        RedeemRecordModel redeemRecordModel = (RedeemRecordModel) other;
        return this.id == redeemRecordModel.id && Intrinsics.areEqual(this.coin, redeemRecordModel.coin) && Intrinsics.areEqual(this.money, redeemRecordModel.money) && Intrinsics.areEqual(this.createTime, redeemRecordModel.createTime) && this.cardTypeId == redeemRecordModel.cardTypeId && Intrinsics.areEqual(this.name, redeemRecordModel.name) && this.status == redeemRecordModel.status && Intrinsics.areEqual(this.statusStr, redeemRecordModel.statusStr) && Intrinsics.areEqual(this.refundCause, redeemRecordModel.refundCause);
    }

    public final int getCardTypeId() {
        return this.cardTypeId;
    }

    public final String getCoin() {
        return this.coin;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final int getId() {
        return this.id;
    }

    public final String getMoney() {
        return this.money;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRefundCause() {
        return this.refundCause;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getStatusStr() {
        return this.statusStr;
    }

    public int hashCode() {
        return this.refundCause.hashCode() + AbstractC3879d.f(e.a(this.status, AbstractC3879d.f(e.a(this.cardTypeId, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.coin), 31, this.money), 31, this.createTime), 31), 31, this.name), 31), 31, this.statusStr);
    }

    public final boolean showRefundCause() {
        return this.refundCause.length() > 0;
    }

    public final int stutusColor() {
        int i7 = this.status;
        if (i7 != 3 && i7 != 4 && i7 != 5) {
            return Color.parseColor("#747786");
        }
        return Color.parseColor("#FF6F17");
    }

    public String toString() {
        int i7 = this.id;
        String str = this.coin;
        String str2 = this.money;
        String str3 = this.createTime;
        int i9 = this.cardTypeId;
        String str4 = this.name;
        int i10 = this.status;
        String str5 = this.statusStr;
        String str6 = this.refundCause;
        StringBuilder sbP = Z1.a.p(i7, "RedeemRecordModel(id=", ", coin=", str, ", money=");
        AbstractC3879d.w(sbP, str2, ", createTime=", str3, ", cardTypeId=");
        AbstractC4653o.c(i9, ", name=", str4, ", status=", sbP);
        AbstractC4653o.c(i10, ", statusStr=", str5, ", refundCause=", sbP);
        return e.i(sbP, str6, ")");
    }

    public RedeemRecordModel(int i7, String coin, String money, String createTime, int i9, String name, int i10, String statusStr, String refundCause) {
        Intrinsics.checkNotNullParameter(coin, "coin");
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(statusStr, "statusStr");
        Intrinsics.checkNotNullParameter(refundCause, "refundCause");
        this.id = i7;
        this.coin = coin;
        this.money = money;
        this.createTime = createTime;
        this.cardTypeId = i9;
        this.name = name;
        this.status = i10;
        this.statusStr = statusStr;
        this.refundCause = refundCause;
    }

    public /* synthetic */ RedeemRecordModel(int i7, String str, String str2, String str3, int i9, String str4, int i10, String str5, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? "" : str3, (i11 & 16) != 0 ? 0 : i9, (i11 & 32) != 0 ? "" : str4, (i11 & 64) == 0 ? i10 : 0, (i11 & 128) != 0 ? "" : str5, (i11 & 256) == 0 ? str6 : "");
    }
}
