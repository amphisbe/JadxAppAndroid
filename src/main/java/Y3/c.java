package y3;

import J9.A;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f39304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Lifecycle.Event f39305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f39306g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LifecycleOwner lifecycleOwner, Lifecycle.Event event, f fVar) {
        super(0);
        this.f39304e = lifecycleOwner;
        this.f39305f = event;
        this.f39306g = fVar;
    }

    @Override // W9.a
    public final Object invoke() {
        this.f39304e.getLifecycle().addObserver(new b(this.f39305f, this.f39306g));
        return A.f4453a;
    }
}
