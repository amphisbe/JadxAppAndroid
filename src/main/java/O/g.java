package o;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import b.InterfaceC0820a;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Binder implements InterfaceC0820a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f35241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC4089a f35242b;

    public g(AbstractC4089a abstractC4089a) {
        this.f35242b = abstractC4089a;
        attachInterface(this, InterfaceC0820a.f10438h8);
        this.f35241a = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i9) {
        String str = InterfaceC0820a.f10438h8;
        if (i7 >= 1 && i7 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i7 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        Handler handler = this.f35241a;
        AbstractC4089a abstractC4089a = this.f35242b;
        switch (i7) {
            case 2:
                int i10 = parcel.readInt();
                Bundle bundle = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new I5.a(this, i10, bundle, 4));
                }
                return true;
            case 3:
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new d(this, string, bundle2, 0));
                }
                return true;
            case 4:
                Bundle bundle3 = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new c(this, bundle3, 1));
                }
                parcel2.writeNoException();
                return true;
            case 5:
                String string2 = parcel.readString();
                Bundle bundle4 = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new d(this, string2, bundle4, 1));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                int i11 = parcel.readInt();
                Uri uri = (Uri) J4.i.a(parcel, Uri.CREATOR);
                boolean z3 = parcel.readInt() != 0;
                Bundle bundle5 = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new e(this, i11, uri, z3, bundle5));
                }
                return true;
            case 7:
                Bundle bundleExtraCallbackWithResult = abstractC4089a == null ? null : abstractC4089a.extraCallbackWithResult(parcel.readString(), (Bundle) J4.i.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                if (bundleExtraCallbackWithResult != null) {
                    parcel2.writeInt(1);
                    bundleExtraCallbackWithResult.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 8:
                int i12 = parcel.readInt();
                int i13 = parcel.readInt();
                Bundle bundle6 = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new Z1.c(this, i12, i13, bundle6));
                }
                return true;
            case 9:
                Bundle bundle7 = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new c(this, bundle7, 2));
                }
                return true;
            case 10:
                int i14 = parcel.readInt();
                int i15 = parcel.readInt();
                int i16 = parcel.readInt();
                int i17 = parcel.readInt();
                int i18 = parcel.readInt();
                Bundle bundle8 = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new f(this, i14, i15, i16, i17, i18, bundle8));
                }
                return true;
            case 11:
                Bundle bundle9 = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new c(this, bundle9, 3));
                }
                return true;
            case 12:
                Bundle bundle10 = (Bundle) J4.i.a(parcel, Bundle.CREATOR);
                if (abstractC4089a != null) {
                    handler.post(new c(this, bundle10, 0));
                }
                return true;
            default:
                return super.onTransact(i7, parcel, parcel2, i9);
        }
    }
}
