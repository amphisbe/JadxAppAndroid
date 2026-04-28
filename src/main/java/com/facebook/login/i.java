package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new C3017b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f19841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f19843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19844e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f19840a);
        dest.writeString(this.f19841b);
        dest.writeString(this.f19842c);
        dest.writeLong(this.f19843d);
        dest.writeLong(this.f19844e);
    }
}
