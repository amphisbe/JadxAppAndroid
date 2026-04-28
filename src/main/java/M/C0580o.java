package M;

import android.window.OnBackInvokedDispatcher;
import androidx.view.Lifecycle;
import androidx.view.LifecycleController;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import d.AbstractActivityC3295p;
import d.C3288i;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4150h0;

/* JADX INFO: renamed from: M.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0580o implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5545c;

    public /* synthetic */ C0580o(int i7, Object obj, Object obj2) {
        this.f5543a = i7;
        this.f5544b = obj;
        this.f5545c = obj2;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.f5543a) {
            case 0:
                C0584q c0584q = (C0584q) this.f5544b;
                c0584q.getClass();
                if (event == Lifecycle.Event.ON_DESTROY) {
                    c0584q.b((InterfaceC0585s) this.f5545c);
                }
                break;
            case 1:
                LifecycleController.observer$lambda$0((LifecycleController) this.f5544b, (InterfaceC4150h0) this.f5545c, lifecycleOwner, event);
                break;
            default:
                d.z dispatcher = (d.z) this.f5544b;
                Intrinsics.checkNotNullParameter(dispatcher, "$dispatcher");
                AbstractActivityC3295p this$0 = (AbstractActivityC3295p) this.f5545c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_CREATE) {
                    OnBackInvokedDispatcher invoker = C3288i.f30907a.a(this$0);
                    dispatcher.getClass();
                    Intrinsics.checkNotNullParameter(invoker, "invoker");
                    dispatcher.f30943e = invoker;
                    dispatcher.c(dispatcher.f30945g);
                }
                break;
        }
    }
}
