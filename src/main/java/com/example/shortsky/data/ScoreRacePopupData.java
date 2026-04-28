package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.bytedance.vodsetting.Module;
import com.example.shortsky.data.PointTaskReceiveData;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0019\u001a\u00020\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006'"}, d2 = {"Lcom/example/shortsky/data/ScoreRacePopupData;", "", "top", "", "coin", Module.ResponseKey.Code, "adInfo", "Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo;", "inheritCoin", "<init>", "(IIILcom/example/shortsky/data/PointTaskReceiveData$AdInfo;I)V", "getTop", "()I", "setTop", "(I)V", "getCoin", "setCoin", "getCode", "setCode", "getAdInfo", "()Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo;", "setAdInfo", "(Lcom/example/shortsky/data/PointTaskReceiveData$AdInfo;)V", "getInheritCoin", "setInheritCoin", "toJinbiInfoData", "Lcom/example/shortsky/data/JinbiInfoData;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ScoreRacePopupData {

    @InterfaceC0981b("adInfo")
    private PointTaskReceiveData.AdInfo adInfo;

    @InterfaceC0981b(Module.ResponseKey.Code)
    private int code;

    @InterfaceC0981b("coin")
    private int coin;

    @InterfaceC0981b("inheritCoin")
    private int inheritCoin;

    @InterfaceC0981b("top")
    private int top;

    public ScoreRacePopupData() {
        this(0, 0, 0, null, 0, 31, null);
    }

    public static /* synthetic */ ScoreRacePopupData copy$default(ScoreRacePopupData scoreRacePopupData, int i7, int i9, int i10, PointTaskReceiveData.AdInfo adInfo, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i7 = scoreRacePopupData.top;
        }
        if ((i12 & 2) != 0) {
            i9 = scoreRacePopupData.coin;
        }
        int i13 = i9;
        if ((i12 & 4) != 0) {
            i10 = scoreRacePopupData.code;
        }
        int i14 = i10;
        if ((i12 & 8) != 0) {
            adInfo = scoreRacePopupData.adInfo;
        }
        PointTaskReceiveData.AdInfo adInfo2 = adInfo;
        if ((i12 & 16) != 0) {
            i11 = scoreRacePopupData.inheritCoin;
        }
        return scoreRacePopupData.copy(i7, i13, i14, adInfo2, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCoin() {
        return this.coin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PointTaskReceiveData.AdInfo getAdInfo() {
        return this.adInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getInheritCoin() {
        return this.inheritCoin;
    }

    public final ScoreRacePopupData copy(int top, int coin, int code, PointTaskReceiveData.AdInfo adInfo, int inheritCoin) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        return new ScoreRacePopupData(top, coin, code, adInfo, inheritCoin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScoreRacePopupData)) {
            return false;
        }
        ScoreRacePopupData scoreRacePopupData = (ScoreRacePopupData) other;
        return this.top == scoreRacePopupData.top && this.coin == scoreRacePopupData.coin && this.code == scoreRacePopupData.code && Intrinsics.areEqual(this.adInfo, scoreRacePopupData.adInfo) && this.inheritCoin == scoreRacePopupData.inheritCoin;
    }

    public final PointTaskReceiveData.AdInfo getAdInfo() {
        return this.adInfo;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getCoin() {
        return this.coin;
    }

    public final int getInheritCoin() {
        return this.inheritCoin;
    }

    public final int getTop() {
        return this.top;
    }

    public int hashCode() {
        return Integer.hashCode(this.inheritCoin) + ((this.adInfo.hashCode() + e.a(this.code, e.a(this.coin, Integer.hashCode(this.top) * 31, 31), 31)) * 31);
    }

    public final void setAdInfo(PointTaskReceiveData.AdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "<set-?>");
        this.adInfo = adInfo;
    }

    public final void setCode(int i7) {
        this.code = i7;
    }

    public final void setCoin(int i7) {
        this.coin = i7;
    }

    public final void setInheritCoin(int i7) {
        this.inheritCoin = i7;
    }

    public final void setTop(int i7) {
        this.top = i7;
    }

    public final JinbiInfoData toJinbiInfoData() {
        int i7 = this.adInfo.getCoin() > 0 ? 2 : 0;
        String strValueOf = String.valueOf(this.adInfo.getCoin());
        int i9 = this.inheritCoin;
        return new JinbiInfoData(null, i7, strValueOf, null, i9 == 0 ? null : String.valueOf(i9), null, this.adInfo.getInfo().getPopType(), this.adInfo.getInfo().getZiXunInfo(), this.adInfo.getInfo().getScene(), String.valueOf(this.coin), 0, MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_STOP_TYPE, null);
    }

    public String toString() {
        int i7 = this.top;
        int i9 = this.coin;
        int i10 = this.code;
        PointTaskReceiveData.AdInfo adInfo = this.adInfo;
        int i11 = this.inheritCoin;
        StringBuilder sbS = AbstractC3879d.s("ScoreRacePopupData(top=", i7, ", coin=", i9, ", code=");
        sbS.append(i10);
        sbS.append(", adInfo=");
        sbS.append(adInfo);
        sbS.append(", inheritCoin=");
        return AbstractC3879d.p(sbS, i11, ")");
    }

    public ScoreRacePopupData(int i7, int i9, int i10, PointTaskReceiveData.AdInfo adInfo, int i11) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.top = i7;
        this.coin = i9;
        this.code = i10;
        this.adInfo = adInfo;
        this.inheritCoin = i11;
    }

    public /* synthetic */ ScoreRacePopupData(int i7, int i9, int i10, PointTaskReceiveData.AdInfo adInfo, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i7, (i12 & 2) != 0 ? 0 : i9, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? new PointTaskReceiveData.AdInfo(0, null, 3, null) : adInfo, (i12 & 16) != 0 ? 0 : i11);
    }
}
