package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: androidx.fragment.app.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0773m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10083b;

    public /* synthetic */ RunnableC0773m(Object obj, int i7) {
        this.f10082a = i7;
        this.f10083b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10082a) {
            case 0:
                Ref.ObjectRef seekCancelLambda = (Ref.ObjectRef) this.f10083b;
                Intrinsics.checkNotNullParameter(seekCancelLambda, "$seekCancelLambda");
                W9.a aVar = (W9.a) seekCancelLambda.element;
                if (aVar != null) {
                    aVar.invoke();
                    return;
                }
                return;
            case 1:
                ArrayList transitioningViews = (ArrayList) this.f10083b;
                Intrinsics.checkNotNullParameter(transitioningViews, "$transitioningViews");
                w0.a(4, transitioningViews);
                return;
            case 2:
                C0779q this$0 = (C0779q) this.f10083b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Transition for all operations has completed");
                }
                Iterator it = this$0.f10116c.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).f10081a.c(this$0);
                }
                return;
            case 3:
                ((Fragment) this.f10083b).lambda$performCreateView$0();
                return;
            default:
                Iterator it2 = ((AbstractC0766i0) this.f10083b).f10058n.iterator();
                if (it2.hasNext()) {
                    AbstractC4549a.o(it2.next());
                    throw null;
                }
                return;
        }
    }
}
