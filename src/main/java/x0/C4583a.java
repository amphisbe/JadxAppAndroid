package x0;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* JADX INFO: renamed from: x0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4583a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentFilter f38671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BroadcastReceiver f38672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f38674d;

    public C4583a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f38671a = intentFilter;
        this.f38672b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("Receiver{");
        sb2.append(this.f38672b);
        sb2.append(" filter=");
        sb2.append(this.f38671a);
        if (this.f38674d) {
            sb2.append(" DEAD");
        }
        sb2.append("}");
        return sb2.toString();
    }
}
