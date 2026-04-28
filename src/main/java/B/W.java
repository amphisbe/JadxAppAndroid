package B;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f371b;

    static {
        new HashSet();
    }

    public W(Context context) {
        this.f370a = context;
        this.f371b = (NotificationManager) context.getSystemService("notification");
    }
}
