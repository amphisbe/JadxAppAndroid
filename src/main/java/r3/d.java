package r3;

import J9.n;
import K9.t;
import W9.l;
import W9.p;
import W9.q;
import android.content.Context;
import android.util.Log;
import android.util.NoSuchPropertyException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewUtils;
import ba.InterfaceC0984A;
import ba.InterfaceC0999d;
import ba.InterfaceC1000e;
import com.drake.brv.PageRefreshLayout;
import d6.w;
import h0.AbstractC3565d;
import h0.AbstractC3574m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import u3.InterfaceC4494a;
import w3.C4551a;
import w3.InterfaceC4552b;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final n f36884F = C8.a.l(c.f36883e);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ArrayList f36885A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f36886B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ArrayList f36887C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f36889E;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f36890i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f36891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l f36892m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p f36893n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q f36894o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public q f36895p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f36896q;
    public final ArrayList j = new ArrayList();
    public final int k = com.facebook.appevents.n.f19533e;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final LinkedHashMap f36897r = new LinkedHashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashMap f36898s = new LinkedHashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap f36899t = new HashMap();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final HashMap f36900u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ItemTouchHelper f36901v = new ItemTouchHelper(new C4551a());

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f36902w = 500;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f36903x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f36904y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ArrayList f36905z = new ArrayList();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ArrayList f36888D = new ArrayList();

    public static void e(d dVar, List list) {
        dVar.getClass();
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        list.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            list.add(it.next());
        }
    }

    public final void a(int i7, List list, boolean z3) {
        int size;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        List listD1 = list instanceof ArrayList ? list : t.d1(list2);
        ArrayList arrayList = this.f36885A;
        if (arrayList == null) {
            e(this, listD1);
            q(listD1);
            notifyDataSetChanged();
            return;
        }
        if (arrayList.isEmpty()) {
            ArrayList arrayList2 = this.f36885A;
            if (!TypeIntrinsics.isMutableList(arrayList2)) {
                arrayList2 = null;
            }
            if (arrayList2 == null) {
                return;
            }
            e(this, listD1);
            arrayList2.addAll(listD1);
            notifyDataSetChanged();
            return;
        }
        ArrayList arrayList3 = this.f36885A;
        if (arrayList3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
        }
        List listAsMutableList = TypeIntrinsics.asMutableList(arrayList3);
        int size2 = this.f36904y.size();
        if (i7 == -1 || listAsMutableList.size() < i7) {
            size = size2 + listAsMutableList.size();
            e(this, listD1);
            listAsMutableList.addAll(listD1);
        } else {
            ArrayList arrayList4 = this.f36888D;
            if (!arrayList4.isEmpty()) {
                int size3 = list.size();
                ListIterator listIterator = arrayList4.listIterator();
                while (listIterator.hasNext()) {
                    listIterator.set(Integer.valueOf(((Number) listIterator.next()).intValue() + size3));
                }
            }
            size = size2 + i7;
            e(this, listD1);
            listAsMutableList.addAll(i7, listD1);
        }
        if (!z3) {
            notifyDataSetChanged();
            return;
        }
        notifyItemRangeInserted(size, listD1.size());
        RecyclerView recyclerView = this.f36890i;
        if (recyclerView == null) {
            return;
        }
        recyclerView.post(new w(this, 2));
    }

    public final void c(boolean z3) {
        ArrayList arrayList = this.f36888D;
        int i7 = 0;
        if (!z3) {
            int itemCount = getItemCount();
            int i9 = 0;
            while (i9 < itemCount) {
                int i10 = i9 + 1;
                if (arrayList.contains(Integer.valueOf(i9))) {
                    p(i9, false);
                }
                i9 = i10;
            }
            return;
        }
        if (this.f36889E) {
            return;
        }
        int itemCount2 = getItemCount();
        while (i7 < itemCount2) {
            int i11 = i7 + 1;
            if (!arrayList.contains(Integer.valueOf(i7))) {
                p(i7, true);
            }
            i7 = i11;
        }
    }

    public final void d() {
        if (this.f36889E) {
            return;
        }
        int itemCount = getItemCount();
        int i7 = 0;
        while (i7 < itemCount) {
            int i9 = i7 + 1;
            if (this.f36888D.contains(Integer.valueOf(i7))) {
                p(i7, false);
            } else {
                p(i7, true);
            }
            i7 = i9;
        }
    }

    public final ArrayList f() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f36888D.iterator();
        while (it.hasNext()) {
            arrayList.add(g(((Number) it.next()).intValue()));
        }
        return arrayList;
    }

    public final Object g(int i7) {
        if (l(i7)) {
            return this.f36904y.get(i7);
        }
        if (k(i7)) {
            return this.f36905z.get((i7 - this.f36904y.size()) - h());
        }
        ArrayList arrayList = this.f36885A;
        Intrinsics.checkNotNull(arrayList);
        return arrayList.get(i7 - this.f36904y.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f36905z.size() + h() + this.f36904y.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i7) {
        if (l(i7)) {
            this.f36904y.get(i7);
            return -1L;
        }
        if (k(i7)) {
            this.f36905z.get((i7 - this.f36904y.size()) - h());
            return -1L;
        }
        ArrayList arrayList = this.f36885A;
        if (arrayList == null) {
            return -1L;
        }
        t.F0(i7 - this.f36904y.size(), arrayList);
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i7) {
        p pVar;
        p pVar2;
        Object other = g(i7);
        Iterator it = this.f36897r.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                pVar = null;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            InterfaceC0984A interfaceC0984A = (InterfaceC0984A) entry.getKey();
            Intrinsics.checkNotNullParameter(interfaceC0984A, "<this>");
            Intrinsics.checkNotNullParameter(other, "other");
            InterfaceC1000e classifier = interfaceC0984A.getClassifier();
            if (classifier == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            }
            pVar = Intrinsics.areEqual(com.bumptech.glide.d.z((InterfaceC0999d) classifier), other.getClass()) ? (p) entry.getValue() : null;
            if (pVar != null) {
                break;
            }
        }
        Integer num = pVar == null ? null : (Integer) pVar.invoke(other, Integer.valueOf(i7));
        if (num != null) {
            return num.intValue();
        }
        Iterator it2 = this.f36898s.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                pVar2 = null;
                break;
            }
            Map.Entry entry2 = (Map.Entry) it2.next();
            InterfaceC0984A interfaceC0984A2 = (InterfaceC0984A) entry2.getKey();
            Intrinsics.checkNotNullParameter(interfaceC0984A2, "<this>");
            Intrinsics.checkNotNullParameter(other, "other");
            InterfaceC1000e classifier2 = interfaceC0984A2.getClassifier();
            if (classifier2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            }
            pVar2 = com.bumptech.glide.d.z((InterfaceC0999d) classifier2).isInstance(other) ? (p) entry2.getValue() : null;
            if (pVar2 != null) {
                break;
            }
        }
        Integer num2 = pVar2 != null ? (Integer) pVar2.invoke(other, Integer.valueOf(i7)) : null;
        if (num2 != null) {
            return num2.intValue();
        }
        throw new NoSuchPropertyException("Please add item model type : addType<" + ((Object) other.getClass().getName()) + ">(R.layout.item)");
    }

    public final int h() {
        ArrayList arrayList = this.f36885A;
        if (arrayList == null) {
            return 0;
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList.size();
    }

    public final ArrayList i() {
        if (this.f36885A == null) {
            this.f36885A = new ArrayList();
        }
        ArrayList arrayList = this.f36885A;
        if (arrayList != null) {
            return arrayList;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
    }

    public final boolean j() {
        int size;
        int size2 = this.f36888D.size();
        if (this.f36887C == null) {
            ArrayList arrayList = this.f36885A;
            Intrinsics.checkNotNull(arrayList);
            size = arrayList.size();
        } else {
            int itemCount = getItemCount();
            int i7 = 0;
            int i9 = 0;
            while (i9 < itemCount) {
                int i10 = i9 + 1;
                ArrayList arrayList2 = this.f36887C;
                Intrinsics.checkNotNull(arrayList2);
                if (arrayList2.contains(Integer.valueOf(getItemViewType(i9)))) {
                    i7++;
                }
                i9 = i10;
            }
            size = i7;
        }
        return size2 == size;
    }

    public final boolean k(int i7) {
        if (this.f36905z.size() > 0) {
            if (i7 >= h() + this.f36904y.size() && i7 < getItemCount()) {
                return true;
            }
        }
        return false;
    }

    public final boolean l(int i7) {
        return this.f36904y.size() > 0 && i7 < this.f36904y.size();
    }

    public final void m(int i7) {
        if (l(i7)) {
            this.f36904y.get(i7);
            return;
        }
        if (k(i7)) {
            this.f36905z.get((i7 - this.f36904y.size()) - h());
            return;
        }
        ArrayList arrayList = this.f36885A;
        if (arrayList == null) {
            return;
        }
        t.F0(i7 - this.f36904y.size(), arrayList);
    }

    public final void n(int i7, p listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f36899t.put(Integer.valueOf(i7), new J9.j(listener, Boolean.FALSE));
    }

    public final void o(int[] id, p block) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(block, "block");
        int length = id.length;
        int i7 = 0;
        while (i7 < length) {
            int i9 = id[i7];
            i7++;
            this.f36899t.put(Integer.valueOf(i9), new J9.j(block, Boolean.FALSE));
        }
        this.f36893n = block;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f36890i = recyclerView;
        if (this.f36896q == null) {
            this.f36896q = recyclerView.getContext();
        }
        ItemTouchHelper itemTouchHelper = this.f36901v;
        if (itemTouchHelper == null) {
            return;
        }
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        b holder = (b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object model = g(i7);
        holder.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        holder.f36880v = model;
        d dVar = holder.f36882x;
        for (InterfaceC4552b interfaceC4552b : dVar.j) {
            RecyclerView rv = dVar.f36890i;
            Intrinsics.checkNotNull(rv);
            int adapterPosition = holder.getAdapterPosition();
            i iVar = (i) interfaceC4552b;
            iVar.getClass();
            Intrinsics.checkNotNullParameter(rv, "rv");
            d adapter = holder.f36879u;
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            Intrinsics.checkNotNullParameter(holder, "holder");
            int i9 = PageRefreshLayout.f19145i1;
            PageRefreshLayout pageRefreshLayout = iVar.f36922a;
            if (pageRefreshLayout.f4776C && !pageRefreshLayout.f4801T && rv.getScrollState() != 0 && pageRefreshLayout.getPreloadIndex() != -1 && adapter.getItemCount() - pageRefreshLayout.getPreloadIndex() <= adapterPosition) {
                pageRefreshLayout.post(new w(pageRefreshLayout, 3));
            }
        }
        l lVar = dVar.f36892m;
        if (lVar != null) {
            lVar.invoke(holder);
        }
        AbstractC3574m abstractC3574m = holder.f36881w;
        if (!((Boolean) f36884F.getValue()).booleanValue() || abstractC3574m == null) {
            return;
        }
        try {
            abstractC3574m.x(dVar.k, model);
            abstractC3574m.c();
        } catch (Exception e2) {
            Log.e(b.class.getSimpleName(), "DataBinding type mismatch (" + ((Object) holder.f36878t.getResources().getResourceEntryName(holder.getItemViewType())) + ".xml:1)", e2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i7) {
        AbstractC3574m abstractC3574mA;
        b bVar;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(i7, parent, false);
        if (((Boolean) f36884F.getValue()).booleanValue()) {
            try {
                abstractC3574mA = AbstractC3565d.a(itemView);
            } catch (Throwable unused) {
                abstractC3574mA = null;
            }
            if (abstractC3574mA == null) {
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                bVar = new b(this, itemView);
            } else {
                bVar = new b(this, abstractC3574mA);
            }
        } else {
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            bVar = new b(this, itemView);
        }
        RecyclerViewUtils.setItemViewType(bVar, i7);
        p pVar = this.f36891l;
        if (pVar != null) {
            pVar.invoke(bVar, Integer.valueOf(i7));
        }
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        b holder = (b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getLayoutPosition();
        Object objR = holder.r();
        if (!(objR instanceof InterfaceC4494a)) {
            objR = null;
        }
        InterfaceC4494a interfaceC4494a = (InterfaceC4494a) objR;
        if (interfaceC4494a == null) {
            return;
        }
        interfaceC4494a.onViewAttachedToWindow(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        b holder = (b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object objR = holder.r();
        if (!(objR instanceof InterfaceC4494a)) {
            objR = null;
        }
        InterfaceC4494a interfaceC4494a = (InterfaceC4494a) objR;
        if (interfaceC4494a == null) {
            return;
        }
        interfaceC4494a.onViewDetachedFromWindow(holder);
    }

    public final void p(int i7, boolean z3) {
        ArrayList arrayList = this.f36888D;
        if (arrayList.contains(Integer.valueOf(i7)) && z3) {
            return;
        }
        if (z3 || arrayList.contains(Integer.valueOf(i7))) {
            int itemViewType = getItemViewType(i7);
            ArrayList arrayList2 = this.f36887C;
            if (!(arrayList2 == null || arrayList2.contains(Integer.valueOf(itemViewType))) || this.f36894o == null) {
                return;
            }
            if (z3) {
                arrayList.add(Integer.valueOf(i7));
            } else {
                arrayList.remove(Integer.valueOf(i7));
            }
            if (this.f36889E && z3 && arrayList.size() > 1) {
                p(((Number) arrayList.get(0)).intValue(), false);
            }
            q qVar = this.f36894o;
            if (qVar == null) {
                return;
            }
            qVar.invoke(Integer.valueOf(i7), Boolean.valueOf(z3), Boolean.valueOf(j()));
        }
    }

    public final void q(List list) {
        if (list instanceof ArrayList) {
            e(this, list);
        } else if (list != null) {
            list = t.d1(list);
            e(this, list);
        } else {
            list = null;
        }
        this.f36885A = (ArrayList) list;
        notifyDataSetChanged();
        this.f36888D.clear();
        if (this.f36903x) {
            this.f36903x = false;
        } else {
            getItemCount();
        }
    }

    public final void r(boolean z3) {
        this.f36889E = z3;
        ArrayList arrayList = this.f36888D;
        int size = arrayList.size();
        if (!this.f36889E || size <= 1) {
            return;
        }
        int i7 = size - 1;
        int i9 = 0;
        while (i9 < i7) {
            i9++;
            p(((Number) arrayList.get(0)).intValue(), false);
        }
    }

    public final void s(boolean z3) {
        q qVar;
        boolean z7 = this.f36886B;
        if (z3 == z7 || (qVar = this.f36895p) == null) {
            return;
        }
        this.f36886B = !z7;
        int itemCount = getItemCount();
        int i7 = 0;
        while (i7 < itemCount) {
            int i9 = i7 + 1;
            if (i7 != getItemCount() - 1) {
                qVar.invoke(Integer.valueOf(i7), Boolean.valueOf(this.f36886B), Boolean.FALSE);
            } else {
                qVar.invoke(Integer.valueOf(i7), Boolean.valueOf(this.f36886B), Boolean.TRUE);
            }
            i7 = i9;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7, List payloads) {
        b holder = (b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i7, payloads);
    }
}
