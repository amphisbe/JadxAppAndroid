package g6;

import java.io.Serializable;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements i, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f32342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile transient boolean f32343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Object f32344c;

    public j(i iVar) {
        this.f32342a = iVar;
    }

    @Override // g6.i
    public final Object get() {
        if (!this.f32343b) {
            synchronized (this) {
                try {
                    if (!this.f32343b) {
                        Object obj = this.f32342a.get();
                        this.f32344c = obj;
                        this.f32343b = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f32344c;
    }

    public final String toString() {
        Object objL;
        if (this.f32343b) {
            String strValueOf = String.valueOf(this.f32344c);
            objL = AbstractC3879d.l(strValueOf.length() + 25, "<supplier that returned ", strValueOf, ">");
        } else {
            objL = this.f32342a;
        }
        String strValueOf2 = String.valueOf(objL);
        return AbstractC3879d.l(strValueOf2.length() + 19, "Suppliers.memoize(", strValueOf2, ")");
    }
}
