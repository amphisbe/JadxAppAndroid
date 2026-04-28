package X6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes3.dex */
public final class T implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y1.h f8383a;

    public T(Y1.h hVar) {
        this.f8383a = hVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        StringBuilder sb2 = new StringBuilder("Connected to SessionLifecycleService. Queue size ");
        Y1.h hVar = this.f8383a;
        sb2.append(((LinkedBlockingDeque) hVar.f8620d).size());
        Log.d("SessionLifecycleClient", sb2.toString());
        hVar.f8619c = new Messenger(iBinder);
        ArrayList arrayList = new ArrayList();
        ((LinkedBlockingDeque) hVar.f8620d).drainTo(arrayList);
        AbstractC4133C.w(AbstractC4133C.b((N9.i) hVar.f8618b), null, null, new S(hVar, arrayList, null), 3);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.d("SessionLifecycleClient", "Disconnected from SessionLifecycleService");
        Y1.h hVar = this.f8383a;
        hVar.f8619c = null;
        hVar.getClass();
    }
}
