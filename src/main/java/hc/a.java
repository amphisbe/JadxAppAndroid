package hc;

import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Handler.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f32945c = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f32947b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f32946a = new Handler(Looper.getMainLooper(), this);

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        FragmentManager fragmentManager = (FragmentManager) message.obj;
        b bVar = (b) fragmentManager.findFragmentByTag("io.pag.manager");
        boolean zIsDestroyed = fragmentManager.isDestroyed();
        HashMap map = this.f32947b;
        if (zIsDestroyed) {
            Log.w("Lifecycle", "Parent was destroyed before our Fragment could be added.");
        } else if (bVar != map.get(fragmentManager)) {
            Log.w("Lifecycle", "adding Fragment failed.");
        }
        map.remove(fragmentManager);
        return true;
    }
}
