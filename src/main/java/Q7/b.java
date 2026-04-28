package Q7;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static h a(Y1.h hVar, Ba.d dVar) {
        if (P7.a.f6379a.f27a) {
            return new h(hVar, dVar);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public abstract void b();

    public abstract void c(View view);

    public abstract void d();
}
