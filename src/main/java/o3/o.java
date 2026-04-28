package o3;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.util.LongSparseArray;
import com.formal.shortsky.R;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LongSparseArray f35404c = new LongSparseArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet f35405d = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f35407b;

    public o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f35406a = context;
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        this.f35407b = notificationManager;
        C8.a.l(new C4.i(this, 11));
        notificationManager.createNotificationChannels(Yb.l.X(new NotificationChannel("chucker_transactions", context.getString(R.string.chucker_network_notification_category), 2)));
    }
}
