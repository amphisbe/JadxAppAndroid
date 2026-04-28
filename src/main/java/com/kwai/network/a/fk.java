package com.kwai.network.a;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.aj;
import com.kwai.network.a.k2;
import com.kwai.network.a.qj;
import com.kwai.network.a.vi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class fk<T extends aj> extends qj<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public List<qj<?>> f22095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public yh f22096i;
    public boolean j;

    @NonNull
    public Map<qj<?>, ij> k;

    public fk(@NonNull qj.b<T> bVar) {
        super(bVar);
        this.f22095h = new ArrayList();
        this.f22096i = new yh();
        this.k = new HashMap();
        this.j = m();
    }

    @Override // com.kwai.network.a.qj
    public void a(@NonNull ViewGroup viewGroup) {
        for (qj<?> qjVar : this.f22095h) {
            ViewGroup viewGroupL = l();
            if (viewGroupL == null) {
                viewGroupL = viewGroup;
            }
            qjVar.d(viewGroupL);
        }
    }

    public abstract void a(@Nullable aj ajVar);

    @Override // com.kwai.network.a.qj
    public void b(@NonNull List<k2.a> list) {
        int i7 = this.f23119c.f23131g.f22310a;
        if (u8.a(list)) {
            Iterator<k2.a> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                k2.a next = it.next();
                if (next != null && i7 == next.f22478a) {
                    if (next.f22479b != null) {
                        this.f23119c.f23126b = (T) k();
                        qj.b<T> bVar = this.f23119c;
                        u8.a(bVar.f23132h, bVar.f23131g.f22311b, bVar.f23125a, bVar.f23126b, next.f22479b);
                    }
                }
            }
        }
        Iterator<qj<?>> it2 = this.f22095h.iterator();
        while (it2.hasNext()) {
            it2.next().b(list);
        }
    }

    @Override // com.kwai.network.a.qj
    public void f() {
        n();
        Iterator<qj<?>> it = this.f22095h.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // com.kwai.network.a.qj
    public void g() {
        o();
        Iterator<qj<?>> it = this.f22095h.iterator();
        while (it.hasNext()) {
            it.next().g();
        }
    }

    @NonNull
    public abstract T k();

    @Nullable
    public abstract ViewGroup l();

    public boolean m() {
        return false;
    }

    public void n() {
    }

    public void o() {
    }

    @Override // com.kwai.network.a.qj
    public void a(@Nullable vi.a aVar) {
        super.a(aVar);
        for (qj<?> qjVar : this.f22095h) {
            qjVar.a(qjVar.f23121e);
        }
    }

    @Override // com.kwai.network.a.ri.c
    public void b(boolean z3) {
        a(this.f23119c.f23125a);
        Iterator<qj<?>> it = this.f22095h.iterator();
        while (it.hasNext()) {
            it.next().b(z3);
        }
    }

    @Override // com.kwai.network.a.ri.c
    public void a(boolean z3) {
        a(this.f23119c.f23126b);
        Iterator<qj<?>> it = this.f22095h.iterator();
        while (it.hasNext()) {
            it.next().a(z3);
        }
    }

    @Override // com.kwai.network.a.qj
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable g2 g2Var) {
        Iterator<qj<?>> it = this.f22095h.iterator();
        boolean zA = false;
        while (it.hasNext()) {
            zA |= it.next().a(str, list, g2Var);
        }
        return zA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(qj<?> qjVar) {
        if (qjVar != null) {
            this.f22095h.add(qjVar);
            qjVar.f23120d = this;
            yh yhVar = this.f22096i;
            yhVar.getClass();
            int i7 = qjVar.f23119c.f23130f.f22087a;
            for (int size = yhVar.f23849a.size() - 1; size >= 0 && yhVar.f23849a.get(size).f23119c.f23130f.f22087a < i7; size--) {
                yhVar.f23850b.addFirst(yhVar.f23849a.remove(size));
            }
            yhVar.f23849a.add(qjVar);
            yhVar.f23849a.addAll(yhVar.f23850b);
            yhVar.f23850b.clear();
        }
    }
}
