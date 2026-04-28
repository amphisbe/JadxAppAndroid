package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0755d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10010c;

    public /* synthetic */ RunnableC0755d(int i7, Object obj, Object obj2) {
        this.f10008a = i7;
        this.f10009b = obj;
        this.f10010c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10008a) {
            case 0:
                C0780s this$0 = (C0780s) this.f10009b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                I0 operation = (I0) this.f10010c;
                Intrinsics.checkNotNullParameter(operation, "$operation");
                this$0.a(operation);
                break;
            default:
                C0779q this$02 = (C0779q) this.f10009b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                ViewGroup container = (ViewGroup) this.f10010c;
                Intrinsics.checkNotNullParameter(container, "$container");
                Iterator it = this$02.f10116c.iterator();
                while (it.hasNext()) {
                    I0 i02 = ((r) it.next()).f10081a;
                    View view = i02.f9932c.getView();
                    if (view != null) {
                        i02.f9930a.a(view, container);
                    }
                }
                break;
        }
    }
}
