package P1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.I;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.Lifecycle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import r.C4297a;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends RecyclerView.Adapter implements l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lifecycle f6289i;
    public final AbstractC0766i0 j;
    public final r.i k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r.i f6290l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final r.i f6291m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i f6292n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f6293o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6294p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6295q;

    public j(Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    public static void a(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public final boolean b(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    public abstract Fragment c(int i7);

    public final void d() {
        r.i iVar;
        r.i iVar2;
        Fragment fragment;
        View view;
        if (!this.f6295q || this.j.O()) {
            return;
        }
        r.f fVar = new r.f(0);
        int i7 = 0;
        while (true) {
            iVar = this.k;
            int iG = iVar.g();
            iVar2 = this.f6291m;
            if (i7 >= iG) {
                break;
            }
            long jD = iVar.d(i7);
            if (!b(jD)) {
                fVar.add(Long.valueOf(jD));
                iVar2.f(jD);
            }
            i7++;
        }
        if (!this.f6294p) {
            this.f6295q = false;
            for (int i9 = 0; i9 < iVar.g(); i9++) {
                long jD2 = iVar.d(i9);
                if (iVar2.f36563a) {
                    iVar2.b();
                }
                if (r.h.b(iVar2.f36564b, iVar2.f36566d, jD2) < 0 && ((fragment = (Fragment) iVar.c(null, jD2)) == null || (view = fragment.getView()) == null || view.getParent() == null)) {
                    fVar.add(Long.valueOf(jD2));
                }
            }
        }
        C4297a c4297a = new C4297a(fVar);
        while (c4297a.hasNext()) {
            g(((Long) c4297a.next()).longValue());
        }
    }

    public final Long e(int i7) {
        Long lValueOf = null;
        int i9 = 0;
        while (true) {
            r.i iVar = this.f6291m;
            if (i9 >= iVar.g()) {
                return lValueOf;
            }
            if (((Integer) iVar.h(i9)).intValue() == i7) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(iVar.d(i9));
            }
            i9++;
        }
    }

    public final void f(k kVar) {
        Fragment fragment = (Fragment) this.k.c(null, kVar.getItemId());
        if (fragment == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayout = (FrameLayout) kVar.itemView;
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        boolean zIsAdded = fragment.isAdded();
        AbstractC0766i0 abstractC0766i0 = this.j;
        if (zIsAdded && view == null) {
            abstractC0766i0.V(new b(this, fragment, frameLayout), false);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                a(view, frameLayout);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            a(view, frameLayout);
            return;
        }
        if (abstractC0766i0.O()) {
            if (abstractC0766i0.f10040J) {
                return;
            }
            this.f6289i.addObserver(new a(this, kVar));
            return;
        }
        abstractC0766i0.V(new b(this, fragment, frameLayout), false);
        e eVar = this.f6293o;
        eVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = eVar.f6279a.iterator();
        if (it.hasNext()) {
            throw com.mbridge.msdk.video.bt.component.e.e(it);
        }
        try {
            fragment.setMenuVisibility(false);
            C0749a c0749a = new C0749a(abstractC0766i0);
            c0749a.c(0, fragment, "f" + kVar.getItemId(), 1);
            c0749a.k(fragment, Lifecycle.State.STARTED);
            if (c0749a.f10168g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            c0749a.f9987q.A(c0749a, false);
            this.f6292n.b(false);
        } finally {
            e.a(arrayList);
        }
    }

    public final void g(long j) {
        ViewParent parent;
        r.i iVar = this.k;
        Fragment fragment = (Fragment) iVar.c(null, j);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zB = b(j);
        r.i iVar2 = this.f6290l;
        if (!zB) {
            iVar2.f(j);
        }
        if (!fragment.isAdded()) {
            iVar.f(j);
            return;
        }
        AbstractC0766i0 abstractC0766i0 = this.j;
        if (abstractC0766i0.O()) {
            this.f6295q = true;
            return;
        }
        boolean zIsAdded = fragment.isAdded();
        e eVar = this.f6293o;
        if (zIsAdded && b(j)) {
            eVar.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = eVar.f6279a.iterator();
            if (it.hasNext()) {
                throw com.mbridge.msdk.video.bt.component.e.e(it);
            }
            I iA0 = abstractC0766i0.a0(fragment);
            e.a(arrayList);
            iVar2.e(j, iA0);
        }
        eVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = eVar.f6279a.iterator();
        if (it2.hasNext()) {
            throw com.mbridge.msdk.video.bt.component.e.e(it2);
        }
        try {
            C0749a c0749a = new C0749a(abstractC0766i0);
            c0749a.j(fragment);
            if (c0749a.f10168g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            c0749a.f9987q.A(c0749a, false);
            iVar.f(j);
        } finally {
            e.a(arrayList2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.f6292n != null) {
            throw new IllegalArgumentException();
        }
        i iVar = new i(this);
        this.f6292n = iVar;
        iVar.f6286d = i.a(recyclerView);
        f fVar = new f(iVar);
        iVar.f6283a = fVar;
        iVar.f6286d.registerOnPageChangeCallback(fVar);
        g gVar = new g(iVar);
        iVar.f6284b = gVar;
        registerAdapterDataObserver(gVar);
        h hVar = new h(iVar);
        iVar.f6285c = hVar;
        this.f6289i.addObserver(hVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        k kVar = (k) viewHolder;
        long itemId = kVar.getItemId();
        int id = ((FrameLayout) kVar.itemView).getId();
        Long lE = e(id);
        r.i iVar = this.f6291m;
        if (lE != null && lE.longValue() != itemId) {
            g(lE.longValue());
            iVar.f(lE.longValue());
        }
        iVar.e(itemId, Integer.valueOf(id));
        long j = i7;
        r.i iVar2 = this.k;
        if (iVar2.f36563a) {
            iVar2.b();
        }
        if (r.h.b(iVar2.f36564b, iVar2.f36566d, j) < 0) {
            Fragment fragmentC = c(i7);
            fragmentC.setInitialSavedState((I) this.f6290l.c(null, j));
            iVar2.e(j, fragmentC);
        }
        if (((FrameLayout) kVar.itemView).isAttachedToWindow()) {
            f(kVar);
        }
        d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        int i9 = k.f6296t;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new k(frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        i iVar = this.f6292n;
        iVar.getClass();
        i.a(recyclerView).unregisterOnPageChangeCallback(iVar.f6283a);
        g gVar = iVar.f6284b;
        j jVar = iVar.f6288f;
        jVar.unregisterAdapterDataObserver(gVar);
        jVar.f6289i.removeObserver(iVar.f6285c);
        iVar.f6286d = null;
        this.f6292n = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        f((k) viewHolder);
        d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        Long lE = e(((FrameLayout) ((k) viewHolder).itemView).getId());
        if (lE != null) {
            g(lE.longValue());
            this.f6291m.f(lE.longValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z3) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public j(AbstractC0766i0 abstractC0766i0, Lifecycle lifecycle) {
        this.k = new r.i();
        this.f6290l = new r.i();
        this.f6291m = new r.i();
        e eVar = new e();
        eVar.f6279a = new CopyOnWriteArrayList();
        this.f6293o = eVar;
        this.f6294p = false;
        this.f6295q = false;
        this.j = abstractC0766i0;
        this.f6289i = lifecycle;
        super.setHasStableIds(true);
    }
}
