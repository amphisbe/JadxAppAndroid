package androidx.fragment.app;

import B.C0341s;
import M.InterfaceC0576m;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.ViewModelStoreOwner;
import com.formal.shortsky.R;
import d.InterfaceC3279A;
import d.InterfaceC3282c;
import f.C3417h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import r6.C4350b;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: androidx.fragment.app.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0766i0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0752b0 f10032A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C4350b f10033B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C3417h f10034C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public C3417h f10035D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public C3417h f10036E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public ArrayDeque f10037F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f10038G;
    public boolean H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f10039I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f10040J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f10041K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ArrayList f10042L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ArrayList f10043M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public ArrayList f10044N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public C0774m0 f10045O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final RunnableC0781t f10046P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10048b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f10051e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d.z f10053g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f10058n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final O f10059o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f10060p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final X f10061q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final X f10062r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final X f10063s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final X f10064t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0750a0 f10065u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10066v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public T f10067w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Q f10068x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Fragment f10069y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Fragment f10070z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10047a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t0 f10049c = new t0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f10050d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V f10052f = new V(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0749a f10054h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10055i = false;
    public final Z j = new Z(this);
    public final AtomicInteger k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f10056l = Z1.a.s();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f10057m = Z1.a.s();

    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.fragment.app.X] */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.fragment.app.X] */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.fragment.app.X] */
    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.fragment.app.X] */
    public AbstractC0766i0() {
        Collections.synchronizedMap(new HashMap());
        this.f10058n = new ArrayList();
        this.f10059o = new O(this);
        this.f10060p = new CopyOnWriteArrayList();
        final int i7 = 0;
        this.f10061q = new L.a(this) { // from class: androidx.fragment.app.X

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC0766i0 f9980b;

            {
                this.f9980b = this;
            }

            @Override // L.a
            public final void accept(Object obj) {
                switch (i7) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0766i0 abstractC0766i0 = this.f9980b;
                        if (abstractC0766i0.M()) {
                            abstractC0766i0.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0766i0 abstractC0766i02 = this.f9980b;
                        if (abstractC0766i02.M() && num.intValue() == 80) {
                            abstractC0766i02.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0341s c0341s = (C0341s) obj;
                        AbstractC0766i0 abstractC0766i03 = this.f9980b;
                        if (abstractC0766i03.M()) {
                            abstractC0766i03.n(c0341s.f416a, false);
                        }
                        break;
                    default:
                        B.b0 b0Var = (B.b0) obj;
                        AbstractC0766i0 abstractC0766i04 = this.f9980b;
                        if (abstractC0766i04.M()) {
                            abstractC0766i04.s(b0Var.f380a, false);
                        }
                        break;
                }
            }
        };
        final int i9 = 1;
        this.f10062r = new L.a(this) { // from class: androidx.fragment.app.X

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC0766i0 f9980b;

            {
                this.f9980b = this;
            }

            @Override // L.a
            public final void accept(Object obj) {
                switch (i9) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0766i0 abstractC0766i0 = this.f9980b;
                        if (abstractC0766i0.M()) {
                            abstractC0766i0.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0766i0 abstractC0766i02 = this.f9980b;
                        if (abstractC0766i02.M() && num.intValue() == 80) {
                            abstractC0766i02.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0341s c0341s = (C0341s) obj;
                        AbstractC0766i0 abstractC0766i03 = this.f9980b;
                        if (abstractC0766i03.M()) {
                            abstractC0766i03.n(c0341s.f416a, false);
                        }
                        break;
                    default:
                        B.b0 b0Var = (B.b0) obj;
                        AbstractC0766i0 abstractC0766i04 = this.f9980b;
                        if (abstractC0766i04.M()) {
                            abstractC0766i04.s(b0Var.f380a, false);
                        }
                        break;
                }
            }
        };
        final int i10 = 2;
        this.f10063s = new L.a(this) { // from class: androidx.fragment.app.X

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC0766i0 f9980b;

            {
                this.f9980b = this;
            }

            @Override // L.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0766i0 abstractC0766i0 = this.f9980b;
                        if (abstractC0766i0.M()) {
                            abstractC0766i0.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0766i0 abstractC0766i02 = this.f9980b;
                        if (abstractC0766i02.M() && num.intValue() == 80) {
                            abstractC0766i02.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0341s c0341s = (C0341s) obj;
                        AbstractC0766i0 abstractC0766i03 = this.f9980b;
                        if (abstractC0766i03.M()) {
                            abstractC0766i03.n(c0341s.f416a, false);
                        }
                        break;
                    default:
                        B.b0 b0Var = (B.b0) obj;
                        AbstractC0766i0 abstractC0766i04 = this.f9980b;
                        if (abstractC0766i04.M()) {
                            abstractC0766i04.s(b0Var.f380a, false);
                        }
                        break;
                }
            }
        };
        final int i11 = 3;
        this.f10064t = new L.a(this) { // from class: androidx.fragment.app.X

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC0766i0 f9980b;

            {
                this.f9980b = this;
            }

            @Override // L.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0766i0 abstractC0766i0 = this.f9980b;
                        if (abstractC0766i0.M()) {
                            abstractC0766i0.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0766i0 abstractC0766i02 = this.f9980b;
                        if (abstractC0766i02.M() && num.intValue() == 80) {
                            abstractC0766i02.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0341s c0341s = (C0341s) obj;
                        AbstractC0766i0 abstractC0766i03 = this.f9980b;
                        if (abstractC0766i03.M()) {
                            abstractC0766i03.n(c0341s.f416a, false);
                        }
                        break;
                    default:
                        B.b0 b0Var = (B.b0) obj;
                        AbstractC0766i0 abstractC0766i04 = this.f9980b;
                        if (abstractC0766i04.M()) {
                            abstractC0766i04.s(b0Var.f380a, false);
                        }
                        break;
                }
            }
        };
        this.f10065u = new C0750a0(this);
        this.f10066v = -1;
        this.f10032A = new C0752b0(this);
        this.f10033B = new C4350b();
        this.f10037F = new ArrayDeque();
        this.f10046P = new RunnableC0781t(this, 2);
    }

    public static HashSet F(C0749a c0749a) {
        HashSet hashSet = new HashSet();
        for (int i7 = 0; i7 < c0749a.f10162a.size(); i7++) {
            Fragment fragment = ((u0) c0749a.f10162a.get(i7)).f10153b;
            if (fragment != null && c0749a.f10168g) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public static boolean L(Fragment fragment) {
        if (!fragment.mHasMenu || !fragment.mMenuVisible) {
            boolean zL = false;
            for (Fragment fragment2 : fragment.mChildFragmentManager.f10049c.e()) {
                if (fragment2 != null) {
                    zL = L(fragment2);
                }
                if (zL) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean N(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        AbstractC0766i0 abstractC0766i0 = fragment.mFragmentManager;
        return fragment.equals(abstractC0766i0.f10070z) && N(abstractC0766i0.f10069y);
    }

    public static void g0(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final void A(C0749a c0749a, boolean z3) {
        if (z3 && (this.f10067w == null || this.f10040J)) {
            return;
        }
        y(z3);
        C0749a c0749a2 = this.f10054h;
        if (c0749a2 != null) {
            c0749a2.f9988r = false;
            c0749a2.f();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f10054h + " as part of execSingleAction for action " + c0749a);
            }
            this.f10054h.h(false, false);
            this.f10054h.a(this.f10042L, this.f10043M);
            Iterator it = this.f10054h.f10162a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((u0) it.next()).f10153b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f10054h = null;
        }
        c0749a.a(this.f10042L, this.f10043M);
        this.f10048b = true;
        try {
            X(this.f10042L, this.f10043M);
            d();
            i0();
            boolean z7 = this.f10041K;
            t0 t0Var = this.f10049c;
            if (z7) {
                this.f10041K = false;
                for (r0 r0Var : t0Var.d()) {
                    Fragment fragment2 = r0Var.f10135c;
                    if (fragment2.mDeferStart) {
                        if (this.f10048b) {
                            this.f10041K = true;
                        } else {
                            fragment2.mDeferStart = false;
                            r0Var.k();
                        }
                    }
                }
            }
            t0Var.f10148b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0224 A[PHI: r14
  0x0224: PHI (r14v9 int) = (r14v8 int), (r14v10 int) binds: [B:103:0x0214, B:108:0x0220] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B(java.util.ArrayList r24, java.util.ArrayList r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 1322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.AbstractC0766i0.B(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    public final Fragment C(int i7) {
        t0 t0Var = this.f10049c;
        ArrayList arrayList = t0Var.f10147a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i7) {
                return fragment;
            }
        }
        for (r0 r0Var : t0Var.f10148b.values()) {
            if (r0Var != null) {
                Fragment fragment2 = r0Var.f10135c;
                if (fragment2.mFragmentId == i7) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment D(String str) {
        t0 t0Var = this.f10049c;
        if (str != null) {
            ArrayList arrayList = t0Var.f10147a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) arrayList.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (r0 r0Var : t0Var.f10148b.values()) {
                if (r0Var != null) {
                    Fragment fragment2 = r0Var.f10135c;
                    if (str.equals(fragment2.mTag)) {
                        return fragment2;
                    }
                }
            }
        } else {
            t0Var.getClass();
        }
        return null;
    }

    public final void E() {
        for (M0 m02 : e()) {
            if (m02.f9961f) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                m02.f9961f = false;
                m02.i();
            }
        }
    }

    public final Fragment G(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentB = this.f10049c.b(string);
        if (fragmentB != null) {
            return fragmentB;
        }
        h0(new IllegalStateException(AbstractC4549a.h("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw null;
    }

    public final ViewGroup H(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f10068x.c()) {
            View viewB = this.f10068x.b(fragment.mContainerId);
            if (viewB instanceof ViewGroup) {
                return (ViewGroup) viewB;
            }
        }
        return null;
    }

    public final C0752b0 I() {
        Fragment fragment = this.f10069y;
        return fragment != null ? fragment.mFragmentManager.I() : this.f10032A;
    }

    public final C4350b J() {
        Fragment fragment = this.f10069y;
        return fragment != null ? fragment.mFragmentManager.J() : this.f10033B;
    }

    public final void K(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        f0(fragment);
    }

    public final boolean M() {
        Fragment fragment = this.f10069y;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f10069y.getParentFragmentManager().M();
    }

    public final boolean O() {
        return this.H || this.f10039I;
    }

    public final void P(int i7, boolean z3) {
        HashMap map;
        T t10;
        if (this.f10067w == null && i7 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z3 || i7 != this.f10066v) {
            this.f10066v = i7;
            t0 t0Var = this.f10049c;
            Iterator it = t0Var.f10147a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = t0Var.f10148b;
                if (!zHasNext) {
                    break;
                }
                r0 r0Var = (r0) map.get(((Fragment) it.next()).mWho);
                if (r0Var != null) {
                    r0Var.k();
                }
            }
            for (r0 r0Var2 : map.values()) {
                if (r0Var2 != null) {
                    r0Var2.k();
                    Fragment fragment = r0Var2.f10135c;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !t0Var.f10149c.containsKey(fragment.mWho)) {
                            t0Var.i(r0Var2.n(), fragment.mWho);
                        }
                        t0Var.h(r0Var2);
                    }
                }
            }
            for (r0 r0Var3 : t0Var.d()) {
                Fragment fragment2 = r0Var3.f10135c;
                if (fragment2.mDeferStart) {
                    if (this.f10048b) {
                        this.f10041K = true;
                    } else {
                        fragment2.mDeferStart = false;
                        r0Var3.k();
                    }
                }
            }
            if (this.f10038G && (t10 = this.f10067w) != null && this.f10066v == 7) {
                ((M) t10).f9955e.invalidateMenu();
                this.f10038G = false;
            }
        }
    }

    public final void Q() {
        if (this.f10067w == null) {
            return;
        }
        this.H = false;
        this.f10039I = false;
        this.f10045O.f10090f = false;
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final boolean R() {
        return S(-1, 0);
    }

    public final boolean S(int i7, int i9) {
        z(false);
        y(true);
        Fragment fragment = this.f10070z;
        if (fragment != null && i7 < 0 && fragment.getChildFragmentManager().R()) {
            return true;
        }
        boolean zT = T(this.f10042L, this.f10043M, i7, i9);
        if (zT) {
            this.f10048b = true;
            try {
                X(this.f10042L, this.f10043M);
            } finally {
                d();
            }
        }
        i0();
        boolean z3 = this.f10041K;
        t0 t0Var = this.f10049c;
        if (z3) {
            this.f10041K = false;
            for (r0 r0Var : t0Var.d()) {
                Fragment fragment2 = r0Var.f10135c;
                if (fragment2.mDeferStart) {
                    if (this.f10048b) {
                        this.f10041K = true;
                    } else {
                        fragment2.mDeferStart = false;
                        r0Var.k();
                    }
                }
            }
        }
        t0Var.f10148b.values().removeAll(Collections.singleton(null));
        return zT;
    }

    public final boolean T(ArrayList arrayList, ArrayList arrayList2, int i7, int i9) {
        boolean z3 = (i9 & 1) != 0;
        int size = -1;
        if (!this.f10050d.isEmpty()) {
            if (i7 < 0) {
                size = z3 ? 0 : this.f10050d.size() - 1;
            } else {
                int size2 = this.f10050d.size() - 1;
                while (size2 >= 0) {
                    C0749a c0749a = (C0749a) this.f10050d.get(size2);
                    if (i7 >= 0 && i7 == c0749a.f9989s) {
                        break;
                    }
                    size2--;
                }
                if (size2 >= 0) {
                    if (z3) {
                        while (size2 > 0) {
                            C0749a c0749a2 = (C0749a) this.f10050d.get(size2 - 1);
                            if (i7 < 0 || i7 != c0749a2.f9989s) {
                                break;
                            }
                            size2--;
                        }
                    } else if (size2 != this.f10050d.size() - 1) {
                        size2++;
                    }
                    size = size2;
                } else {
                    size = size2;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.f10050d.size() - 1; size3 >= size; size3--) {
            arrayList.add((C0749a) this.f10050d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void U(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
        } else {
            h0(new IllegalStateException(Z1.a.k("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void V(com.facebook.appevents.n cb, boolean z3) {
        O o9 = this.f10059o;
        o9.getClass();
        Intrinsics.checkNotNullParameter(cb, "cb");
        ((CopyOnWriteArrayList) o9.f9963b).add(new W(cb, z3));
    }

    public final void W(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        t0 t0Var = this.f10049c;
        synchronized (t0Var.f10147a) {
            t0Var.f10147a.remove(fragment);
        }
        fragment.mAdded = false;
        if (L(fragment)) {
            this.f10038G = true;
        }
        fragment.mRemoving = true;
        f0(fragment);
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i7 = 0;
        int i9 = 0;
        while (i7 < size) {
            if (!((C0749a) arrayList.get(i7)).f10174o) {
                if (i9 != i7) {
                    B(arrayList, arrayList2, i9, i7);
                }
                i9 = i7 + 1;
                if (((Boolean) arrayList2.get(i7)).booleanValue()) {
                    while (i9 < size && ((Boolean) arrayList2.get(i9)).booleanValue() && !((C0749a) arrayList.get(i9)).f10174o) {
                        i9++;
                    }
                }
                B(arrayList, arrayList2, i7, i9);
                i7 = i9 - 1;
            }
            i7++;
        }
        if (i9 != size) {
            B(arrayList, arrayList2, i9, size);
        }
    }

    public final void Y(Bundle bundle) {
        int i7;
        O o9;
        int i9;
        r0 r0Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f10067w.f9971b.getClassLoader());
                this.f10057m.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f10067w.f9971b.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        t0 t0Var = this.f10049c;
        HashMap map2 = t0Var.f10149c;
        map2.clear();
        map2.putAll(map);
        C0770k0 c0770k0 = (C0770k0) bundle.getParcelable("state");
        if (c0770k0 == null) {
            return;
        }
        HashMap map3 = t0Var.f10148b;
        map3.clear();
        Iterator it = c0770k0.f10073a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i7 = 2;
            o9 = this.f10059o;
            if (!zHasNext) {
                break;
            }
            Bundle bundleI = t0Var.i(null, (String) it.next());
            if (bundleI != null) {
                Fragment fragment = (Fragment) this.f10045O.f10085a.get(((o0) bundleI.getParcelable("state")).f10099b);
                if (fragment != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    r0Var = new r0(o9, t0Var, fragment, bundleI);
                } else {
                    r0Var = new r0(this.f10059o, this.f10049c, this.f10067w.f9971b.getClassLoader(), I(), bundleI);
                }
                Fragment fragment2 = r0Var.f10135c;
                fragment2.mSavedFragmentState = bundleI;
                fragment2.mFragmentManager = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.mWho + "): " + fragment2);
                }
                r0Var.l(this.f10067w.f9971b.getClassLoader());
                t0Var.g(r0Var);
                r0Var.f10137e = this.f10066v;
            }
        }
        C0774m0 c0774m0 = this.f10045O;
        c0774m0.getClass();
        for (Fragment fragment3 : new ArrayList(c0774m0.f10085a.values())) {
            if (map3.get(fragment3.mWho) == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + c0770k0.f10073a);
                }
                this.f10045O.e(fragment3);
                fragment3.mFragmentManager = this;
                r0 r0Var2 = new r0(o9, t0Var, fragment3);
                r0Var2.f10137e = 1;
                r0Var2.k();
                fragment3.mRemoving = true;
                r0Var2.k();
            }
        }
        ArrayList<String> arrayList = c0770k0.f10074b;
        t0Var.f10147a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                Fragment fragmentB = t0Var.b(str3);
                if (fragmentB == null) {
                    throw new IllegalStateException(AbstractC4549a.g("No instantiated fragment for (", str3, ")"));
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + fragmentB);
                }
                t0Var.a(fragmentB);
            }
        }
        if (c0770k0.f10075c != null) {
            this.f10050d = new ArrayList(c0770k0.f10075c.length);
            int i10 = 0;
            while (true) {
                C0751b[] c0751bArr = c0770k0.f10075c;
                if (i10 >= c0751bArr.length) {
                    break;
                }
                C0751b c0751b = c0751bArr[i10];
                c0751b.getClass();
                C0749a c0749a = new C0749a(this);
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    int[] iArr = c0751b.f9991a;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    u0 u0Var = new u0();
                    int i13 = i11 + 1;
                    u0Var.f10152a = iArr[i11];
                    if (Log.isLoggable("FragmentManager", i7)) {
                        Log.v("FragmentManager", "Instantiate " + c0749a + " op #" + i12 + " base fragment #" + iArr[i13]);
                    }
                    u0Var.f10159h = Lifecycle.State.values()[c0751b.f9993c[i12]];
                    u0Var.f10160i = Lifecycle.State.values()[c0751b.f9994d[i12]];
                    int i14 = i11 + 2;
                    u0Var.f10154c = iArr[i13] != 0;
                    int i15 = iArr[i14];
                    u0Var.f10155d = i15;
                    int i16 = iArr[i11 + 3];
                    u0Var.f10156e = i16;
                    int i17 = i11 + 5;
                    int i18 = iArr[i11 + 4];
                    u0Var.f10157f = i18;
                    i11 += 6;
                    int i19 = iArr[i17];
                    u0Var.f10158g = i19;
                    c0749a.f10163b = i15;
                    c0749a.f10164c = i16;
                    c0749a.f10165d = i18;
                    c0749a.f10166e = i19;
                    c0749a.b(u0Var);
                    i12++;
                    i7 = 2;
                }
                c0749a.f10167f = c0751b.f9995e;
                c0749a.f10169h = c0751b.f9996f;
                c0749a.f10168g = true;
                c0749a.f10170i = c0751b.f9998h;
                c0749a.j = c0751b.f9999i;
                c0749a.k = c0751b.j;
                c0749a.f10171l = c0751b.k;
                c0749a.f10172m = c0751b.f10000l;
                c0749a.f10173n = c0751b.f10001m;
                c0749a.f10174o = c0751b.f10002n;
                c0749a.f9989s = c0751b.f9997g;
                int i20 = 0;
                while (true) {
                    ArrayList arrayList2 = c0751b.f9992b;
                    if (i20 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = (String) arrayList2.get(i20);
                    if (str4 != null) {
                        ((u0) c0749a.f10162a.get(i20)).f10153b = t0Var.b(str4);
                    }
                    i20++;
                }
                c0749a.e(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder sbQ = AbstractC3879d.q(i10, "restoreAllState: back stack #", " (index ");
                    sbQ.append(c0749a.f9989s);
                    sbQ.append("): ");
                    sbQ.append(c0749a);
                    Log.v("FragmentManager", sbQ.toString());
                    PrintWriter printWriter = new PrintWriter(new F0());
                    c0749a.i("  ", printWriter, false);
                    printWriter.close();
                }
                this.f10050d.add(c0749a);
                i10++;
                i7 = 2;
            }
            i9 = 0;
        } else {
            i9 = 0;
            this.f10050d = new ArrayList();
        }
        this.k.set(c0770k0.f10076d);
        String str5 = c0770k0.f10077e;
        if (str5 != null) {
            Fragment fragmentB2 = t0Var.b(str5);
            this.f10070z = fragmentB2;
            r(fragmentB2);
        }
        ArrayList arrayList3 = c0770k0.f10078f;
        if (arrayList3 != null) {
            for (int i21 = i9; i21 < arrayList3.size(); i21++) {
                this.f10056l.put((String) arrayList3.get(i21), (C0753c) c0770k0.f10079g.get(i21));
            }
        }
        this.f10037F = new ArrayDeque(c0770k0.f10080h);
    }

    public final Bundle Z() {
        ArrayList arrayList;
        C0751b[] c0751bArr;
        Bundle bundle = new Bundle();
        E();
        w();
        z(true);
        this.H = true;
        this.f10045O.f10090f = true;
        t0 t0Var = this.f10049c;
        t0Var.getClass();
        HashMap map = t0Var.f10148b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (r0 r0Var : map.values()) {
            if (r0Var != null) {
                Fragment fragment = r0Var.f10135c;
                t0Var.i(r0Var.n(), fragment.mWho);
                arrayList2.add(fragment.mWho);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragment.mSavedFragmentState);
                }
            }
        }
        HashMap map2 = this.f10049c.f10149c;
        if (!map2.isEmpty()) {
            t0 t0Var2 = this.f10049c;
            synchronized (t0Var2.f10147a) {
                try {
                    if (t0Var2.f10147a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(t0Var2.f10147a.size());
                        for (Fragment fragment2 : t0Var2.f10147a) {
                            arrayList.add(fragment2.mWho);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment2.mWho + "): " + fragment2);
                            }
                        }
                    }
                } finally {
                }
            }
            int size = this.f10050d.size();
            if (size > 0) {
                c0751bArr = new C0751b[size];
                for (int i7 = 0; i7 < size; i7++) {
                    c0751bArr[i7] = new C0751b((C0749a) this.f10050d.get(i7));
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sbQ = AbstractC3879d.q(i7, "saveAllState: adding back stack #", ": ");
                        sbQ.append(this.f10050d.get(i7));
                        Log.v("FragmentManager", sbQ.toString());
                    }
                }
            } else {
                c0751bArr = null;
            }
            C0770k0 c0770k0 = new C0770k0();
            c0770k0.f10077e = null;
            ArrayList arrayList3 = new ArrayList();
            c0770k0.f10078f = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            c0770k0.f10079g = arrayList4;
            c0770k0.f10073a = arrayList2;
            c0770k0.f10074b = arrayList;
            c0770k0.f10075c = c0751bArr;
            c0770k0.f10076d = this.k.get();
            Fragment fragment3 = this.f10070z;
            if (fragment3 != null) {
                c0770k0.f10077e = fragment3.mWho;
            }
            arrayList3.addAll(this.f10056l.keySet());
            arrayList4.addAll(this.f10056l.values());
            c0770k0.f10080h = new ArrayList(this.f10037F);
            bundle.putParcelable("state", c0770k0);
            for (String str : this.f10057m.keySet()) {
                bundle.putBundle(Z1.a.l("result_", str), (Bundle) this.f10057m.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(Z1.a.l("fragment_", str2), (Bundle) map2.get(str2));
            }
        } else if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    public final r0 a(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            t0.d.c(fragment, str);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        r0 r0VarG = g(fragment);
        fragment.mFragmentManager = this;
        t0 t0Var = this.f10049c;
        t0Var.g(r0VarG);
        if (!fragment.mDetached) {
            t0Var.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (L(fragment)) {
                this.f10038G = true;
            }
        }
        return r0VarG;
    }

    public final I a0(Fragment fragment) {
        r0 r0Var = (r0) this.f10049c.f10148b.get(fragment.mWho);
        if (r0Var != null) {
            Fragment fragment2 = r0Var.f10135c;
            if (fragment2.equals(fragment)) {
                if (fragment2.mState > -1) {
                    return new I(r0Var.n());
                }
                return null;
            }
        }
        h0(new IllegalStateException(Z1.a.k("Fragment ", fragment, " is not currently in the FragmentManager")));
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(T t10, Q q10, Fragment fragment) {
        int i7 = 1;
        int i9 = 0;
        if (this.f10067w != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f10067w = t10;
        this.f10068x = q10;
        this.f10069y = fragment;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f10060p;
        if (fragment != null) {
            copyOnWriteArrayList.add(new C0754c0(fragment));
        } else if (t10 instanceof InterfaceC0776n0) {
            copyOnWriteArrayList.add((InterfaceC0776n0) t10);
        }
        if (this.f10069y != null) {
            i0();
        }
        if (t10 instanceof InterfaceC3279A) {
            InterfaceC3279A interfaceC3279A = (InterfaceC3279A) t10;
            d.z onBackPressedDispatcher = interfaceC3279A.getOnBackPressedDispatcher();
            this.f10053g = onBackPressedDispatcher;
            LifecycleOwner owner = interfaceC3279A;
            if (fragment != null) {
                owner = fragment;
            }
            onBackPressedDispatcher.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            Z onBackPressedCallback = this.j;
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            Lifecycle lifecycle = owner.getLifecycle();
            if (lifecycle.getState() != Lifecycle.State.DESTROYED) {
                d.x cancellable = new d.x(onBackPressedDispatcher, lifecycle, onBackPressedCallback);
                onBackPressedCallback.getClass();
                Intrinsics.checkNotNullParameter(cancellable, "cancellable");
                onBackPressedCallback.f9984b.add(cancellable);
                onBackPressedDispatcher.d();
                onBackPressedCallback.f9985c = new Gb.k(0, onBackPressedDispatcher, d.z.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 2);
            }
        }
        if (fragment != null) {
            C0774m0 c0774m0 = fragment.mFragmentManager.f10045O;
            HashMap map = c0774m0.f10086b;
            C0774m0 c0774m02 = (C0774m0) map.get(fragment.mWho);
            if (c0774m02 == null) {
                c0774m02 = new C0774m0(c0774m0.f10088d);
                map.put(fragment.mWho, c0774m02);
            }
            this.f10045O = c0774m02;
        } else if (t10 instanceof ViewModelStoreOwner) {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) t10).getViewModelStore();
            C0772l0 c0772l0 = C0774m0.f10084g;
            this.f10045O = (C0774m0) new ViewModelProvider(viewModelStore, C0774m0.f10084g).get(C0774m0.class);
        } else {
            this.f10045O = new C0774m0(false);
        }
        this.f10045O.f10090f = O();
        this.f10049c.f10150d = this.f10045O;
        Object obj = this.f10067w;
        if ((obj instanceof F1.g) && fragment == null) {
            F1.e savedStateRegistry = ((F1.g) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new J(this, i7));
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                Y(bundleA);
            }
        }
        Object obj2 = this.f10067w;
        if (obj2 instanceof f.j) {
            f.i activityResultRegistry = ((f.j) obj2).getActivityResultRegistry();
            String strL = Z1.a.l("FragmentManager:", fragment != null ? com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), fragment.mWho, ":") : "");
            this.f10034C = activityResultRegistry.d(AbstractC3879d.m(strL, "StartActivityForResult"), new C0756d0(3), new Y(this, i7));
            this.f10035D = activityResultRegistry.d(AbstractC3879d.m(strL, "StartIntentSenderForResult"), new C0756d0(i9), new Y(this, 2));
            this.f10036E = activityResultRegistry.d(AbstractC3879d.m(strL, "RequestPermissions"), new C0756d0(i7), new Y(this, i9));
        }
        Object obj3 = this.f10067w;
        if (obj3 instanceof C.n) {
            ((C.n) obj3).addOnConfigurationChangedListener(this.f10061q);
        }
        Object obj4 = this.f10067w;
        if (obj4 instanceof C.o) {
            ((C.o) obj4).addOnTrimMemoryListener(this.f10062r);
        }
        Object obj5 = this.f10067w;
        if (obj5 instanceof B.X) {
            ((B.X) obj5).addOnMultiWindowModeChangedListener(this.f10063s);
        }
        Object obj6 = this.f10067w;
        if (obj6 instanceof B.Y) {
            ((B.Y) obj6).addOnPictureInPictureModeChangedListener(this.f10064t);
        }
        Object obj7 = this.f10067w;
        if ((obj7 instanceof InterfaceC0576m) && fragment == null) {
            ((InterfaceC0576m) obj7).addMenuProvider(this.f10065u);
        }
    }

    public final void b0() {
        synchronized (this.f10047a) {
            try {
                if (this.f10047a.size() == 1) {
                    this.f10067w.f9972c.removeCallbacks(this.f10046P);
                    this.f10067w.f9972c.post(this.f10046P);
                    i0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f10049c.a(fragment);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (L(fragment)) {
                this.f10038G = true;
            }
        }
    }

    public final void c0(Fragment fragment, boolean z3) {
        ViewGroup viewGroupH = H(fragment);
        if (viewGroupH == null || !(viewGroupH instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupH).setDrawDisappearingViewsLast(!z3);
    }

    public final void d() {
        this.f10048b = false;
        this.f10043M.clear();
        this.f10042L.clear();
    }

    public final void d0(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(this.f10049c.b(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final HashSet e() {
        Object c0780s;
        HashSet hashSet = new HashSet();
        Iterator it = this.f10049c.d().iterator();
        while (it.hasNext()) {
            ViewGroup container = ((r0) it.next()).f10135c.mContainer;
            if (container != null) {
                C4350b factory = J();
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(factory, "factory");
                Object tag = container.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof M0) {
                    c0780s = (M0) tag;
                } else {
                    factory.getClass();
                    Intrinsics.checkNotNullParameter(container, "container");
                    c0780s = new C0780s(container);
                    Intrinsics.checkNotNullExpressionValue(c0780s, "factory.createController(container)");
                    container.setTag(R.id.special_effects_controller_view_tag, c0780s);
                }
                hashSet.add(c0780s);
            }
        }
        return hashSet;
    }

    public final void e0(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.f10049c.b(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
            }
        }
        Fragment fragment2 = this.f10070z;
        this.f10070z = fragment;
        r(fragment2);
        r(this.f10070z);
    }

    public final HashSet f(ArrayList arrayList, int i7, int i9) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i7 < i9) {
            Iterator it = ((C0749a) arrayList.get(i7)).f10162a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((u0) it.next()).f10153b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(M0.m(viewGroup, this));
                }
            }
            i7++;
        }
        return hashSet;
    }

    public final void f0(Fragment fragment) {
        ViewGroup viewGroupH = H(fragment);
        if (viewGroupH != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (viewGroupH.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupH.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) viewGroupH.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    public final r0 g(Fragment fragment) {
        String str = fragment.mWho;
        t0 t0Var = this.f10049c;
        r0 r0Var = (r0) t0Var.f10148b.get(str);
        if (r0Var != null) {
            return r0Var;
        }
        r0 r0Var2 = new r0(this.f10059o, t0Var, fragment);
        r0Var2.l(this.f10067w.f9971b.getClassLoader());
        r0Var2.f10137e = this.f10066v;
        return r0Var2;
    }

    public final void h(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            t0 t0Var = this.f10049c;
            synchronized (t0Var.f10147a) {
                t0Var.f10147a.remove(fragment);
            }
            fragment.mAdded = false;
            if (L(fragment)) {
                this.f10038G = true;
            }
            f0(fragment);
        }
    }

    public final void h0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new F0());
        T t10 = this.f10067w;
        if (t10 == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw illegalStateException;
            }
        }
        try {
            ((M) t10).f9955e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e10) {
            Log.e("FragmentManager", "Failed dumping state", e10);
            throw illegalStateException;
        }
    }

    public final void i(boolean z3, Configuration configuration) {
        if (z3 && (this.f10067w instanceof C.n)) {
            h0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z3) {
                    fragment.mChildFragmentManager.i(true, configuration);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [W9.a, kotlin.jvm.internal.FunctionReferenceImpl] */
    /* JADX WARN: Type inference failed for: r2v6, types: [W9.a, kotlin.jvm.internal.FunctionReferenceImpl] */
    public final void i0() {
        synchronized (this.f10047a) {
            try {
                if (!this.f10047a.isEmpty()) {
                    Z z3 = this.j;
                    z3.f9983a = true;
                    ?? r22 = z3.f9985c;
                    if (r22 != 0) {
                        r22.invoke();
                    }
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z7 = this.f10050d.size() + (this.f10054h != null ? 1 : 0) > 0 && N(this.f10069y);
                if (Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z7);
                }
                Z z10 = this.j;
                z10.f9983a = z7;
                ?? r02 = z10.f9985c;
                if (r02 != 0) {
                    r02.invoke();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j(MenuItem menuItem) {
        if (this.f10066v < 1) {
            return false;
        }
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        if (this.f10066v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z3 = false;
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z3 = true;
            }
        }
        if (this.f10051e != null) {
            for (int i7 = 0; i7 < this.f10051e.size(); i7++) {
                Fragment fragment2 = (Fragment) this.f10051e.get(i7);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f10051e = arrayList;
        return z3;
    }

    public final void l() {
        boolean zIsChangingConfigurations = true;
        this.f10040J = true;
        z(true);
        w();
        T t10 = this.f10067w;
        boolean z3 = t10 instanceof ViewModelStoreOwner;
        t0 t0Var = this.f10049c;
        if (z3) {
            zIsChangingConfigurations = t0Var.f10150d.f10089e;
        } else {
            N n10 = t10.f9971b;
            if (n10 != null) {
                zIsChangingConfigurations = true ^ n10.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.f10056l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0753c) it.next()).f10005a.iterator();
                while (it2.hasNext()) {
                    t0Var.f10150d.c((String) it2.next(), false);
                }
            }
        }
        u(-1);
        Object obj = this.f10067w;
        if (obj instanceof C.o) {
            ((C.o) obj).removeOnTrimMemoryListener(this.f10062r);
        }
        Object obj2 = this.f10067w;
        if (obj2 instanceof C.n) {
            ((C.n) obj2).removeOnConfigurationChangedListener(this.f10061q);
        }
        Object obj3 = this.f10067w;
        if (obj3 instanceof B.X) {
            ((B.X) obj3).removeOnMultiWindowModeChangedListener(this.f10063s);
        }
        Object obj4 = this.f10067w;
        if (obj4 instanceof B.Y) {
            ((B.Y) obj4).removeOnPictureInPictureModeChangedListener(this.f10064t);
        }
        Object obj5 = this.f10067w;
        if ((obj5 instanceof InterfaceC0576m) && this.f10069y == null) {
            ((InterfaceC0576m) obj5).removeMenuProvider(this.f10065u);
        }
        this.f10067w = null;
        this.f10068x = null;
        this.f10069y = null;
        if (this.f10053g != null) {
            Iterator it3 = this.j.f9984b.iterator();
            while (it3.hasNext()) {
                ((InterfaceC3282c) it3.next()).cancel();
            }
            this.f10053g = null;
        }
        C3417h c3417h = this.f10034C;
        if (c3417h != null) {
            c3417h.b();
            this.f10035D.b();
            this.f10036E.b();
        }
    }

    public final void m(boolean z3) {
        if (z3 && (this.f10067w instanceof C.o)) {
            h0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z3) {
                    fragment.mChildFragmentManager.m(true);
                }
            }
        }
    }

    public final void n(boolean z3, boolean z7) {
        if (z7 && (this.f10067w instanceof B.X)) {
            h0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z3);
                if (z7) {
                    fragment.mChildFragmentManager.n(z3, true);
                }
            }
        }
    }

    public final void o() {
        for (Fragment fragment : this.f10049c.e()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.o();
            }
        }
    }

    public final boolean p(MenuItem menuItem) {
        if (this.f10066v < 1) {
            return false;
        }
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void q(Menu menu) {
        if (this.f10066v < 1) {
            return;
        }
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void r(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.f10049c.b(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void s(boolean z3, boolean z7) {
        if (z7 && (this.f10067w instanceof B.Y)) {
            h0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z3);
                if (z7) {
                    fragment.mChildFragmentManager.s(z3, true);
                }
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean z3 = false;
        if (this.f10066v < 1) {
            return false;
        }
        for (Fragment fragment : this.f10049c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z3 = true;
            }
        }
        return z3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f10069y;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f10069y)));
            sb2.append("}");
        } else {
            T t10 = this.f10067w;
            if (t10 != null) {
                sb2.append(t10.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f10067w)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public final void u(int i7) {
        try {
            this.f10048b = true;
            for (r0 r0Var : this.f10049c.f10148b.values()) {
                if (r0Var != null) {
                    r0Var.f10137e = i7;
                }
            }
            P(i7, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((M0) it.next()).l();
            }
            this.f10048b = false;
            z(true);
        } catch (Throwable th) {
            this.f10048b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strM = AbstractC3879d.m(str, "    ");
        t0 t0Var = this.f10049c;
        t0Var.getClass();
        String str2 = str + "    ";
        HashMap map = t0Var.f10148b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (r0 r0Var : map.values()) {
                printWriter.print(str);
                if (r0Var != null) {
                    Fragment fragment = r0Var.f10135c;
                    printWriter.println(fragment);
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = t0Var.f10147a;
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i7 = 0; i7 < size2; i7++) {
                Fragment fragment2 = (Fragment) arrayList.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList2 = this.f10051e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i9 = 0; i9 < size; i9++) {
                Fragment fragment3 = (Fragment) this.f10051e.get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        int size3 = this.f10050d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i10 = 0; i10 < size3; i10++) {
                C0749a c0749a = (C0749a) this.f10050d.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(c0749a.toString());
                c0749a.i(strM, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.f10047a) {
            try {
                int size4 = this.f10047a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i11 = 0; i11 < size4; i11++) {
                        Object obj = (InterfaceC0760f0) this.f10047a.get(i11);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i11);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f10067w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f10068x);
        if (this.f10069y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f10069y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f10066v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.f10039I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f10040J);
        if (this.f10038G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f10038G);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((M0) it.next()).l();
        }
    }

    public final void x(InterfaceC0760f0 interfaceC0760f0, boolean z3) {
        if (!z3) {
            if (this.f10067w == null) {
                if (!this.f10040J) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (O()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f10047a) {
            try {
                if (this.f10067w == null) {
                    if (!z3) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f10047a.add(interfaceC0760f0);
                    b0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(boolean z3) {
        if (this.f10048b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f10067w == null) {
            if (!this.f10040J) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f10067w.f9972c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z3 && O()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f10042L == null) {
            this.f10042L = new ArrayList();
            this.f10043M = new ArrayList();
        }
    }

    public final boolean z(boolean z3) {
        boolean zA;
        C0749a c0749a;
        y(z3);
        if (!this.f10055i && (c0749a = this.f10054h) != null) {
            c0749a.f9988r = false;
            c0749a.f();
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f10054h + " as part of execPendingActions for actions " + this.f10047a);
            }
            this.f10054h.h(false, false);
            this.f10047a.add(0, this.f10054h);
            Iterator it = this.f10054h.f10162a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((u0) it.next()).f10153b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f10054h = null;
        }
        boolean z7 = false;
        while (true) {
            ArrayList arrayList = this.f10042L;
            ArrayList arrayList2 = this.f10043M;
            synchronized (this.f10047a) {
                if (this.f10047a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.f10047a.size();
                        zA = false;
                        for (int i7 = 0; i7 < size; i7++) {
                            zA |= ((InterfaceC0760f0) this.f10047a.get(i7)).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!zA) {
                break;
            }
            this.f10048b = true;
            try {
                X(this.f10042L, this.f10043M);
                d();
                z7 = true;
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        i0();
        if (this.f10041K) {
            this.f10041K = false;
            for (r0 r0Var : this.f10049c.d()) {
                Fragment fragment2 = r0Var.f10135c;
                if (fragment2.mDeferStart) {
                    if (this.f10048b) {
                        this.f10041K = true;
                    } else {
                        fragment2.mDeferStart = false;
                        r0Var.k();
                    }
                }
            }
        }
        this.f10049c.f10148b.values().removeAll(Collections.singleton(null));
        return z7;
    }
}
