package com.google.android.material.appbar;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC3419b;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends AbstractC3419b {
    public static final Parcelable.Creator<d> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f20077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20078e;

    public d(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f20074a = parcel.readByte() != 0;
        this.f20075b = parcel.readByte() != 0;
        this.f20076c = parcel.readInt();
        this.f20077d = parcel.readFloat();
        this.f20078e = parcel.readByte() != 0;
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeByte(this.f20074a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f20075b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f20076c);
        parcel.writeFloat(this.f20077d);
        parcel.writeByte(this.f20078e ? (byte) 1 : (byte) 0);
    }
}
