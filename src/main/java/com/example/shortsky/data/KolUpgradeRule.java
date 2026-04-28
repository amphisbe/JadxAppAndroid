package com.example.shortsky.data;

import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u0005¨\u0006\u001d"}, d2 = {"Lcom/example/shortsky/data/KolUpgradeRule;", "Landroid/os/Parcelable;", "", "regCount", "<init>", "(I)V", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "copy", "(I)Lcom/example/shortsky/data/KolUpgradeRule;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getRegCount", "setRegCount", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class KolUpgradeRule implements Parcelable {
    public static final Parcelable.Creator<KolUpgradeRule> CREATOR = new Creator();

    @InterfaceC0981b("reg_count")
    private int regCount;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<KolUpgradeRule> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final KolUpgradeRule createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new KolUpgradeRule(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final KolUpgradeRule[] newArray(int i7) {
            return new KolUpgradeRule[i7];
        }
    }

    public KolUpgradeRule() {
        this(0, 1, null);
    }

    public static /* synthetic */ KolUpgradeRule copy$default(KolUpgradeRule kolUpgradeRule, int i7, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = kolUpgradeRule.regCount;
        }
        return kolUpgradeRule.copy(i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRegCount() {
        return this.regCount;
    }

    public final KolUpgradeRule copy(int regCount) {
        return new KolUpgradeRule(regCount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof KolUpgradeRule) && this.regCount == ((KolUpgradeRule) other).regCount;
    }

    public final int getRegCount() {
        return this.regCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.regCount);
    }

    public final void setRegCount(int i7) {
        this.regCount = i7;
    }

    public String toString() {
        return AbstractC4549a.e(this.regCount, "KolUpgradeRule(regCount=", ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.regCount);
    }

    public KolUpgradeRule(int i7) {
        this.regCount = i7;
    }

    public /* synthetic */ KolUpgradeRule(int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7);
    }
}
