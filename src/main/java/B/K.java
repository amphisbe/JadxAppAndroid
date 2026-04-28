package B;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f354a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IconCompat f361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f362i;
    public L k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bundle f364m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f365n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f366o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Notification f367p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f368q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f355b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f356c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f357d = new ArrayList();
    public final boolean j = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f363l = false;

    public K(Context context, String str) {
        Notification notification = new Notification();
        this.f367p = notification;
        this.f354a = context;
        this.f365n = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f362i = 0;
        this.f368q = new ArrayList();
        this.f366o = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final Notification a() {
        Bundle extras;
        Y1.h hVar = new Y1.h(this);
        K k = (K) hVar.f8620d;
        L l9 = k.k;
        if (l9 != null) {
            l9.v0(hVar);
        }
        Notification notificationBuild = ((Notification.Builder) hVar.f8619c).build();
        if (l9 != null) {
            k.k.getClass();
        }
        if (l9 != null && (extras = NotificationCompat.getExtras(notificationBuild)) != null) {
            extras.putString(NotificationCompat.EXTRA_COMPAT_TEMPLATE, l9.w0());
        }
        return notificationBuild;
    }

    public final void c(L l9) {
        if (this.k != l9) {
            this.k = l9;
            if (((K) l9.f369a) != this) {
                l9.f369a = this;
                c(l9);
            }
        }
    }
}
