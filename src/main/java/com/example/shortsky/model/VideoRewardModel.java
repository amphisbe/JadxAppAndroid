package com.example.shortsky.model;

import androidx.core.app.NotificationCompat;
import androidx.view.MutableLiveData;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ8\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u0003\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010#R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\u001fR(\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/example/shortsky/model/VideoRewardModel;", "Lh0/a;", "", "isShow", "", "coins", NotificationCompat.CATEGORY_PROGRESS, "showReceiveBtn", "<init>", "(ZFFZ)V", "", "getCoinsStr", "()Ljava/lang/String;", "component1", "()Z", "component2", "()F", "component3", "component4", "copy", "(ZFFZ)Lcom/example/shortsky/model/VideoRewardModel;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "setShow", "(Z)V", "F", "getCoins", "setCoins", "(F)V", "getProgress", "setProgress", "getShowReceiveBtn", "setShowReceiveBtn", "Landroidx/lifecycle/MutableLiveData;", "playAnimation", "Landroidx/lifecycle/MutableLiveData;", "getPlayAnimation", "()Landroidx/lifecycle/MutableLiveData;", "setPlayAnimation", "(Landroidx/lifecycle/MutableLiveData;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoRewardModel extends AbstractC3562a {
    private float coins;
    private boolean isShow;
    private MutableLiveData<Boolean> playAnimation;
    private float progress;
    private boolean showReceiveBtn;

    public VideoRewardModel() {
        this(false, 0.0f, 0.0f, false, 15, null);
    }

    public static /* synthetic */ VideoRewardModel copy$default(VideoRewardModel videoRewardModel, boolean z3, float f5, float f10, boolean z7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z3 = videoRewardModel.isShow;
        }
        if ((i7 & 2) != 0) {
            f5 = videoRewardModel.coins;
        }
        if ((i7 & 4) != 0) {
            f10 = videoRewardModel.progress;
        }
        if ((i7 & 8) != 0) {
            z7 = videoRewardModel.showReceiveBtn;
        }
        return videoRewardModel.copy(z3, f5, f10, z7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsShow() {
        return this.isShow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowReceiveBtn() {
        return this.showReceiveBtn;
    }

    public final VideoRewardModel copy(boolean isShow, float coins, float progress, boolean showReceiveBtn) {
        return new VideoRewardModel(isShow, coins, progress, showReceiveBtn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoRewardModel)) {
            return false;
        }
        VideoRewardModel videoRewardModel = (VideoRewardModel) other;
        return this.isShow == videoRewardModel.isShow && Float.compare(this.coins, videoRewardModel.coins) == 0 && Float.compare(this.progress, videoRewardModel.progress) == 0 && this.showReceiveBtn == videoRewardModel.showReceiveBtn;
    }

    public final float getCoins() {
        return this.coins;
    }

    public final String getCoinsStr() {
        return String.valueOf((int) this.coins);
    }

    public final MutableLiveData<Boolean> getPlayAnimation() {
        return this.playAnimation;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final boolean getShowReceiveBtn() {
        return this.showReceiveBtn;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showReceiveBtn) + ((Float.hashCode(this.progress) + ((Float.hashCode(this.coins) + (Boolean.hashCode(this.isShow) * 31)) * 31)) * 31);
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public final void setCoins(float f5) {
        this.coins = f5;
    }

    public final void setPlayAnimation(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.playAnimation = mutableLiveData;
    }

    public final void setProgress(float f5) {
        this.progress = f5;
    }

    public final void setShow(boolean z3) {
        this.isShow = z3;
    }

    public final void setShowReceiveBtn(boolean z3) {
        this.showReceiveBtn = z3;
    }

    public String toString() {
        return "VideoRewardModel(isShow=" + this.isShow + ", coins=" + this.coins + ", progress=" + this.progress + ", showReceiveBtn=" + this.showReceiveBtn + ")";
    }

    public /* synthetic */ VideoRewardModel(boolean z3, float f5, float f10, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z3, (i7 & 2) != 0 ? 0.0f : f5, (i7 & 4) != 0 ? 0.0f : f10, (i7 & 8) != 0 ? false : z7);
    }

    public VideoRewardModel(boolean z3, float f5, float f10, boolean z7) {
        this.isShow = z3;
        this.coins = f5;
        this.progress = f10;
        this.showReceiveBtn = z7;
        this.playAnimation = new MutableLiveData<>(Boolean.FALSE);
    }
}
