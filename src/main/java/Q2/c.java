package Q2;

import Za.J;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.facebook.internal.C2997d;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f6662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2997d f6665e = new C2997d(this, 3);

    public c(Context context, J j) {
        this.f6661a = context.getApplicationContext();
        this.f6662b = j;
    }

    public static boolean i(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        X2.g.c(connectivityManager, "Argument must not be null");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e2);
            }
            return true;
        }
    }

    @Override // Q2.g
    public final void onDestroy() {
    }

    @Override // Q2.g
    public final void onStart() {
        if (this.f6664d) {
            return;
        }
        Context context = this.f6661a;
        this.f6663c = i(context);
        try {
            context.registerReceiver(this.f6665e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f6664d = true;
        } catch (SecurityException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e2);
            }
        }
    }

    @Override // Q2.g
    public final void onStop() {
        if (this.f6664d) {
            this.f6661a.unregisterReceiver(this.f6665e);
            this.f6664d = false;
        }
    }
}
