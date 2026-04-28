package F0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: renamed from: F0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0454a extends BroadcastReceiver implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f2745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0455b f2747c;

    public RunnableC0454a(C0455b c0455b, Handler handler, T t10) {
        this.f2747c = c0455b;
        this.f2746b = handler;
        this.f2745a = t10;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f2746b.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f2747c.f2749b) {
            this.f2745a.f2706a.K0(-1, 3, false);
        }
    }
}
