package w6;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static void a(W9.a aVar, W9.a aVar2) {
        if (((Boolean) aVar.invoke()).booleanValue()) {
            return;
        }
        String str = (String) aVar2.invoke();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }
}
