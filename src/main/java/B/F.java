package B;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public final class F extends L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f346b;

    @Override // B.L
    public final void v0(Y1.h hVar) {
        new Notification.BigTextStyle((Notification.Builder) hVar.f8619c).setBigContentTitle(null).bigText(this.f346b);
    }

    @Override // B.L
    public final String w0() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
