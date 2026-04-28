package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class B implements Parcelable {
    public static final Parcelable.Creator<B> CREATOR = new C0827b(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Parcelable f19384b;

    public B(Parcelable parcelable) {
        this.f19383a = "image/png";
        this.f19384b = parcelable;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i7) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f19383a);
        out.writeParcelable(this.f19384b, i7);
    }

    public B(Parcel parcel) {
        this.f19383a = parcel.readString();
        this.f19384b = parcel.readParcelable(v.a().getClassLoader());
    }
}
