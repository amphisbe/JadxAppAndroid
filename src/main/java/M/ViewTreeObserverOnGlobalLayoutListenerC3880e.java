package m;

import M.AbstractC0561e0;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import n.AbstractC3942J;
import n.AbstractC3943K;
import n.C3948P;
import n.C3951T;
import n.N0;

/* JADX INFO: renamed from: m.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC3880e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34325b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC3880e(Object obj, int i7) {
        this.f34324a = i7;
        this.f34325b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Object obj = this.f34325b;
        switch (this.f34324a) {
            case 0:
                ViewOnKeyListenerC3882g viewOnKeyListenerC3882g = (ViewOnKeyListenerC3882g) obj;
                if (viewOnKeyListenerC3882g.b()) {
                    ArrayList arrayList = viewOnKeyListenerC3882g.f34335h;
                    if (arrayList.size() > 0 && !((C3881f) arrayList.get(0)).f34326a.f34605y) {
                        View view = viewOnKeyListenerC3882g.f34340o;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((C3881f) it.next()).f34326a.show();
                            }
                        } else {
                            viewOnKeyListenerC3882g.dismiss();
                        }
                        break;
                    }
                }
                break;
            case 1:
                ViewOnKeyListenerC3874E viewOnKeyListenerC3874E = (ViewOnKeyListenerC3874E) obj;
                if (viewOnKeyListenerC3874E.b()) {
                    N0 n02 = viewOnKeyListenerC3874E.f34297h;
                    if (!n02.f34605y) {
                        View view2 = viewOnKeyListenerC3874E.f34300m;
                        if (view2 != null && view2.isShown()) {
                            n02.show();
                        } else {
                            viewOnKeyListenerC3874E.dismiss();
                        }
                    }
                }
                break;
            case 2:
                C3951T c3951t = (C3951T) obj;
                if (!c3951t.getInternalPopup().b()) {
                    c3951t.f34649f.j(AbstractC3943K.b(c3951t), AbstractC3943K.a(c3951t));
                }
                ViewTreeObserver viewTreeObserver = c3951t.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    AbstractC3942J.a(viewTreeObserver, this);
                }
                break;
            default:
                C3948P c3948p = (C3948P) obj;
                C3951T c3951t2 = c3948p.f34625G;
                c3948p.getClass();
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                if (c3951t2.isAttachedToWindow() && c3951t2.getGlobalVisibleRect(c3948p.f34623E)) {
                    c3948p.r();
                    c3948p.show();
                } else {
                    c3948p.dismiss();
                }
                break;
        }
    }
}
