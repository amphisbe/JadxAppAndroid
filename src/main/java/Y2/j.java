package y2;

import android.app.NotificationChannel;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f39276b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NotificationChannel f39277a;

    static {
        String packageName = AbstractC4667b.d().getPackageName();
        String packageName2 = AbstractC4667b.d().getPackageName();
        j jVar = new j();
        jVar.f39277a = new NotificationChannel(packageName, packageName2, 3);
        f39276b = jVar;
    }
}
