package o;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f35223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f35224c;

    public /* synthetic */ c(g gVar, Bundle bundle, int i7) {
        this.f35222a = i7;
        this.f35224c = gVar;
        this.f35223b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35222a) {
            case 0:
                this.f35224c.f35242b.onUnminimized(this.f35223b);
                break;
            case 1:
                this.f35224c.f35242b.onMessageChannelReady(this.f35223b);
                break;
            case 2:
                this.f35224c.f35242b.onWarmupCompleted(this.f35223b);
                break;
            default:
                this.f35224c.f35242b.onMinimized(this.f35223b);
                break;
        }
    }
}
