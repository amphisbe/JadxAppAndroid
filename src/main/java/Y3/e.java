package y3;

import J9.A;
import W9.l;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends Lambda implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Lifecycle.Event f39309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f39310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Lifecycle.Event event, f fVar) {
        super(1);
        this.f39309e = event;
        this.f39310f = fVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new d(this.f39309e, this.f39310f));
        }
        return A.f4453a;
    }
}
