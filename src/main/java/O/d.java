package o;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f35227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f35228d;

    public /* synthetic */ d(g gVar, String str, Bundle bundle, int i7) {
        this.f35225a = i7;
        this.f35228d = gVar;
        this.f35226b = str;
        this.f35227c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35225a) {
            case 0:
                this.f35228d.f35242b.extraCallback(this.f35226b, this.f35227c);
                break;
            default:
                this.f35228d.f35242b.onPostMessage(this.f35226b, this.f35227c);
                break;
        }
    }
}
