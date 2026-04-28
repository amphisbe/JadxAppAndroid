package C1;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r extends Binder implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f795a;

    public r(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f795a = multiInstanceInvalidationService;
        attachInterface(this, j.Y7);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i9) {
        String str = j.Y7;
        if (i7 >= 1 && i7 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i7 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        i callback = null;
        i callback2 = null;
        if (i7 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(i.f768X7);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof i)) {
                    h hVar = new h();
                    hVar.f767a = strongBinder;
                    callback = hVar;
                } else {
                    callback = (i) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            Intrinsics.checkNotNullParameter(callback, "callback");
            int i10 = 0;
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f795a;
                synchronized (multiInstanceInvalidationService.f10231c) {
                    try {
                        int i11 = multiInstanceInvalidationService.f10229a + 1;
                        multiInstanceInvalidationService.f10229a = i11;
                        if (multiInstanceInvalidationService.f10231c.register(callback, Integer.valueOf(i11))) {
                            multiInstanceInvalidationService.f10230b.put(Integer.valueOf(i11), string);
                            i10 = i11;
                        } else {
                            multiInstanceInvalidationService.f10229a--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i10);
        } else if (i7 == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(i.f768X7);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof i)) {
                    h hVar2 = new h();
                    hVar2.f767a = strongBinder2;
                    callback2 = hVar2;
                } else {
                    callback2 = (i) iInterfaceQueryLocalInterface2;
                }
            }
            int i12 = parcel.readInt();
            Intrinsics.checkNotNullParameter(callback2, "callback");
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f795a;
            synchronized (multiInstanceInvalidationService2.f10231c) {
                multiInstanceInvalidationService2.f10231c.unregister(callback2);
            }
            parcel2.writeNoException();
        } else {
            if (i7 != 3) {
                return super.onTransact(i7, parcel, parcel2, i9);
            }
            int i13 = parcel.readInt();
            String[] tables = parcel.createStringArray();
            Intrinsics.checkNotNullParameter(tables, "tables");
            MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.f795a;
            synchronized (multiInstanceInvalidationService3.f10231c) {
                String str2 = (String) multiInstanceInvalidationService3.f10230b.get(Integer.valueOf(i13));
                if (str2 == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                } else {
                    int iBeginBroadcast = multiInstanceInvalidationService3.f10231c.beginBroadcast();
                    for (int i14 = 0; i14 < iBeginBroadcast; i14++) {
                        try {
                            Object broadcastCookie = multiInstanceInvalidationService3.f10231c.getBroadcastCookie(i14);
                            Intrinsics.checkNotNull(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str3 = (String) multiInstanceInvalidationService3.f10230b.get(num);
                            if (i13 != iIntValue && Intrinsics.areEqual(str2, str3)) {
                                try {
                                    ((i) multiInstanceInvalidationService3.f10231c.getBroadcastItem(i14)).a(tables);
                                } catch (RemoteException e2) {
                                    Log.w("ROOM", "Error invoking a remote callback", e2);
                                }
                            }
                        } finally {
                            multiInstanceInvalidationService3.f10231c.finishBroadcast();
                        }
                    }
                }
            }
        }
        return true;
    }
}
