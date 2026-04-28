package h6;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 extends AbstractC3602a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f32792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f32793d;

    public x0(w0 w0Var) {
        this.f32793d = w0Var;
        this.f32792c = ((W) w0Var.f32781c).iterator();
    }

    @Override // h6.AbstractC3602a
    public final Object a() {
        Object next;
        do {
            Iterator it = this.f32792c;
            if (!it.hasNext()) {
                this.f32691a = 3;
                return null;
            }
            next = it.next();
        } while (!((W) this.f32793d.f32782d).contains(next));
        return next;
    }
}
