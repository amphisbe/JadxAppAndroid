package o;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f35221b;

    public b(Context context) {
        this.f35221b = context;
    }

    @Override // o.o
    public final void onCustomTabsServiceConnected(ComponentName componentName, h hVar) {
        hVar.d();
        this.f35221b.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
