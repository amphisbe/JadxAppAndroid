package com.example.shortsky.data;

import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/example/shortsky/data/ScoreRaceGraspData;", "", "coin", "", "<init>", "(I)V", "getCoin", "()I", "setCoin", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ScoreRaceGraspData {

    @InterfaceC0981b("coin")
    private int coin;

    public ScoreRaceGraspData() {
        this(0, 1, null);
    }

    public static /* synthetic */ ScoreRaceGraspData copy$default(ScoreRaceGraspData scoreRaceGraspData, int i7, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = scoreRaceGraspData.coin;
        }
        return scoreRaceGraspData.copy(i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoin() {
        return this.coin;
    }

    public final ScoreRaceGraspData copy(int coin) {
        return new ScoreRaceGraspData(coin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ScoreRaceGraspData) && this.coin == ((ScoreRaceGraspData) other).coin;
    }

    public final int getCoin() {
        return this.coin;
    }

    public int hashCode() {
        return Integer.hashCode(this.coin);
    }

    public final void setCoin(int i7) {
        this.coin = i7;
    }

    public String toString() {
        return AbstractC4549a.e(this.coin, "ScoreRaceGraspData(coin=", ")");
    }

    public ScoreRaceGraspData(int i7) {
        this.coin = i7;
    }

    public /* synthetic */ ScoreRaceGraspData(int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7);
    }
}
