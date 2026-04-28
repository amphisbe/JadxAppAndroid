package o;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import b.InterfaceC0824e;

/* JADX INFO: loaded from: classes.dex */
public final class q extends Binder implements InterfaceC0824e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f35259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f35260b;

    public q(s sVar) {
        this.f35260b = sVar;
        attachInterface(this, InterfaceC0824e.f10442j8);
        this.f35259a = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i9) {
        final boolean z3;
        String str = InterfaceC0824e.f10442j8;
        if (i7 >= 1 && i7 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i7 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        Handler handler = this.f35259a;
        final s sVar = this.f35260b;
        if (i7 == 2) {
            z3 = parcel.readInt() != 0;
            final Bundle bundle = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
            final int i10 = 1;
            handler.post(new Runnable() { // from class: o.p
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            sVar.onSessionEnded(z3, bundle);
                            break;
                        default:
                            sVar.onVerticalScrollEvent(z3, bundle);
                            break;
                    }
                }
            });
        } else if (i7 == 3) {
            handler.post(new A0.j(sVar, parcel.readInt(), 8, (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null)));
        } else {
            if (i7 != 4) {
                return super.onTransact(i7, parcel, parcel2, i9);
            }
            z3 = parcel.readInt() != 0;
            final Bundle bundle2 = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
            final int i11 = 0;
            handler.post(new Runnable() { // from class: o.p
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i11) {
                        case 0:
                            sVar.onSessionEnded(z3, bundle2);
                            break;
                        default:
                            sVar.onVerticalScrollEvent(z3, bundle2);
                            break;
                    }
                }
            });
        }
        return true;
    }
}
