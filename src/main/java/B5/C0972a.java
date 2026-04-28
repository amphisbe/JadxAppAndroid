package b5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: b5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0972a implements InterfaceC0974c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f11742a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f11742a;
    }

    public final int b(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.facebook.ppml.receiver.IReceiverService");
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            if (!this.f11742a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i7 = AbstractBinderC0973b.f11743a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
