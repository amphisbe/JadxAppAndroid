package androidx.fragment.app;

import M.AbstractC0561e0;
import M.AbstractC0569i0;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import d.C3281b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: androidx.fragment.app.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0779q extends H0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I0 f10117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I0 f10118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D0 f10119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f10120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f10121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f10122i;
    public final r.e j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f10123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final r.e f10124m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final r.e f10125n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f10126o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final I.e f10127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f10128q;

    public C0779q(ArrayList transitionInfos, I0 i02, I0 i03, D0 transitionImpl, Object obj, ArrayList sharedElementFirstOutViews, ArrayList sharedElementLastInViews, r.e sharedElementNameMapping, ArrayList enteringNames, ArrayList exitingNames, r.e firstOutViews, r.e lastInViews, boolean z3) {
        Intrinsics.checkNotNullParameter(transitionInfos, "transitionInfos");
        Intrinsics.checkNotNullParameter(transitionImpl, "transitionImpl");
        Intrinsics.checkNotNullParameter(sharedElementFirstOutViews, "sharedElementFirstOutViews");
        Intrinsics.checkNotNullParameter(sharedElementLastInViews, "sharedElementLastInViews");
        Intrinsics.checkNotNullParameter(sharedElementNameMapping, "sharedElementNameMapping");
        Intrinsics.checkNotNullParameter(enteringNames, "enteringNames");
        Intrinsics.checkNotNullParameter(exitingNames, "exitingNames");
        Intrinsics.checkNotNullParameter(firstOutViews, "firstOutViews");
        Intrinsics.checkNotNullParameter(lastInViews, "lastInViews");
        this.f10116c = transitionInfos;
        this.f10117d = i02;
        this.f10118e = i03;
        this.f10119f = transitionImpl;
        this.f10120g = obj;
        this.f10121h = sharedElementFirstOutViews;
        this.f10122i = sharedElementLastInViews;
        this.j = sharedElementNameMapping;
        this.k = enteringNames;
        this.f10123l = exitingNames;
        this.f10124m = firstOutViews;
        this.f10125n = lastInViews;
        this.f10126o = z3;
        this.f10127p = new I.e();
    }

    public static void f(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (AbstractC0569i0.b(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View child = viewGroup.getChildAt(i7);
            if (child.getVisibility() == 0) {
                Intrinsics.checkNotNullExpressionValue(child, "child");
                f(child, arrayList);
            }
        }
    }

    @Override // androidx.fragment.app.H0
    public final boolean a() {
        Object obj;
        Object obj2;
        D0 d02 = this.f10119f;
        if (d02.l()) {
            ArrayList<r> arrayList = this.f10116c;
            if (!arrayList.isEmpty()) {
                for (r rVar : arrayList) {
                    if (Build.VERSION.SDK_INT < 34 || (obj2 = rVar.f10130b) == null || !d02.m(obj2)) {
                        break;
                    }
                }
                obj = this.f10120g;
                if (obj != null) {
                }
                return true;
            }
            obj = this.f10120g;
            if (obj != null || d02.m(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.H0
    public final void b(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f10127p.c();
    }

    @Override // androidx.fragment.app.H0
    public final void c(ViewGroup container) {
        Object obj;
        Intrinsics.checkNotNullParameter(container, "container");
        boolean zIsLaidOut = container.isLaidOut();
        ArrayList<r> arrayList = this.f10116c;
        if (!zIsLaidOut) {
            for (r rVar : arrayList) {
                I0 i02 = rVar.f10081a;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Completing operation " + i02);
                }
                rVar.f10081a.c(this);
            }
            return;
        }
        Object obj2 = this.f10128q;
        D0 d02 = this.f10119f;
        I0 i03 = this.f10118e;
        I0 i04 = this.f10117d;
        if (obj2 != null) {
            Intrinsics.checkNotNull(obj2);
            d02.c(obj2);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ending execution of operations from " + i04 + " to " + i03);
                return;
            }
            return;
        }
        J9.j jVarG = g(container, i03, i04);
        ArrayList arrayList2 = (ArrayList) jVarG.f4471a;
        ArrayList arrayList3 = new ArrayList(K9.q.k0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(((r) it.next()).f10081a);
        }
        Iterator it2 = arrayList3.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            obj = jVarG.f4472b;
            if (!zHasNext) {
                break;
            }
            I0 i05 = (I0) it2.next();
            d02.u(i05.f9932c, obj, this.f10127p, new RunnableC0775n(i05, this, 1));
        }
        i(arrayList2, container, new C0777o(this, container, obj));
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Completed executing operations from " + i04 + " to " + i03);
        }
    }

    @Override // androidx.fragment.app.H0
    public final void d(C3281b backEvent, ViewGroup container) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        Intrinsics.checkNotNullParameter(container, "container");
        Object obj = this.f10128q;
        if (obj != null) {
            this.f10119f.r(obj, backEvent.f30898c);
        }
    }

    @Override // androidx.fragment.app.H0
    public final void e(ViewGroup container) {
        Object obj;
        Intrinsics.checkNotNullParameter(container, "container");
        boolean zIsLaidOut = container.isLaidOut();
        ArrayList arrayList = this.f10116c;
        if (!zIsLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                I0 i02 = ((r) it.next()).f10081a;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + i02);
                }
            }
            return;
        }
        boolean zH = h();
        I0 i03 = this.f10118e;
        I0 i04 = this.f10117d;
        if (zH && (obj = this.f10120g) != null && !a()) {
            Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + i04 + " and " + i03 + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
        }
        if (!a() || !h()) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        J9.j jVarG = g(container, i03, i04);
        ArrayList arrayList2 = (ArrayList) jVarG.f4471a;
        ArrayList arrayList3 = new ArrayList(K9.q.k0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((r) it2.next()).f10081a);
        }
        Iterator it3 = arrayList3.iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            Object obj2 = jVarG.f4472b;
            if (!zHasNext) {
                i(arrayList2, container, new C0778p(this, container, obj2, objectRef));
                return;
            }
            I0 i05 = (I0) it3.next();
            RunnableC0773m runnableC0773m = new RunnableC0773m(objectRef, 0);
            Fragment fragment = i05.f9932c;
            this.f10119f.v(obj2, this.f10127p, runnableC0773m, new RunnableC0775n(i05, this, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0233 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final J9.j g(android.view.ViewGroup r29, androidx.fragment.app.I0 r30, androidx.fragment.app.I0 r31) {
        /*
            Method dump skipped, instruction units count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0779q.g(android.view.ViewGroup, androidx.fragment.app.I0, androidx.fragment.app.I0):J9.j");
    }

    public final boolean h() {
        ArrayList arrayList = this.f10116c;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((r) it.next()).f10081a.f9932c.mTransitioning) {
                return false;
            }
        }
        return true;
    }

    public final void i(ArrayList arrayList, ViewGroup viewGroup, W9.a aVar) {
        w0.a(4, arrayList);
        D0 d02 = this.f10119f;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f10122i;
        int size = arrayList3.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) arrayList3.get(i7);
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            arrayList2.add(M.S.k(view));
            M.S.v(view, null);
        }
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 2);
        ArrayList arrayList4 = this.f10121h;
        if (zIsLoggable) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            for (Object sharedElementFirstOutViews : arrayList4) {
                Intrinsics.checkNotNullExpressionValue(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                View view2 = (View) sharedElementFirstOutViews;
                StringBuilder sb2 = new StringBuilder("View: ");
                sb2.append(view2);
                sb2.append(" Name: ");
                WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                sb2.append(M.S.k(view2));
                Log.v("FragmentManager", sb2.toString());
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            for (Object sharedElementLastInViews : arrayList3) {
                Intrinsics.checkNotNullExpressionValue(sharedElementLastInViews, "sharedElementLastInViews");
                View view3 = (View) sharedElementLastInViews;
                StringBuilder sb3 = new StringBuilder("View: ");
                sb3.append(view3);
                sb3.append(" Name: ");
                WeakHashMap weakHashMap3 = AbstractC0561e0.f5514a;
                sb3.append(M.S.k(view3));
                Log.v("FragmentManager", sb3.toString());
            }
        }
        aVar.invoke();
        int size2 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i9 = 0; i9 < size2; i9++) {
            View view4 = (View) arrayList4.get(i9);
            WeakHashMap weakHashMap4 = AbstractC0561e0.f5514a;
            String strK = M.S.k(view4);
            arrayList5.add(strK);
            if (strK != null) {
                M.S.v(view4, null);
                String str = (String) this.j.getOrDefault(strK, null);
                int i10 = 0;
                while (true) {
                    if (i10 >= size2) {
                        break;
                    }
                    if (str.equals(arrayList2.get(i10))) {
                        M.S.v((View) arrayList3.get(i10), strK);
                        break;
                    }
                    i10++;
                }
            }
        }
        M.C.a(viewGroup, new C0(size2, arrayList3, arrayList2, arrayList4, arrayList5));
        w0.a(0, arrayList);
        d02.x(this.f10120g, arrayList4, arrayList3);
    }
}
