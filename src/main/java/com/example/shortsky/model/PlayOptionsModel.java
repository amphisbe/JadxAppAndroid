package com.example.shortsky.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0005\u0010\u000bR*\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/example/shortsky/model/PlayOptionsModel;", "Lh0/a;", "", "name", "", "isShowVip", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/example/shortsky/model/PlayOptionsModel;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "Z", AppMeasurementSdk.ConditionalUserProperty.VALUE, "checked", "getChecked", "setChecked", "(Z)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PlayOptionsModel extends AbstractC3562a {
    private boolean checked;
    private final boolean isShowVip;
    private final String name;

    public /* synthetic */ PlayOptionsModel(String str, boolean z3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? false : z3);
    }

    public static /* synthetic */ PlayOptionsModel copy$default(PlayOptionsModel playOptionsModel, String str, boolean z3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = playOptionsModel.name;
        }
        if ((i7 & 2) != 0) {
            z3 = playOptionsModel.isShowVip;
        }
        return playOptionsModel.copy(str, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsShowVip() {
        return this.isShowVip;
    }

    public final PlayOptionsModel copy(String name, boolean isShowVip) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PlayOptionsModel(name, isShowVip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayOptionsModel)) {
            return false;
        }
        PlayOptionsModel playOptionsModel = (PlayOptionsModel) other;
        return Intrinsics.areEqual(this.name, playOptionsModel.name) && this.isShowVip == playOptionsModel.isShowVip;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isShowVip) + (this.name.hashCode() * 31);
    }

    public final boolean isShowVip() {
        return this.isShowVip;
    }

    public final void setChecked(boolean z3) {
        this.checked = z3;
        notifyChange();
    }

    public String toString() {
        return "PlayOptionsModel(name=" + this.name + ", isShowVip=" + this.isShowVip + ")";
    }

    public PlayOptionsModel(String name, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.isShowVip = z3;
    }
}
