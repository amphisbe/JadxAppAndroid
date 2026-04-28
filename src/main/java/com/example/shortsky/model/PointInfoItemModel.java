package com.example.shortsky.model;

import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/model/PointInfoItemModel;", "", "ranking", "", "season", "rewards", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRanking", "()Ljava/lang/String;", "getSeason", "getRewards", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PointInfoItemModel {
    private final String ranking;
    private final String rewards;
    private final String season;

    public PointInfoItemModel(String ranking, String season, String rewards) {
        Intrinsics.checkNotNullParameter(ranking, "ranking");
        Intrinsics.checkNotNullParameter(season, "season");
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        this.ranking = ranking;
        this.season = season;
        this.rewards = rewards;
    }

    public static /* synthetic */ PointInfoItemModel copy$default(PointInfoItemModel pointInfoItemModel, String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = pointInfoItemModel.ranking;
        }
        if ((i7 & 2) != 0) {
            str2 = pointInfoItemModel.season;
        }
        if ((i7 & 4) != 0) {
            str3 = pointInfoItemModel.rewards;
        }
        return pointInfoItemModel.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRanking() {
        return this.ranking;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSeason() {
        return this.season;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRewards() {
        return this.rewards;
    }

    public final PointInfoItemModel copy(String ranking, String season, String rewards) {
        Intrinsics.checkNotNullParameter(ranking, "ranking");
        Intrinsics.checkNotNullParameter(season, "season");
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        return new PointInfoItemModel(ranking, season, rewards);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointInfoItemModel)) {
            return false;
        }
        PointInfoItemModel pointInfoItemModel = (PointInfoItemModel) other;
        return Intrinsics.areEqual(this.ranking, pointInfoItemModel.ranking) && Intrinsics.areEqual(this.season, pointInfoItemModel.season) && Intrinsics.areEqual(this.rewards, pointInfoItemModel.rewards);
    }

    public final String getRanking() {
        return this.ranking;
    }

    public final String getRewards() {
        return this.rewards;
    }

    public final String getSeason() {
        return this.season;
    }

    public int hashCode() {
        return this.rewards.hashCode() + AbstractC3879d.f(this.ranking.hashCode() * 31, 31, this.season);
    }

    public String toString() {
        String str = this.ranking;
        String str2 = this.season;
        return e.i(Z1.a.q("PointInfoItemModel(ranking=", str, ", season=", str2, ", rewards="), this.rewards, ")");
    }
}
