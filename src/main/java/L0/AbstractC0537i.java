package L0;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: L0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0537i extends AbstractC0529a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f5176g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f5177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public O0.e f5178i;

    @Override // L0.AbstractC0529a
    public final void c() {
        for (C0536h c0536h : this.f5176g.values()) {
            c0536h.f5173a.b(c0536h.f5174b);
        }
    }

    @Override // L0.AbstractC0529a
    public final void e() {
        for (C0536h c0536h : this.f5176g.values()) {
            c0536h.f5173a.d(c0536h.f5174b);
        }
    }

    @Override // L0.AbstractC0529a
    public void g() {
        Iterator it = this.f5176g.values().iterator();
        while (it.hasNext()) {
            ((C0536h) it.next()).f5173a.g();
        }
    }

    @Override // L0.AbstractC0529a
    public void m() {
        HashMap map = this.f5176g;
        for (C0536h c0536h : map.values()) {
            c0536h.f5173a.l(c0536h.f5174b);
            Y1.h hVar = c0536h.f5175c;
            AbstractC0529a abstractC0529a = c0536h.f5173a;
            abstractC0529a.o(hVar);
            abstractC0529a.n(hVar);
        }
        map.clear();
    }

    public C0549v p(Object obj, C0549v c0549v) {
        return c0549v;
    }

    public abstract void q(Object obj, AbstractC0529a abstractC0529a, y0.X x3);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [L0.g, L0.w] */
    public final void r(final Object obj, AbstractC0529a abstractC0529a) {
        HashMap map = this.f5176g;
        A0.b.e(!map.containsKey(obj));
        ?? r12 = new InterfaceC0550w() { // from class: L0.g
            @Override // L0.InterfaceC0550w
            public final void a(AbstractC0529a abstractC0529a2, y0.X x3) {
                this.f5171a.q(obj, abstractC0529a2, x3);
            }
        };
        Y1.h hVar = new Y1.h(this, obj);
        map.put(obj, new C0536h(abstractC0529a, r12, hVar));
        Handler handler = this.f5177h;
        handler.getClass();
        abstractC0529a.getClass();
        I0.d dVar = abstractC0529a.f5144c;
        dVar.getClass();
        z zVar = new z();
        zVar.f5230a = handler;
        zVar.f5231b = hVar;
        dVar.f3885c.add(zVar);
        this.f5177h.getClass();
        I0.d dVar2 = abstractC0529a.f5145d;
        dVar2.getClass();
        I0.c cVar = new I0.c();
        cVar.f3882a = hVar;
        dVar2.f3885c.add(cVar);
        abstractC0529a.h(r12, this.f5178i);
        if (this.f5143b.isEmpty()) {
            abstractC0529a.b(r12);
        }
    }
}
