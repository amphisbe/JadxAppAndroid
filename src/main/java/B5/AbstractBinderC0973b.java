package b5;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: b5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC0973b extends Binder implements InterfaceC0974c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11743a = 0;

    public static InterfaceC0974c b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.ppml.receiver.IReceiverService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC0974c)) {
            return (InterfaceC0974c) iInterfaceQueryLocalInterface;
        }
        C0972a c0972a = new C0972a();
        c0972a.f11742a = iBinder;
        return c0972a;
    }
}
