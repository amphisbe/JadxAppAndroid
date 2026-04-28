package com.example.shortsky.model;

import android.graphics.Color;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R*\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/example/shortsky/model/SectionModel;", "Lh0/a;", "", "name", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/example/shortsky/model/SectionModel;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", AppMeasurementSdk.ConditionalUserProperty.VALUE, "checked", "Z", "getChecked", "()Z", "setChecked", "(Z)V", "getCheckedTextColor", "checkedTextColor", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSectionModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionModel.kt\ncom/example/shortsky/model/SectionModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,21:1\n470#2:22\n470#2:23\n*S KotlinDebug\n*F\n+ 1 SectionModel.kt\ncom/example/shortsky/model/SectionModel\n*L\n17#1:22\n19#1:23\n*E\n"})
public final /* data */ class SectionModel extends AbstractC3562a {
    private boolean checked;
    private final String name;

    public SectionModel(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public static /* synthetic */ SectionModel copy$default(SectionModel sectionModel, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = sectionModel.name;
        }
        return sectionModel.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final SectionModel copy(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SectionModel(name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SectionModel) && Intrinsics.areEqual(this.name, ((SectionModel) other).name);
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final int getCheckedTextColor() {
        return this.checked ? Color.parseColor("#FFFFFF") : Color.parseColor("#B7B7B7");
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public final void setChecked(boolean z3) {
        this.checked = z3;
        notifyChange();
    }

    public String toString() {
        return AbstractC4549a.g("SectionModel(name=", this.name, ")");
    }
}
