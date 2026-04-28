package o;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.RemoteException;
import b.C0821b;
import b.InterfaceC0823d;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35261a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0823d f35262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f35263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ComponentName f35264d;

    public r(InterfaceC0823d interfaceC0823d, g gVar, ComponentName componentName) {
        this.f35262b = interfaceC0823d;
        this.f35263c = gVar;
        this.f35264d = componentName;
    }

    public final Bundle a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        return bundle2;
    }

    public final void b(String str) {
        Bundle bundleA = a(null);
        synchronized (this.f35261a) {
            try {
                try {
                    ((C0821b) this.f35262b).e(this.f35263c, str, bundleA);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
