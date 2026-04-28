package com.example.shortsky.model;

import com.formal.shortsky.R;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/example/shortsky/model/PointRaceRankModel;", "", TextureRenderKeys.KEY_IS_INDEX, "", "avatar", "", "name", "points", "rewards", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIndex", "()I", "getAvatar", "()Ljava/lang/String;", "getName", "getPoints", "getRewards", "getIcon", "getIndexStr", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PointRaceRankModel {
    private final String avatar;
    private final int index;
    private final String name;
    private final String points;
    private final String rewards;

    public PointRaceRankModel(int i7, String avatar, String name, String points, String rewards) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        this.index = i7;
        this.avatar = avatar;
        this.name = name;
        this.points = points;
        this.rewards = rewards;
    }

    public static /* synthetic */ PointRaceRankModel copy$default(PointRaceRankModel pointRaceRankModel, int i7, String str, String str2, String str3, String str4, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = pointRaceRankModel.index;
        }
        if ((i9 & 2) != 0) {
            str = pointRaceRankModel.avatar;
        }
        String str5 = str;
        if ((i9 & 4) != 0) {
            str2 = pointRaceRankModel.name;
        }
        String str6 = str2;
        if ((i9 & 8) != 0) {
            str3 = pointRaceRankModel.points;
        }
        String str7 = str3;
        if ((i9 & 16) != 0) {
            str4 = pointRaceRankModel.rewards;
        }
        return pointRaceRankModel.copy(i7, str5, str6, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPoints() {
        return this.points;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRewards() {
        return this.rewards;
    }

    public final PointRaceRankModel copy(int index, String avatar, String name, String points, String rewards) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        return new PointRaceRankModel(index, avatar, name, points, rewards);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointRaceRankModel)) {
            return false;
        }
        PointRaceRankModel pointRaceRankModel = (PointRaceRankModel) other;
        return this.index == pointRaceRankModel.index && Intrinsics.areEqual(this.avatar, pointRaceRankModel.avatar) && Intrinsics.areEqual(this.name, pointRaceRankModel.name) && Intrinsics.areEqual(this.points, pointRaceRankModel.points) && Intrinsics.areEqual(this.rewards, pointRaceRankModel.rewards);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final int getIcon() {
        int i7 = this.index;
        if (i7 == 1) {
            return R.drawable.points_ranking_icon_one;
        }
        if (i7 == 2) {
            return R.drawable.points_ranking_icon_two;
        }
        if (i7 != 3) {
            return 0;
        }
        return R.drawable.points_ranking_icon_three;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getIndexStr() {
        return String.valueOf(this.index);
    }

    public final String getName() {
        return this.name;
    }

    public final String getPoints() {
        return this.points;
    }

    public final String getRewards() {
        return this.rewards;
    }

    public int hashCode() {
        return this.rewards.hashCode() + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.index) * 31, 31, this.avatar), 31, this.name), 31, this.points);
    }

    public String toString() {
        int i7 = this.index;
        String str = this.avatar;
        String str2 = this.name;
        String str3 = this.points;
        String str4 = this.rewards;
        StringBuilder sbP = Z1.a.p(i7, "PointRaceRankModel(index=", ", avatar=", str, ", name=");
        AbstractC3879d.w(sbP, str2, ", points=", str3, ", rewards=");
        return e.i(sbP, str4, ")");
    }
}
