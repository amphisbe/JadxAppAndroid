package k0;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import q2.C4248e;
import q2.ViewTreeObserverOnPreDrawListenerC4251h;

/* JADX INFO: loaded from: classes.dex */
public final class n extends Lambda implements W9.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f33632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f33633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f33634h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i7, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f33631e = i7;
        this.f33632f = obj;
        this.f33633g = obj2;
        this.f33634h = obj3;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        J9.A a3;
        switch (this.f33631e) {
            case 0:
                Throwable th = (Throwable) obj;
                ((Ab.a) this.f33632f).invoke(th);
                Y1.h hVar = (Y1.h) this.f33633g;
                ((qb.j) hVar.f8620d).j(false, th);
                do {
                    Object objL = ((qb.j) hVar.f8620d).l();
                    a3 = null;
                    if (objL instanceof qb.p) {
                        objL = null;
                    }
                    J9.A a7 = J9.A.f4453a;
                    if (objL != null) {
                        ((t) this.f33634h).invoke(objL, th);
                        a3 = a7;
                    }
                } while (a3 != null);
                break;
            case 1:
                ViewTreeObserverOnPreDrawListenerC4251h viewTreeObserverOnPreDrawListenerC4251h = (ViewTreeObserverOnPreDrawListenerC4251h) this.f33634h;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f33633g;
                C4248e c4248e = (C4248e) this.f33632f;
                c4248e.getClass();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC4251h);
                } else {
                    c4248e.f36170a.getViewTreeObserver().removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC4251h);
                }
                break;
            default:
                View setOnDebounceClickListener = (View) obj;
                Intrinsics.checkNotNullParameter(setOnDebounceClickListener, "$this$setOnDebounceClickListener");
                W9.p pVar = (W9.p) ((J9.j) ((Map.Entry) this.f33632f).getValue()).f4471a;
                if (pVar == null) {
                    pVar = ((r3.d) this.f33633g).f36893n;
                }
                if (pVar != null) {
                    pVar.invoke((r3.b) this.f33634h, Integer.valueOf(setOnDebounceClickListener.getId()));
                }
                break;
        }
        return J9.A.f4453a;
    }
}
