package d6;

import M.AbstractC0561e0;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import java.util.WeakHashMap;
import m.ViewOnKeyListenerC3874E;
import m.ViewOnKeyListenerC3882g;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31077b;

    public /* synthetic */ l(Object obj, int i7) {
        this.f31076a = i7;
        this.f31077b = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f31076a) {
            case 0:
                m mVar = (m) this.f31077b;
                if (mVar.f31096u != null && (accessibilityManager = mVar.f31095t) != null) {
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    if (mVar.isAttachedToWindow()) {
                        accessibilityManager.addTouchExplorationStateChangeListener(new N.b(mVar.f31096u));
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f31076a) {
            case 0:
                m mVar = (m) this.f31077b;
                com.ss.ttvideoengine.strategy.f fVar = mVar.f31096u;
                if (fVar != null && (accessibilityManager = mVar.f31095t) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new N.b(fVar));
                    break;
                }
                break;
            case 1:
                ViewOnKeyListenerC3882g viewOnKeyListenerC3882g = (ViewOnKeyListenerC3882g) this.f31077b;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC3882g.f34349x;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC3882g.f34349x = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC3882g.f34349x.removeGlobalOnLayoutListener(viewOnKeyListenerC3882g.f34336i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                ViewOnKeyListenerC3874E viewOnKeyListenerC3874E = (ViewOnKeyListenerC3874E) this.f31077b;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC3874E.f34302o;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC3874E.f34302o = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC3874E.f34302o.removeGlobalOnLayoutListener(viewOnKeyListenerC3874E.f34298i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
