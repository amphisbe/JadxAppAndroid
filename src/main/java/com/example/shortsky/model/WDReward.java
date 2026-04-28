package com.example.shortsky.model;

import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.applovin.impl.N;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0005J\u0006\u0010\u0017\u001a\u00020\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\""}, d2 = {"Lcom/example/shortsky/model/WDReward;", "", "coin", "", NotificationCompat.CATEGORY_STATUS, "", "step", "leftCoin", "schedule", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getCoin", "()Ljava/lang/String;", "getStatus", "()I", "getStep", "getLeftCoin", "getSchedule", "isFinish", "", "isGet", "isStart", "getMax", "progressStr", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WDReward {

    @InterfaceC0981b("coin")
    private final String coin;

    @InterfaceC0981b("left_coin")
    private final int leftCoin;

    @InterfaceC0981b("schedule")
    private final String schedule;

    @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
    private final int status;

    @InterfaceC0981b("step")
    private final String step;

    public WDReward() {
        this(null, 0, null, 0, null, 31, null);
    }

    public static /* synthetic */ WDReward copy$default(WDReward wDReward, String str, int i7, String str2, int i9, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wDReward.coin;
        }
        if ((i10 & 2) != 0) {
            i7 = wDReward.status;
        }
        int i11 = i7;
        if ((i10 & 4) != 0) {
            str2 = wDReward.step;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            i9 = wDReward.leftCoin;
        }
        int i12 = i9;
        if ((i10 & 16) != 0) {
            str3 = wDReward.schedule;
        }
        return wDReward.copy(str, i11, str4, i12, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCoin() {
        return this.coin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLeftCoin() {
        return this.leftCoin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSchedule() {
        return this.schedule;
    }

    public final WDReward copy(String coin, int status, String step, int leftCoin, String schedule) {
        Intrinsics.checkNotNullParameter(coin, "coin");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        return new WDReward(coin, status, step, leftCoin, schedule);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WDReward)) {
            return false;
        }
        WDReward wDReward = (WDReward) other;
        return Intrinsics.areEqual(this.coin, wDReward.coin) && this.status == wDReward.status && Intrinsics.areEqual(this.step, wDReward.step) && this.leftCoin == wDReward.leftCoin && Intrinsics.areEqual(this.schedule, wDReward.schedule);
    }

    public final String getCoin() {
        return this.coin;
    }

    public final int getLeftCoin() {
        return this.leftCoin;
    }

    public final int getMax() {
        return Integer.parseInt(this.coin);
    }

    public final String getSchedule() {
        return this.schedule;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getStep() {
        return this.step;
    }

    public int hashCode() {
        return this.schedule.hashCode() + e.a(this.leftCoin, AbstractC3879d.f(e.a(this.status, this.coin.hashCode() * 31, 31), 31, this.step), 31);
    }

    public final boolean isFinish() {
        return this.status == 1;
    }

    public final boolean isGet() {
        return this.status == 2;
    }

    public final boolean isStart() {
        return this.status == 0;
    }

    public final String progressStr() {
        return this.leftCoin + "/" + this.coin;
    }

    public String toString() {
        String str = this.coin;
        int i7 = this.status;
        String str2 = this.step;
        int i9 = this.leftCoin;
        String str3 = this.schedule;
        StringBuilder sbO = N.o(i7, "WDReward(coin=", str, ", status=", ", step=");
        AbstractC3879d.u(i9, str2, ", leftCoin=", ", schedule=", sbO);
        return e.i(sbO, str3, ")");
    }

    public WDReward(String coin, int i7, String step, int i9, String schedule) {
        Intrinsics.checkNotNullParameter(coin, "coin");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        this.coin = coin;
        this.status = i7;
        this.step = step;
        this.leftCoin = i9;
        this.schedule = schedule;
    }

    public /* synthetic */ WDReward(String str, int i7, String str2, int i9, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0 : i7, (i10 & 4) != 0 ? "" : str2, (i10 & 8) == 0 ? i9 : 0, (i10 & 16) != 0 ? "" : str3);
    }
}
