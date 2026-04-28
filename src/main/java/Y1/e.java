package Y1;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.work.r;

/* JADX INFO: loaded from: classes.dex */
public final class e extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8610b;

    public /* synthetic */ e(Object obj, int i7) {
        this.f8609a = i7;
        this.f8610b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f8609a) {
            case 1:
                a2.f.f((a2.f) this.f8610b, network, true);
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f8609a) {
            case 0:
                r.c().a(f.f8611i, "Network capabilities changed: " + networkCapabilities, new Throwable[0]);
                f fVar = (f) this.f8610b;
                fVar.c(fVar.f());
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f8609a) {
            case 0:
                r.c().a(f.f8611i, "Network connection lost", new Throwable[0]);
                f fVar = (f) this.f8610b;
                fVar.c(fVar.f());
                break;
            default:
                a2.f.f((a2.f) this.f8610b, network, false);
                break;
        }
    }
}
