package com.example.shortsky.model;

import android.graphics.Color;
import com.formal.shortsky.R;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.texturerender.TextureRenderKeys;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR*\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\u0011\u0010!\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b \u0010\fR\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\f¨\u0006$"}, d2 = {"Lcom/example/shortsky/model/SectionIndexModel;", "Lh0/a;", "", TextureRenderKeys.KEY_IS_INDEX, "", "watched", "<init>", "(IZ)V", "", "getName", "()Ljava/lang/String;", "component1", "()I", "component2", "()Z", "copy", "(IZ)Lcom/example/shortsky/model/SectionIndexModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getIndex", "Z", "getWatched", AppMeasurementSdk.ConditionalUserProperty.VALUE, "checked", "getChecked", "setChecked", "(Z)V", "getCheckedBg", "checkedBg", "getTextColor", "textColor", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSectionIndexModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionIndexModel.kt\ncom/example/shortsky/model/SectionIndexModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,36:1\n470#2:37\n*S KotlinDebug\n*F\n+ 1 SectionIndexModel.kt\ncom/example/shortsky/model/SectionIndexModel\n*L\n31#1:37\n*E\n"})
public final /* data */ class SectionIndexModel extends AbstractC3562a {
    private boolean checked;
    private final int index;
    private final boolean watched;

    public SectionIndexModel(int i7, boolean z3) {
        this.index = i7;
        this.watched = z3;
    }

    public static /* synthetic */ SectionIndexModel copy$default(SectionIndexModel sectionIndexModel, int i7, boolean z3, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = sectionIndexModel.index;
        }
        if ((i9 & 2) != 0) {
            z3 = sectionIndexModel.watched;
        }
        return sectionIndexModel.copy(i7, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getWatched() {
        return this.watched;
    }

    public final SectionIndexModel copy(int index, boolean watched) {
        return new SectionIndexModel(index, watched);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionIndexModel)) {
            return false;
        }
        SectionIndexModel sectionIndexModel = (SectionIndexModel) other;
        return this.index == sectionIndexModel.index && this.watched == sectionIndexModel.watched;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final int getCheckedBg() {
        return this.checked ? R.drawable.anthology_item_selected_bg : R.drawable.anthology_item_default_bg;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getName() {
        return String.valueOf(this.index);
    }

    public final int getTextColor() {
        if (!this.checked && this.watched) {
            return Color.parseColor("#80F0F0F0");
        }
        return -1;
    }

    public final boolean getWatched() {
        return this.watched;
    }

    public int hashCode() {
        return Boolean.hashCode(this.watched) + (Integer.hashCode(this.index) * 31);
    }

    public final void setChecked(boolean z3) {
        this.checked = z3;
        notifyChange();
    }

    public String toString() {
        return "SectionIndexModel(index=" + this.index + ", watched=" + this.watched + ")";
    }
}
