package g6;

import java.util.Objects;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile i f32345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f32346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f32347c;

    @Override // g6.i
    public final Object get() {
        if (!this.f32346b) {
            synchronized (this) {
                try {
                    if (!this.f32346b) {
                        i iVar = this.f32345a;
                        Objects.requireNonNull(iVar);
                        Object obj = iVar.get();
                        this.f32347c = obj;
                        this.f32346b = true;
                        this.f32345a = null;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f32347c;
    }

    public final String toString() {
        Object objL = this.f32345a;
        if (objL == null) {
            String strValueOf = String.valueOf(this.f32347c);
            objL = AbstractC3879d.l(strValueOf.length() + 25, "<supplier that returned ", strValueOf, ">");
        }
        String strValueOf2 = String.valueOf(objL);
        return AbstractC3879d.l(strValueOf2.length() + 19, "Suppliers.memoize(", strValueOf2, ")");
    }
}
