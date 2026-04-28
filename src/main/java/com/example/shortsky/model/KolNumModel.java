package com.example.shortsky.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/example/shortsky/model/KolNumModel;", "", "num", "", "processStr", "selected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getNum", "()Ljava/lang/String;", "setNum", "(Ljava/lang/String;)V", "getProcessStr", "setProcessStr", "getSelected", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class KolNumModel {
    private String num;
    private String processStr;
    private boolean selected;

    public KolNumModel() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ KolNumModel copy$default(KolNumModel kolNumModel, String str, String str2, boolean z3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = kolNumModel.num;
        }
        if ((i7 & 2) != 0) {
            str2 = kolNumModel.processStr;
        }
        if ((i7 & 4) != 0) {
            z3 = kolNumModel.selected;
        }
        return kolNumModel.copy(str, str2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNum() {
        return this.num;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProcessStr() {
        return this.processStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final KolNumModel copy(String num, String processStr, boolean selected) {
        Intrinsics.checkNotNullParameter(num, "num");
        Intrinsics.checkNotNullParameter(processStr, "processStr");
        return new KolNumModel(num, processStr, selected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KolNumModel)) {
            return false;
        }
        KolNumModel kolNumModel = (KolNumModel) other;
        return Intrinsics.areEqual(this.num, kolNumModel.num) && Intrinsics.areEqual(this.processStr, kolNumModel.processStr) && this.selected == kolNumModel.selected;
    }

    public final String getNum() {
        return this.num;
    }

    public final String getProcessStr() {
        return this.processStr;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return Boolean.hashCode(this.selected) + AbstractC3879d.f(this.num.hashCode() * 31, 31, this.processStr);
    }

    public final void setNum(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.num = str;
    }

    public final void setProcessStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.processStr = str;
    }

    public final void setSelected(boolean z3) {
        this.selected = z3;
    }

    public String toString() {
        String str = this.num;
        String str2 = this.processStr;
        boolean z3 = this.selected;
        StringBuilder sbQ = Z1.a.q("KolNumModel(num=", str, ", processStr=", str2, ", selected=");
        sbQ.append(z3);
        sbQ.append(")");
        return sbQ.toString();
    }

    public KolNumModel(String num, String processStr, boolean z3) {
        Intrinsics.checkNotNullParameter(num, "num");
        Intrinsics.checkNotNullParameter(processStr, "processStr");
        this.num = num;
        this.processStr = processStr;
        this.selected = z3;
    }

    public /* synthetic */ KolNumModel(String str, String str2, boolean z3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? false : z3);
    }
}
