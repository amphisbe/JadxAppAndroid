package B;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.HashMap;

/* JADX INFO: renamed from: B.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC0340q extends Service {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f412c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f413d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JobServiceEngineC0338o f414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AsyncTaskC0337n f415b;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        JobServiceEngineC0338o jobServiceEngineC0338o = this.f414a;
        if (jobServiceEngineC0338o != null) {
            return jobServiceEngineC0338o.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f414a = new JobServiceEngineC0338o(this);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i9) {
        return 2;
    }
}
