package i;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Objects;

/* JADX INFO: renamed from: i.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3663q {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, v vVar) {
        Objects.requireNonNull(vVar);
        T5.c cVar = new T5.c(vVar, 2);
        B5.b.o(obj).registerOnBackInvokedCallback(TTVideoEngineInterface.PLAYER_TIME_BASE, cVar);
        return cVar;
    }

    public static void c(Object obj, Object obj2) {
        B5.b.o(obj).unregisterOnBackInvokedCallback(B5.b.h(obj2));
    }
}
