package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0753c implements Parcelable {
    public static final Parcelable.Creator<C0753c> CREATOR = new A5.f(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10006b;

    public C0753c(Parcel parcel) {
        this.f10005a = parcel.createStringArrayList();
        this.f10006b = parcel.createTypedArrayList(C0751b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeStringList(this.f10005a);
        parcel.writeTypedList(this.f10006b);
    }
}
