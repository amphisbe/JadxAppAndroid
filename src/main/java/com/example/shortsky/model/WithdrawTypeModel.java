package com.example.shortsky.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\rJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\rR*\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/example/shortsky/model/WithdrawTypeModel;", "Lh0/a;", "", "name", "showName", "", RewardPlus.ICON, "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lcom/example/shortsky/model/WithdrawTypeModel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getShowName", "I", "getIcon", AppMeasurementSdk.ConditionalUserProperty.VALUE, "isSelected", "Z", "()Z", "setSelected", "(Z)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawTypeModel extends AbstractC3562a {
    private final int icon;
    private boolean isSelected;
    private final String name;
    private final String showName;

    public WithdrawTypeModel(String name, String showName, int i7) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(showName, "showName");
        this.name = name;
        this.showName = showName;
        this.icon = i7;
    }

    public static /* synthetic */ WithdrawTypeModel copy$default(WithdrawTypeModel withdrawTypeModel, String str, String str2, int i7, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = withdrawTypeModel.name;
        }
        if ((i9 & 2) != 0) {
            str2 = withdrawTypeModel.showName;
        }
        if ((i9 & 4) != 0) {
            i7 = withdrawTypeModel.icon;
        }
        return withdrawTypeModel.copy(str, str2, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShowName() {
        return this.showName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    public final WithdrawTypeModel copy(String name, String showName, int icon) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(showName, "showName");
        return new WithdrawTypeModel(name, showName, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WithdrawTypeModel)) {
            return false;
        }
        WithdrawTypeModel withdrawTypeModel = (WithdrawTypeModel) other;
        return Intrinsics.areEqual(this.name, withdrawTypeModel.name) && Intrinsics.areEqual(this.showName, withdrawTypeModel.showName) && this.icon == withdrawTypeModel.icon;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getShowName() {
        return this.showName;
    }

    public int hashCode() {
        return Integer.hashCode(this.icon) + AbstractC3879d.f(this.name.hashCode() * 31, 31, this.showName);
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z3) {
        this.isSelected = z3;
        notifyChange();
    }

    public String toString() {
        String str = this.name;
        String str2 = this.showName;
        return AbstractC3879d.p(Z1.a.q("WithdrawTypeModel(name=", str, ", showName=", str2, ", icon="), this.icon, ")");
    }
}
