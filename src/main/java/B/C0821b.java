package b;

import M4.l;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import o.g;
import o.q;

/* JADX INFO: renamed from: b.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0821b implements InterfaceC0823d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f10439a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f10439a;
    }

    public final boolean b(g gVar, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0823d.f10441i8);
            parcelObtain.writeStrongInterface(gVar);
            l.L(parcelObtain, bundle);
            this.f10439a.transact(13, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final boolean c(g gVar, Uri uri, Bundle bundle, ArrayList arrayList) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0823d.f10441i8);
            parcelObtain.writeStrongInterface(gVar);
            l.L(parcelObtain, uri);
            l.L(parcelObtain, bundle);
            if (arrayList == null) {
                parcelObtain.writeInt(-1);
            } else {
                int size = arrayList.size();
                parcelObtain.writeInt(size);
                for (int i7 = 0; i7 < size; i7++) {
                    l.L(parcelObtain, (Parcelable) arrayList.get(i7));
                }
            }
            this.f10439a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final boolean d(g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0823d.f10441i8);
            parcelObtain.writeStrongInterface(gVar);
            this.f10439a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final int e(g gVar, String str, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0823d.f10441i8);
            parcelObtain.writeStrongInterface(gVar);
            parcelObtain.writeString(str);
            l.L(parcelObtain, bundle);
            this.f10439a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final boolean f(g gVar, Uri uri) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0823d.f10441i8);
            parcelObtain.writeStrongInterface(gVar);
            l.L(parcelObtain, uri);
            this.f10439a.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final boolean g(g gVar, Uri uri, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0823d.f10441i8);
            parcelObtain.writeStrongInterface(gVar);
            l.L(parcelObtain, uri);
            l.L(parcelObtain, bundle);
            this.f10439a.transact(11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final boolean h(g gVar, q qVar, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0823d.f10441i8);
            parcelObtain.writeStrongInterface(gVar);
            parcelObtain.writeStrongBinder(qVar);
            l.L(parcelObtain, bundle);
            this.f10439a.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final boolean i(g gVar, int i7, Uri uri, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0823d.f10441i8);
            parcelObtain.writeStrongInterface(gVar);
            parcelObtain.writeInt(i7);
            l.L(parcelObtain, uri);
            l.L(parcelObtain, bundle);
            this.f10439a.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final boolean j() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0823d.f10441i8);
            parcelObtain.writeLong(0L);
            this.f10439a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
