package h6;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 extends AbstractC3602a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f32774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f32775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f32776e;

    public v0(w0 w0Var) {
        this.f32776e = w0Var;
        this.f32774c = w0Var.f32781c.iterator();
        this.f32775d = w0Var.f32782d.iterator();
    }

    @Override // h6.AbstractC3602a
    public final Object a() {
        Object next;
        Iterator it = this.f32774c;
        if (it.hasNext()) {
            return it.next();
        }
        do {
            Iterator it2 = this.f32775d;
            if (!it2.hasNext()) {
                this.f32691a = 3;
                return null;
            }
            next = it2.next();
        } while (this.f32776e.f32781c.contains(next));
        return next;
    }
}
