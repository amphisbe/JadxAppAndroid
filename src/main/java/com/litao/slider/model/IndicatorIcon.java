package com.litao.slider.model;

import android.graphics.drawable.Drawable;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/litao/slider/model/IndicatorIcon;", "", RewardPlus.ICON, "Landroid/graphics/drawable/Drawable;", "size", "", "tintColor", "(Landroid/graphics/drawable/Drawable;II)V", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "getSize", "()I", "setSize", "(I)V", "getTintColor", "setTintColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "slider-effect_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IndicatorIcon {
    private Drawable icon;
    private int size;
    private int tintColor;

    public IndicatorIcon(Drawable drawable, int i7, int i9) {
        this.icon = drawable;
        this.size = i7;
        this.tintColor = i9;
    }

    public static /* synthetic */ IndicatorIcon copy$default(IndicatorIcon indicatorIcon, Drawable drawable, int i7, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            drawable = indicatorIcon.icon;
        }
        if ((i10 & 2) != 0) {
            i7 = indicatorIcon.size;
        }
        if ((i10 & 4) != 0) {
            i9 = indicatorIcon.tintColor;
        }
        return indicatorIcon.copy(drawable, i7, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTintColor() {
        return this.tintColor;
    }

    public final IndicatorIcon copy(Drawable icon, int size, int tintColor) {
        return new IndicatorIcon(icon, size, tintColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndicatorIcon)) {
            return false;
        }
        IndicatorIcon indicatorIcon = (IndicatorIcon) other;
        return Intrinsics.areEqual(this.icon, indicatorIcon.icon) && this.size == indicatorIcon.size && this.tintColor == indicatorIcon.tintColor;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getTintColor() {
        return this.tintColor;
    }

    public int hashCode() {
        Drawable drawable = this.icon;
        return Integer.hashCode(this.tintColor) + e.a(this.size, (drawable == null ? 0 : drawable.hashCode()) * 31, 31);
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
    }

    public final void setSize(int i7) {
        this.size = i7;
    }

    public final void setTintColor(int i7) {
        this.tintColor = i7;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IndicatorIcon(icon=");
        sb2.append(this.icon);
        sb2.append(", size=");
        sb2.append(this.size);
        sb2.append(", tintColor=");
        return e.h(sb2, this.tintColor, ')');
    }

    public /* synthetic */ IndicatorIcon(Drawable drawable, int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, i7, (i10 & 4) != 0 ? -1 : i9);
    }
}
