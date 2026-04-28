package h6;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class P implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f32677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f32678b;

    public P(Q q10) {
        int i7 = ((q0) q10).f32752f;
        Object[] objArr = new Object[i7];
        Object[] objArr2 = new Object[i7];
        B0 it = q10.entrySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objArr[i9] = entry.getKey();
            objArr2[i9] = entry.getValue();
            i9++;
        }
        this.f32677a = objArr;
        this.f32678b = objArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object readResolve() {
        Object[] objArr = this.f32677a;
        boolean z3 = objArr instanceof W;
        Object[] objArr2 = this.f32678b;
        if (!z3) {
            B8.d dVar = new B8.d(objArr.length);
            for (int i7 = 0; i7 < objArr.length; i7++) {
                dVar.k(objArr[i7], objArr2[i7]);
            }
            return dVar.c();
        }
        W w9 = (W) objArr;
        B8.d dVar2 = new B8.d(w9.size());
        B0 it = w9.iterator();
        B0 it2 = ((F) objArr2).iterator();
        while (it.hasNext()) {
            dVar2.k(it.next(), it2.next());
        }
        return dVar2.c();
    }
}
