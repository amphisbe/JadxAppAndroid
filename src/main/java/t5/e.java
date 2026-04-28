package T5;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import d.C3281b;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f7591b;

    public e(f fVar, b bVar) {
        this.f7591b = fVar;
        this.f7590a = bVar;
    }

    public final void onBackCancelled() {
        if (this.f7591b.f7589a != null) {
            this.f7590a.b();
        }
    }

    public final void onBackInvoked() {
        this.f7590a.c();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.f7591b.f7589a != null) {
            this.f7590a.a(new C3281b(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.f7591b.f7589a != null) {
            this.f7590a.d(new C3281b(backEvent));
        }
    }
}
