package o;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import b.AbstractBinderC0822c;
import b.C0821b;
import b.InterfaceC0823d;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements ServiceConnection {
    private Context mApplicationContext;

    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, h hVar);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0823d interfaceC0823d;
        if (this.mApplicationContext == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        int i7 = AbstractBinderC0822c.f10440a;
        if (iBinder == null) {
            interfaceC0823d = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC0823d.f10441i8);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0823d)) {
                C0821b c0821b = new C0821b();
                c0821b.f10439a = iBinder;
                interfaceC0823d = c0821b;
            } else {
                interfaceC0823d = (InterfaceC0823d) iInterfaceQueryLocalInterface;
            }
        }
        onCustomTabsServiceConnected(componentName, new n(interfaceC0823d, componentName, this.mApplicationContext));
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context;
    }
}
