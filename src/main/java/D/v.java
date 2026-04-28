package d;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W9.l f30928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W9.l f30929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ W9.a f30930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W9.a f30931d;

    public v(W9.l lVar, W9.l lVar2, W9.a aVar, W9.a aVar2) {
        this.f30928a = lVar;
        this.f30929b = lVar2;
        this.f30930c = aVar;
        this.f30931d = aVar2;
    }

    public final void onBackCancelled() {
        this.f30931d.invoke();
    }

    public final void onBackInvoked() {
        this.f30930c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        this.f30929b.invoke(new C3281b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        this.f30928a.invoke(new C3281b(backEvent));
    }
}
