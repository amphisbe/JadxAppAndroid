package com.example.shortsky.model;

import com.formal.shortsky.R;
import com.mbridge.msdk.video.bt.component.e;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014JB\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000eJ\u001a\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010&R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010#\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010&R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010#\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010&¨\u0006+"}, d2 = {"Lcom/example/shortsky/model/ClassifyTabModel;", "Lh0/a;", "", "id", "", "name", "", "checked", "showMore", "openMore", "<init>", "(JLjava/lang/String;ZZZ)V", "", "getBackground", "()I", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "component5", "copy", "(JLjava/lang/String;ZZZ)Lcom/example/shortsky/model/ClassifyTabModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/String;", "getName", "Z", "getChecked", "setChecked", "(Z)V", "getShowMore", "setShowMore", "getOpenMore", "setOpenMore", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ClassifyTabModel extends AbstractC3562a {
    private boolean checked;
    private final long id;
    private final String name;
    private boolean openMore;
    private boolean showMore;

    public /* synthetic */ ClassifyTabModel(long j, String str, boolean z3, boolean z7, boolean z10, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i7 & 4) != 0 ? false : z3, (i7 & 8) != 0 ? false : z7, (i7 & 16) != 0 ? false : z10);
    }

    public static /* synthetic */ ClassifyTabModel copy$default(ClassifyTabModel classifyTabModel, long j, String str, boolean z3, boolean z7, boolean z10, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j = classifyTabModel.id;
        }
        long j9 = j;
        if ((i7 & 2) != 0) {
            str = classifyTabModel.name;
        }
        String str2 = str;
        if ((i7 & 4) != 0) {
            z3 = classifyTabModel.checked;
        }
        boolean z11 = z3;
        if ((i7 & 8) != 0) {
            z7 = classifyTabModel.showMore;
        }
        boolean z12 = z7;
        if ((i7 & 16) != 0) {
            z10 = classifyTabModel.openMore;
        }
        return classifyTabModel.copy(j9, str2, z11, z12, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowMore() {
        return this.showMore;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getOpenMore() {
        return this.openMore;
    }

    public final ClassifyTabModel copy(long id, String name, boolean checked, boolean showMore, boolean openMore) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ClassifyTabModel(id, name, checked, showMore, openMore);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassifyTabModel)) {
            return false;
        }
        ClassifyTabModel classifyTabModel = (ClassifyTabModel) other;
        return this.id == classifyTabModel.id && Intrinsics.areEqual(this.name, classifyTabModel.name) && this.checked == classifyTabModel.checked && this.showMore == classifyTabModel.showMore && this.openMore == classifyTabModel.openMore;
    }

    public final int getBackground() {
        return this.checked ? R.drawable.classify_tab_selected_bg : R.drawable.classify_tab_default_bg;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getOpenMore() {
        return this.openMore;
    }

    public final boolean getShowMore() {
        return this.showMore;
    }

    public int hashCode() {
        return Boolean.hashCode(this.openMore) + e.b(e.b(AbstractC3879d.f(Long.hashCode(this.id) * 31, 31, this.name), 31, this.checked), 31, this.showMore);
    }

    public final void setChecked(boolean z3) {
        this.checked = z3;
    }

    public final void setOpenMore(boolean z3) {
        this.openMore = z3;
    }

    public final void setShowMore(boolean z3) {
        this.showMore = z3;
    }

    public String toString() {
        return "ClassifyTabModel(id=" + this.id + ", name=" + this.name + ", checked=" + this.checked + ", showMore=" + this.showMore + ", openMore=" + this.openMore + ")";
    }

    public ClassifyTabModel(long j, String name, boolean z3, boolean z7, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.name = name;
        this.checked = z3;
        this.showMore = z7;
        this.openMore = z10;
    }
}
