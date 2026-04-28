package c;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;

/* JADX INFO: renamed from: c.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1018d implements Parcelable {
    public static final Parcelable.Creator<C1018d> CREATOR = new C0827b(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1016b f11918a;

    public void a(int i7, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        synchronized (this) {
            try {
                if (this.f11918a == null) {
                    this.f11918a = new BinderC1017c(this);
                }
                parcel.writeStrongBinder(this.f11918a.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
