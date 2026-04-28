package B;

import android.app.NotificationManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class V {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static int b(NotificationManager notificationManager) {
        return notificationManager.getImportance();
    }
}
