package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class A implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f10233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f10234b;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewGroup viewGroup = this.f10234b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = B.f10237c;
        ViewGroup viewGroup2 = this.f10234b;
        if (!arrayList.remove(viewGroup2)) {
            return true;
        }
        r.e eVarB = B.b();
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = (ArrayList) eVarB.getOrDefault(viewGroup2, null);
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            eVarB.put(viewGroup2, arrayList3);
        } else if (arrayList3.size() > 0) {
            arrayList2 = new ArrayList(arrayList3);
        }
        x xVar = this.f10233a;
        arrayList3.add(xVar);
        xVar.addListener(new z(this, eVarB));
        xVar.captureValues(viewGroup2, false);
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((x) it.next()).resume(viewGroup2);
            }
        }
        xVar.playTransition(viewGroup2);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f10234b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = B.f10237c;
        ViewGroup viewGroup2 = this.f10234b;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) B.b().getOrDefault(viewGroup2, null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((x) it.next()).resume(viewGroup2);
            }
        }
        this.f10233a.clearValues(true);
    }
}
