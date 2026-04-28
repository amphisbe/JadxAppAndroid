package B;

import android.app.Notification;

/* JADX INFO: renamed from: B.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0347y {
    public static int a(Notification notification) {
        return notification.getBadgeIconType();
    }

    public static String b(Notification notification) {
        return notification.getChannelId();
    }

    public static int c(Notification notification) {
        return notification.getGroupAlertBehavior();
    }

    public static CharSequence d(Notification notification) {
        return notification.getSettingsText();
    }

    public static String e(Notification notification) {
        return notification.getShortcutId();
    }

    public static long f(Notification notification) {
        return notification.getTimeoutAfter();
    }
}
