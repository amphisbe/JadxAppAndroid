package com.example.shortsky.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/model/NumProcessModel;", "", "start", "", "end", "<init>", "(II)V", "getStart", "()I", "getEnd", "getProgress", "num", "endNum", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NumProcessModel {
    private final int end;
    private final int start;

    /* JADX WARN: Illegal instructions before constructor call */
    public NumProcessModel() {
        int i7 = 0;
        this(i7, i7, 3, null);
    }

    public static /* synthetic */ NumProcessModel copy$default(NumProcessModel numProcessModel, int i7, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = numProcessModel.start;
        }
        if ((i10 & 2) != 0) {
            i9 = numProcessModel.end;
        }
        return numProcessModel.copy(i7, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    public final NumProcessModel copy(int start, int end) {
        return new NumProcessModel(start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NumProcessModel)) {
            return false;
        }
        NumProcessModel numProcessModel = (NumProcessModel) other;
        return this.start == numProcessModel.start && this.end == numProcessModel.end;
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getProgress(int num, int endNum) {
        if (num <= 0) {
            return 0;
        }
        int[] iArr = {(int) (((this.end - this.start) / endNum) * num), 10};
        int i7 = iArr[0];
        int i9 = iArr[1];
        if (i9 > i7) {
            i7 = i9;
        }
        return i7 + this.start;
    }

    public final int getStart() {
        return this.start;
    }

    public int hashCode() {
        return Integer.hashCode(this.end) + (Integer.hashCode(this.start) * 31);
    }

    public String toString() {
        return AbstractC4549a.f("NumProcessModel(start=", this.start, ", end=", this.end, ")");
    }

    public NumProcessModel(int i7, int i9) {
        this.start = i7;
        this.end = i9;
    }

    public /* synthetic */ NumProcessModel(int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? 0 : i9);
    }
}
