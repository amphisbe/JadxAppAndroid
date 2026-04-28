package A7;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f246a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f247b;

    public d(e eVar) {
        this.f247b = eVar.f248g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f246a) {
            case 0:
                this.f247b.destroy();
                break;
            case 1:
                this.f247b.destroy();
                break;
            default:
                this.f247b.destroy();
                break;
        }
    }

    public d(K7.c cVar) {
        this.f247b = cVar.f4737g;
    }

    public d(U7.b bVar) {
        this.f247b = bVar.f7844g;
    }
}
