package com.example.shortsky.model;

import K9.p;
import K9.q;
import K9.w;
import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001:\u0001WB·\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0002¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b*\u0010\u001aJ\u0010\u0010+\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b+\u0010\u001aJ\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010\u001aJ\u0010\u0010-\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b-\u0010\u001aJ\u0010\u0010.\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b.\u0010\u001aJ\u0010\u0010/\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b/\u0010\u001aJ\u0010\u00100\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b0\u0010\u001aJ\u0010\u00101\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b1\u0010\u001aJ\u0010\u00102\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b2\u0010\u001aJ\u0010\u00103\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b3\u0010\u001aJ\u0010\u00104\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b4\u0010\u001aJ\u0010\u00105\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b5\u0010\u001aJ\u0010\u00106\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b6\u0010(J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b9\u0010(J\u0010\u0010:\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b:\u0010\u001aJÀ\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00022\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b=\u0010\u001aJ\u0010\u0010>\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b>\u0010(J\u001a\u0010A\u001a\u00020\u001b2\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010(R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010E\u001a\u0004\bF\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010E\u001a\u0004\bG\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010E\u001a\u0004\bH\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010E\u001a\u0004\bI\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010E\u001a\u0004\bJ\u0010\u001aR\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010E\u001a\u0004\bK\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010E\u001a\u0004\bL\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010E\u001a\u0004\bM\u0010\u001aR\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bN\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010E\u001a\u0004\bO\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010E\u001a\u0004\bP\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010E\u001a\u0004\bQ\u0010\u001aR\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010C\u001a\u0004\bR\u0010(R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010S\u001a\u0004\bT\u00108R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010C\u001a\u0004\bU\u0010(R\u001a\u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010E\u001a\u0004\bV\u0010\u001a¨\u0006X"}, d2 = {"Lcom/example/shortsky/model/GiftCardModel;", "Landroid/os/Parcelable;", "", "id", "", "name", "shopType", "money", "moneyFormat", "reward", "diamond", "logoSmall", "logoMiddle", "logoBig", "cardTypeId", "limitType", "limitCount", "exclusiveNewcomer", "", "Lcom/example/shortsky/model/GiftCardModel$WithdrawTypeData;", "shopTypeArr", "playDramaCount", "platform", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;ILjava/lang/String;)V", "priceStr", "()Ljava/lang/String;", "", "showDiamond", "()Z", "Lcom/example/shortsky/model/WithdrawItemModel;", "toWithdrawItemModel", "()Lcom/example/shortsky/model/WithdrawItemModel;", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "()Ljava/util/List;", "component16", "component17", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;ILjava/lang/String;)Lcom/example/shortsky/model/GiftCardModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Ljava/lang/String;", "getName", "getShopType", "getMoney", "getMoneyFormat", "getReward", "getDiamond", "getLogoSmall", "getLogoMiddle", "getLogoBig", "getCardTypeId", "getLimitType", "getLimitCount", "getExclusiveNewcomer", "Ljava/util/List;", "getShopTypeArr", "getPlayDramaCount", "getPlatform", "WithdrawTypeData", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGiftCardModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GiftCardModel.kt\ncom/example/shortsky/model/GiftCardModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1567#2:83\n1598#2,4:84\n*S KotlinDebug\n*F\n+ 1 GiftCardModel.kt\ncom/example/shortsky/model/GiftCardModel\n*L\n61#1:83\n61#1:84,4\n*E\n"})
public final /* data */ class GiftCardModel implements Parcelable {
    public static final Parcelable.Creator<GiftCardModel> CREATOR = new Creator();

    @InterfaceC0981b("card_type_id")
    private final String cardTypeId;

    @InterfaceC0981b("diamond")
    private final String diamond;

    @InterfaceC0981b("exclusive_newcomer")
    private final int exclusiveNewcomer;

    @InterfaceC0981b("id")
    private final int id;

    @InterfaceC0981b("limit_count")
    private final String limitCount;

    @InterfaceC0981b("limit_type")
    private final String limitType;

    @InterfaceC0981b("thumb")
    private final String logoBig;

    @InterfaceC0981b("thumb_middle")
    private final String logoMiddle;

    @InterfaceC0981b("thumb_small")
    private final String logoSmall;

    @InterfaceC0981b("money")
    private final String money;

    @InterfaceC0981b("money_format")
    private final String moneyFormat;

    @InterfaceC0981b("card_name")
    private final String name;

    @InterfaceC0981b("platform")
    private final String platform;

    @InterfaceC0981b("play_drama_count")
    private final int playDramaCount;

    @InterfaceC0981b("coin")
    private final String reward;

    @InterfaceC0981b("shop_type")
    private final String shopType;

    @InterfaceC0981b("withdraw_type_list")
    private final List<WithdrawTypeData> shopTypeArr;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GiftCardModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftCardModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i7 = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            int i9 = parcel.readInt();
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            int i11 = 0;
            while (i11 != i10) {
                arrayList.add(WithdrawTypeData.CREATOR.createFromParcel(parcel));
                i11++;
                i10 = i10;
            }
            return new GiftCardModel(i7, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, i9, arrayList, parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GiftCardModel[] newArray(int i7) {
            return new GiftCardModel[i7];
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/example/shortsky/model/GiftCardModel$WithdrawTypeData;", "Landroid/os/Parcelable;", "", "key", AppMeasurementSdk.ConditionalUserProperty.VALUE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/example/shortsky/model/GiftCardModel$WithdrawTypeData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getKey", "getValue", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WithdrawTypeData implements Parcelable {
        public static final Parcelable.Creator<WithdrawTypeData> CREATOR = new Creator();

        @InterfaceC0981b("key")
        private final String key;

        @InterfaceC0981b(AppMeasurementSdk.ConditionalUserProperty.VALUE)
        private final String value;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<WithdrawTypeData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WithdrawTypeData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new WithdrawTypeData(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WithdrawTypeData[] newArray(int i7) {
                return new WithdrawTypeData[i7];
            }
        }

        public WithdrawTypeData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ WithdrawTypeData copy$default(WithdrawTypeData withdrawTypeData, String str, String str2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = withdrawTypeData.key;
            }
            if ((i7 & 2) != 0) {
                str2 = withdrawTypeData.value;
            }
            return withdrawTypeData.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final WithdrawTypeData copy(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return new WithdrawTypeData(key, value);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WithdrawTypeData)) {
                return false;
            }
            WithdrawTypeData withdrawTypeData = (WithdrawTypeData) other;
            return Intrinsics.areEqual(this.key, withdrawTypeData.key) && Intrinsics.areEqual(this.value, withdrawTypeData.value);
        }

        public final String getKey() {
            return this.key;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode() + (this.key.hashCode() * 31);
        }

        public String toString() {
            return AbstractC4549a.i("WithdrawTypeData(key=", this.key, ", value=", this.value, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.key);
            dest.writeString(this.value);
        }

        public WithdrawTypeData(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        public /* synthetic */ WithdrawTypeData(String str, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2);
        }
    }

    public GiftCardModel() {
        this(0, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, 0, null, 131071, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLogoBig() {
        return this.logoBig;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCardTypeId() {
        return this.cardTypeId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLimitType() {
        return this.limitType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getLimitCount() {
        return this.limitCount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getExclusiveNewcomer() {
        return this.exclusiveNewcomer;
    }

    public final List<WithdrawTypeData> component15() {
        return this.shopTypeArr;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getPlayDramaCount() {
        return this.playDramaCount;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShopType() {
        return this.shopType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMoney() {
        return this.money;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMoneyFormat() {
        return this.moneyFormat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReward() {
        return this.reward;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDiamond() {
        return this.diamond;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLogoSmall() {
        return this.logoSmall;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLogoMiddle() {
        return this.logoMiddle;
    }

    public final GiftCardModel copy(int id, String name, String shopType, String money, String moneyFormat, String reward, String diamond, String logoSmall, String logoMiddle, String logoBig, String cardTypeId, String limitType, String limitCount, int exclusiveNewcomer, List<WithdrawTypeData> shopTypeArr, int playDramaCount, String platform) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shopType, "shopType");
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(moneyFormat, "moneyFormat");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(diamond, "diamond");
        Intrinsics.checkNotNullParameter(logoSmall, "logoSmall");
        Intrinsics.checkNotNullParameter(logoMiddle, "logoMiddle");
        Intrinsics.checkNotNullParameter(logoBig, "logoBig");
        Intrinsics.checkNotNullParameter(cardTypeId, "cardTypeId");
        Intrinsics.checkNotNullParameter(limitType, "limitType");
        Intrinsics.checkNotNullParameter(limitCount, "limitCount");
        Intrinsics.checkNotNullParameter(shopTypeArr, "shopTypeArr");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new GiftCardModel(id, name, shopType, money, moneyFormat, reward, diamond, logoSmall, logoMiddle, logoBig, cardTypeId, limitType, limitCount, exclusiveNewcomer, shopTypeArr, playDramaCount, platform);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardModel)) {
            return false;
        }
        GiftCardModel giftCardModel = (GiftCardModel) other;
        return this.id == giftCardModel.id && Intrinsics.areEqual(this.name, giftCardModel.name) && Intrinsics.areEqual(this.shopType, giftCardModel.shopType) && Intrinsics.areEqual(this.money, giftCardModel.money) && Intrinsics.areEqual(this.moneyFormat, giftCardModel.moneyFormat) && Intrinsics.areEqual(this.reward, giftCardModel.reward) && Intrinsics.areEqual(this.diamond, giftCardModel.diamond) && Intrinsics.areEqual(this.logoSmall, giftCardModel.logoSmall) && Intrinsics.areEqual(this.logoMiddle, giftCardModel.logoMiddle) && Intrinsics.areEqual(this.logoBig, giftCardModel.logoBig) && Intrinsics.areEqual(this.cardTypeId, giftCardModel.cardTypeId) && Intrinsics.areEqual(this.limitType, giftCardModel.limitType) && Intrinsics.areEqual(this.limitCount, giftCardModel.limitCount) && this.exclusiveNewcomer == giftCardModel.exclusiveNewcomer && Intrinsics.areEqual(this.shopTypeArr, giftCardModel.shopTypeArr) && this.playDramaCount == giftCardModel.playDramaCount && Intrinsics.areEqual(this.platform, giftCardModel.platform);
    }

    public final String getCardTypeId() {
        return this.cardTypeId;
    }

    public final String getDiamond() {
        return this.diamond;
    }

    public final int getExclusiveNewcomer() {
        return this.exclusiveNewcomer;
    }

    public final int getId() {
        return this.id;
    }

    public final String getLimitCount() {
        return this.limitCount;
    }

    public final String getLimitType() {
        return this.limitType;
    }

    public final String getLogoBig() {
        return this.logoBig;
    }

    public final String getLogoMiddle() {
        return this.logoMiddle;
    }

    public final String getLogoSmall() {
        return this.logoSmall;
    }

    public final String getMoney() {
        return this.money;
    }

    public final String getMoneyFormat() {
        return this.moneyFormat;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final int getPlayDramaCount() {
        return this.playDramaCount;
    }

    public final String getReward() {
        return this.reward;
    }

    public final String getShopType() {
        return this.shopType;
    }

    public final List<WithdrawTypeData> getShopTypeArr() {
        return this.shopTypeArr;
    }

    public int hashCode() {
        return this.platform.hashCode() + e.a(this.playDramaCount, AbstractC4549a.d(this.shopTypeArr, e.a(this.exclusiveNewcomer, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.name), 31, this.shopType), 31, this.money), 31, this.moneyFormat), 31, this.reward), 31, this.diamond), 31, this.logoSmall), 31, this.logoMiddle), 31, this.logoBig), 31, this.cardTypeId), 31, this.limitType), 31, this.limitCount), 31), 31), 31);
    }

    public final String priceStr() {
        return AbstractC3879d.n(com.example.shortsky.common.language.e.a(AppMeasurementSdk.ConditionalUserProperty.VALUE), ":", this.moneyFormat);
    }

    public final boolean showDiamond() {
        return Integer.parseInt(this.diamond) > 0;
    }

    public String toString() {
        int i7 = this.id;
        String str = this.name;
        String str2 = this.shopType;
        String str3 = this.money;
        String str4 = this.moneyFormat;
        String str5 = this.reward;
        String str6 = this.diamond;
        String str7 = this.logoSmall;
        String str8 = this.logoMiddle;
        String str9 = this.logoBig;
        String str10 = this.cardTypeId;
        String str11 = this.limitType;
        String str12 = this.limitCount;
        int i9 = this.exclusiveNewcomer;
        List<WithdrawTypeData> list = this.shopTypeArr;
        int i10 = this.playDramaCount;
        String str13 = this.platform;
        StringBuilder sbP = Z1.a.p(i7, "GiftCardModel(id=", ", name=", str, ", shopType=");
        AbstractC3879d.w(sbP, str2, ", money=", str3, ", moneyFormat=");
        AbstractC3879d.w(sbP, str4, ", reward=", str5, ", diamond=");
        AbstractC3879d.w(sbP, str6, ", logoSmall=", str7, ", logoMiddle=");
        AbstractC3879d.w(sbP, str8, ", logoBig=", str9, ", cardTypeId=");
        AbstractC3879d.w(sbP, str10, ", limitType=", str11, ", limitCount=");
        AbstractC3879d.u(i9, str12, ", exclusiveNewcomer=", ", shopTypeArr=", sbP);
        sbP.append(list);
        sbP.append(", playDramaCount=");
        sbP.append(i10);
        sbP.append(", platform=");
        return e.i(sbP, str13, ")");
    }

    public final WithdrawItemModel toWithdrawItemModel() {
        String strA = this.exclusiveNewcomer == 1 ? com.example.shortsky.common.language.e.a("withdraw_tag") : "";
        int i7 = this.id;
        String str = this.platform;
        String str2 = this.moneyFormat;
        String str3 = this.reward;
        List<WithdrawTypeData> list = this.shopTypeArr;
        ArrayList arrayList = new ArrayList(q.k0(list, 10));
        int i9 = 0;
        for (Object obj : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                p.j0();
                throw null;
            }
            WithdrawTypeData withdrawTypeData = (WithdrawTypeData) obj;
            WithdrawTypeModel withdrawTypeModel = new WithdrawTypeModel(withdrawTypeData.getKey(), withdrawTypeData.getValue(), WithdrawModel.INSTANCE.getIcon(withdrawTypeData.getKey()));
            withdrawTypeModel.setSelected(i9 == 0);
            arrayList.add(withdrawTypeModel);
            i9 = i10;
        }
        return new WithdrawItemModel(i7, str2, str3, strA, arrayList, this.playDramaCount, str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.id);
        dest.writeString(this.name);
        dest.writeString(this.shopType);
        dest.writeString(this.money);
        dest.writeString(this.moneyFormat);
        dest.writeString(this.reward);
        dest.writeString(this.diamond);
        dest.writeString(this.logoSmall);
        dest.writeString(this.logoMiddle);
        dest.writeString(this.logoBig);
        dest.writeString(this.cardTypeId);
        dest.writeString(this.limitType);
        dest.writeString(this.limitCount);
        dest.writeInt(this.exclusiveNewcomer);
        List<WithdrawTypeData> list = this.shopTypeArr;
        dest.writeInt(list.size());
        Iterator<WithdrawTypeData> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.playDramaCount);
        dest.writeString(this.platform);
    }

    public GiftCardModel(int i7, String name, String shopType, String money, String moneyFormat, String reward, String diamond, String logoSmall, String logoMiddle, String logoBig, String cardTypeId, String limitType, String limitCount, int i9, List<WithdrawTypeData> shopTypeArr, int i10, String platform) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shopType, "shopType");
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(moneyFormat, "moneyFormat");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(diamond, "diamond");
        Intrinsics.checkNotNullParameter(logoSmall, "logoSmall");
        Intrinsics.checkNotNullParameter(logoMiddle, "logoMiddle");
        Intrinsics.checkNotNullParameter(logoBig, "logoBig");
        Intrinsics.checkNotNullParameter(cardTypeId, "cardTypeId");
        Intrinsics.checkNotNullParameter(limitType, "limitType");
        Intrinsics.checkNotNullParameter(limitCount, "limitCount");
        Intrinsics.checkNotNullParameter(shopTypeArr, "shopTypeArr");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.id = i7;
        this.name = name;
        this.shopType = shopType;
        this.money = money;
        this.moneyFormat = moneyFormat;
        this.reward = reward;
        this.diamond = diamond;
        this.logoSmall = logoSmall;
        this.logoMiddle = logoMiddle;
        this.logoBig = logoBig;
        this.cardTypeId = cardTypeId;
        this.limitType = limitType;
        this.limitCount = limitCount;
        this.exclusiveNewcomer = i9;
        this.shopTypeArr = shopTypeArr;
        this.playDramaCount = i10;
        this.platform = platform;
    }

    public /* synthetic */ GiftCardModel(int i7, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i9, List list, int i10, String str13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? "" : str3, (i11 & 16) != 0 ? "" : str4, (i11 & 32) != 0 ? "" : str5, (i11 & 64) != 0 ? "" : str6, (i11 & 128) != 0 ? "" : str7, (i11 & 256) != 0 ? "" : str8, (i11 & 512) != 0 ? "" : str9, (i11 & 1024) != 0 ? "" : str10, (i11 & 2048) != 0 ? "" : str11, (i11 & 4096) != 0 ? "" : str12, (i11 & 8192) != 0 ? 0 : i9, (i11 & 16384) != 0 ? w.f4882a : list, (i11 & 32768) != 0 ? 0 : i10, (i11 & 65536) != 0 ? "" : str13);
    }
}
