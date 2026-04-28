package com.example.shortsky.model;

import com.applovin.impl.N;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\\\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b'\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b(\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b)\u0010\u0013R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010-R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u0010\u001a¨\u00060"}, d2 = {"Lcom/example/shortsky/model/BottomTabModel;", "Lh0/a;", "", CampaignEx.JSON_KEY_TITLE, "", "iconNormal", "iconChecked", "textColorNormal", "textColorChecked", "", "showRedDot", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "createFragment", "<init>", "(Ljava/lang/String;IIIIZLW9/a;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "()Z", "component7", "()LW9/a;", "copy", "(Ljava/lang/String;IIIIZLW9/a;)Lcom/example/shortsky/model/BottomTabModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "I", "getIconNormal", "getIconChecked", "getTextColorNormal", "getTextColorChecked", "Z", "getShowRedDot", "setShowRedDot", "(Z)V", "LW9/a;", "getCreateFragment", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BottomTabModel extends AbstractC3562a {
    private final W9.a createFragment;
    private final int iconChecked;
    private final int iconNormal;
    private boolean showRedDot;
    private final int textColorChecked;
    private final int textColorNormal;
    private final String title;

    public /* synthetic */ BottomTabModel(String str, int i7, int i9, int i10, int i11, boolean z3, W9.a aVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i7, i9, i10, i11, (i12 & 32) != 0 ? false : z3, aVar);
    }

    public static /* synthetic */ BottomTabModel copy$default(BottomTabModel bottomTabModel, String str, int i7, int i9, int i10, int i11, boolean z3, W9.a aVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = bottomTabModel.title;
        }
        if ((i12 & 2) != 0) {
            i7 = bottomTabModel.iconNormal;
        }
        int i13 = i7;
        if ((i12 & 4) != 0) {
            i9 = bottomTabModel.iconChecked;
        }
        int i14 = i9;
        if ((i12 & 8) != 0) {
            i10 = bottomTabModel.textColorNormal;
        }
        int i15 = i10;
        if ((i12 & 16) != 0) {
            i11 = bottomTabModel.textColorChecked;
        }
        int i16 = i11;
        if ((i12 & 32) != 0) {
            z3 = bottomTabModel.showRedDot;
        }
        boolean z7 = z3;
        if ((i12 & 64) != 0) {
            aVar = bottomTabModel.createFragment;
        }
        return bottomTabModel.copy(str, i13, i14, i15, i16, z7, aVar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIconNormal() {
        return this.iconNormal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIconChecked() {
        return this.iconChecked;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTextColorNormal() {
        return this.textColorNormal;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTextColorChecked() {
        return this.textColorChecked;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowRedDot() {
        return this.showRedDot;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final W9.a getCreateFragment() {
        return this.createFragment;
    }

    public final BottomTabModel copy(String title, int iconNormal, int iconChecked, int textColorNormal, int textColorChecked, boolean showRedDot, W9.a createFragment) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(createFragment, "createFragment");
        return new BottomTabModel(title, iconNormal, iconChecked, textColorNormal, textColorChecked, showRedDot, createFragment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomTabModel)) {
            return false;
        }
        BottomTabModel bottomTabModel = (BottomTabModel) other;
        return Intrinsics.areEqual(this.title, bottomTabModel.title) && this.iconNormal == bottomTabModel.iconNormal && this.iconChecked == bottomTabModel.iconChecked && this.textColorNormal == bottomTabModel.textColorNormal && this.textColorChecked == bottomTabModel.textColorChecked && this.showRedDot == bottomTabModel.showRedDot && Intrinsics.areEqual(this.createFragment, bottomTabModel.createFragment);
    }

    public final W9.a getCreateFragment() {
        return this.createFragment;
    }

    public final int getIconChecked() {
        return this.iconChecked;
    }

    public final int getIconNormal() {
        return this.iconNormal;
    }

    public final boolean getShowRedDot() {
        return this.showRedDot;
    }

    public final int getTextColorChecked() {
        return this.textColorChecked;
    }

    public final int getTextColorNormal() {
        return this.textColorNormal;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.createFragment.hashCode() + e.b(e.a(this.textColorChecked, e.a(this.textColorNormal, e.a(this.iconChecked, e.a(this.iconNormal, this.title.hashCode() * 31, 31), 31), 31), 31), 31, this.showRedDot);
    }

    public final void setShowRedDot(boolean z3) {
        this.showRedDot = z3;
    }

    public String toString() {
        String str = this.title;
        int i7 = this.iconNormal;
        int i9 = this.iconChecked;
        int i10 = this.textColorNormal;
        int i11 = this.textColorChecked;
        boolean z3 = this.showRedDot;
        W9.a aVar = this.createFragment;
        StringBuilder sbO = N.o(i7, "BottomTabModel(title=", str, ", iconNormal=", ", iconChecked=");
        e.v(sbO, i9, ", textColorNormal=", i10, ", textColorChecked=");
        sbO.append(i11);
        sbO.append(", showRedDot=");
        sbO.append(z3);
        sbO.append(", createFragment=");
        sbO.append(aVar);
        sbO.append(")");
        return sbO.toString();
    }

    public BottomTabModel(String title, int i7, int i9, int i10, int i11, boolean z3, W9.a createFragment) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(createFragment, "createFragment");
        this.title = title;
        this.iconNormal = i7;
        this.iconChecked = i9;
        this.textColorNormal = i10;
        this.textColorChecked = i11;
        this.showRedDot = z3;
        this.createFragment = createFragment;
    }
}
