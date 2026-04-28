package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0770k0 implements Parcelable {
    public static final Parcelable.Creator<C0770k0> CREATOR = new A5.f(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f10073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f10074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0751b[] f10075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f10078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f10079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f10080h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeStringList(this.f10073a);
        parcel.writeStringList(this.f10074b);
        parcel.writeTypedArray(this.f10075c, i7);
        parcel.writeInt(this.f10076d);
        parcel.writeString(this.f10077e);
        parcel.writeStringList(this.f10078f);
        parcel.writeTypedList(this.f10079g);
        parcel.writeTypedList(this.f10080h);
    }
}
