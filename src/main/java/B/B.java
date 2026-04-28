package B;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {
    public static boolean a(Notification.Action action) {
        return action.isAuthenticationRequired();
    }
}
