package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new C0827b(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f20197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f20198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f20199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f20200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20203g;

    public b(o oVar, o oVar2, d dVar, o oVar3, int i7) {
        Objects.requireNonNull(oVar, "start cannot be null");
        Objects.requireNonNull(oVar2, "end cannot be null");
        Objects.requireNonNull(dVar, "validator cannot be null");
        this.f20197a = oVar;
        this.f20198b = oVar2;
        this.f20200d = oVar3;
        this.f20201e = i7;
        this.f20199c = dVar;
        if (oVar3 != null && oVar.f20256a.compareTo(oVar3.f20256a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (oVar3 != null && oVar3.f20256a.compareTo(oVar2.f20256a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i7 < 0 || i7 > x.d(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f20203g = oVar.d(oVar2) + 1;
        this.f20202f = (oVar2.f20258c - oVar.f20258c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f20197a.equals(bVar.f20197a) && this.f20198b.equals(bVar.f20198b) && Objects.equals(this.f20200d, bVar.f20200d) && this.f20201e == bVar.f20201e && this.f20199c.equals(bVar.f20199c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20197a, this.f20198b, this.f20200d, Integer.valueOf(this.f20201e), this.f20199c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f20197a, 0);
        parcel.writeParcelable(this.f20198b, 0);
        parcel.writeParcelable(this.f20200d, 0);
        parcel.writeParcelable(this.f20199c, 0);
        parcel.writeInt(this.f20201e);
    }
}
