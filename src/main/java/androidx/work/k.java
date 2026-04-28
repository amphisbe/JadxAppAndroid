package androidx.work;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f10423c;

    public k(int i7, Notification notification, int i9) {
        this.f10421a = i7;
        this.f10423c = notification;
        this.f10422b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f10421a == kVar.f10421a && this.f10422b == kVar.f10422b) {
            return this.f10423c.equals(kVar.f10423c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10423c.hashCode() + (((this.f10421a * 31) + this.f10422b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f10421a + ", mForegroundServiceType=" + this.f10422b + ", mNotification=" + this.f10423c + '}';
    }
}
