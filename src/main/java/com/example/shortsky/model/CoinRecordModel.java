package com.example.shortsky.model;

import android.graphics.Color;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0014\u001a\u00020\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/example/shortsky/model/CoinRecordModel;", "", "id", "", "coin", "", "createTime", "logType", "remark", "logIo", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "getId", "()I", "getCoin", "()Ljava/lang/String;", "getCreateTime", "getLogType", "getRemark", "getLogIo", "coinColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoinRecordModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoinRecordModel.kt\ncom/example/shortsky/model/CoinRecordModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,24:1\n470#2:25\n*S KotlinDebug\n*F\n+ 1 CoinRecordModel.kt\ncom/example/shortsky/model/CoinRecordModel\n*L\n22#1:25\n*E\n"})
public final /* data */ class CoinRecordModel {

    @InterfaceC0981b("coin")
    private final String coin;

    @InterfaceC0981b("create_time")
    private final String createTime;

    @InterfaceC0981b("id")
    private final int id;

    @InterfaceC0981b("log_io")
    private final int logIo;

    @InterfaceC0981b("log_type")
    private final int logType;

    @InterfaceC0981b("remark")
    private final String remark;

    public CoinRecordModel() {
        this(0, null, null, 0, null, 0, 63, null);
    }

    public static /* synthetic */ CoinRecordModel copy$default(CoinRecordModel coinRecordModel, int i7, String str, String str2, int i9, String str3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i7 = coinRecordModel.id;
        }
        if ((i11 & 2) != 0) {
            str = coinRecordModel.coin;
        }
        String str4 = str;
        if ((i11 & 4) != 0) {
            str2 = coinRecordModel.createTime;
        }
        String str5 = str2;
        if ((i11 & 8) != 0) {
            i9 = coinRecordModel.logType;
        }
        int i12 = i9;
        if ((i11 & 16) != 0) {
            str3 = coinRecordModel.remark;
        }
        String str6 = str3;
        if ((i11 & 32) != 0) {
            i10 = coinRecordModel.logIo;
        }
        return coinRecordModel.copy(i7, str4, str5, i12, str6, i10);
    }

    public final int coinColor() {
        return Color.parseColor(this.logIo == 1 ? "#FF6F17" : "#F0F0F0");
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
    public final String getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLogType() {
        return this.logType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLogIo() {
        return this.logIo;
    }

    public final CoinRecordModel copy(int id, String coin, String createTime, int logType, String remark, int logIo) {
        Intrinsics.checkNotNullParameter(coin, "coin");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        Intrinsics.checkNotNullParameter(remark, "remark");
        return new CoinRecordModel(id, coin, createTime, logType, remark, logIo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoinRecordModel)) {
            return false;
        }
        CoinRecordModel coinRecordModel = (CoinRecordModel) other;
        return this.id == coinRecordModel.id && Intrinsics.areEqual(this.coin, coinRecordModel.coin) && Intrinsics.areEqual(this.createTime, coinRecordModel.createTime) && this.logType == coinRecordModel.logType && Intrinsics.areEqual(this.remark, coinRecordModel.remark) && this.logIo == coinRecordModel.logIo;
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

    public final int getLogIo() {
        return this.logIo;
    }

    public final int getLogType() {
        return this.logType;
    }

    public final String getRemark() {
        return this.remark;
    }

    public int hashCode() {
        return Integer.hashCode(this.logIo) + AbstractC3879d.f(e.a(this.logType, AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.coin), 31, this.createTime), 31), 31, this.remark);
    }

    public String toString() {
        int i7 = this.id;
        String str = this.coin;
        String str2 = this.createTime;
        int i9 = this.logType;
        String str3 = this.remark;
        int i10 = this.logIo;
        StringBuilder sbP = Z1.a.p(i7, "CoinRecordModel(id=", ", coin=", str, ", createTime=");
        AbstractC3879d.u(i9, str2, ", logType=", ", remark=", sbP);
        sbP.append(str3);
        sbP.append(", logIo=");
        sbP.append(i10);
        sbP.append(")");
        return sbP.toString();
    }

    public CoinRecordModel(int i7, String coin, String createTime, int i9, String remark, int i10) {
        Intrinsics.checkNotNullParameter(coin, "coin");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        Intrinsics.checkNotNullParameter(remark, "remark");
        this.id = i7;
        this.coin = coin;
        this.createTime = createTime;
        this.logType = i9;
        this.remark = remark;
        this.logIo = i10;
    }

    public /* synthetic */ CoinRecordModel(int i7, String str, String str2, int i9, String str3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? 0 : i9, (i11 & 16) == 0 ? str3 : "", (i11 & 32) != 0 ? 0 : i10);
    }
}
