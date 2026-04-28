package androidx.transition;

import android.view.ViewGroup;
import com.formal.shortsky.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0797a f10235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f10236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f10237c;

    static {
        C0797a c0797a = new C0797a();
        c0797a.f10241b = false;
        c0797a.f(new C0803g(2));
        c0797a.f(new C0801e());
        c0797a.f(new C0803g(1));
        f10235a = c0797a;
        f10236b = new ThreadLocal();
        f10237c = new ArrayList();
    }

    public static void a(ViewGroup viewGroup, x xVar) {
        ArrayList arrayList = f10237c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (xVar == null) {
            xVar = f10235a;
        }
        x xVarMo12clone = xVar.mo12clone();
        c(viewGroup, xVarMo12clone);
        viewGroup.setTag(R.id.transition_current_scene, null);
        if (xVarMo12clone != null) {
            A a3 = new A();
            a3.f10233a = xVarMo12clone;
            a3.f10234b = viewGroup;
            viewGroup.addOnAttachStateChangeListener(a3);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(a3);
        }
    }

    public static r.e b() {
        r.e eVar;
        ThreadLocal threadLocal = f10236b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (eVar = (r.e) weakReference.get()) != null) {
            return eVar;
        }
        r.e eVar2 = new r.e();
        threadLocal.set(new WeakReference(eVar2));
        return eVar2;
    }

    public static void c(ViewGroup viewGroup, x xVar) {
        ArrayList arrayList = (ArrayList) b().getOrDefault(viewGroup, null);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((x) it.next()).pause(viewGroup);
            }
        }
        if (xVar != null) {
            xVar.captureValues(viewGroup, true);
        }
        AbstractC4549a.o(viewGroup.getTag(R.id.transition_current_scene));
    }
}
