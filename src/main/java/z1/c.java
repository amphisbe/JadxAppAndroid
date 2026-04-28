package Z1;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.work.impl.foreground.SystemForegroundService;
import o.g;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8745a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Parcelable f8748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8749e;

    public c(SystemForegroundService systemForegroundService, int i7, Notification notification, int i9) {
        this.f8749e = systemForegroundService;
        this.f8746b = i7;
        this.f8748d = notification;
        this.f8747c = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8745a) {
            case 0:
                int i7 = Build.VERSION.SDK_INT;
                Notification notification = (Notification) this.f8748d;
                int i9 = this.f8746b;
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.f8749e;
                if (i7 < 29) {
                    systemForegroundService.startForeground(i9, notification);
                } else {
                    systemForegroundService.startForeground(i9, notification, this.f8747c);
                }
                break;
            default:
                ((g) this.f8749e).f35242b.onActivityResized(this.f8746b, this.f8747c, (Bundle) this.f8748d);
                break;
        }
    }

    public c(g gVar, int i7, int i9, Bundle bundle) {
        this.f8749e = gVar;
        this.f8746b = i7;
        this.f8747c = i9;
        this.f8748d = bundle;
    }
}
