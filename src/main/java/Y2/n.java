package y2;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class n extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            super.run();
        } catch (Throwable th) {
            Log.e("ThreadUtils", "Request threw uncaught throwable", th);
        }
    }
}
