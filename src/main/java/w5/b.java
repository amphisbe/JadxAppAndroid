package W5;

import android.graphics.Typeface;
import y6.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends D.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u0 f8103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f8104i;

    public b(d dVar, u0 u0Var) {
        this.f8104i = dVar;
        this.f8103h = u0Var;
    }

    @Override // D.b
    public final void g(int i7) {
        this.f8104i.f8119m = true;
        this.f8103h.z(i7);
    }

    @Override // D.b
    public final void h(Typeface typeface) {
        d dVar = this.f8104i;
        dVar.f8120n = Typeface.create(typeface, dVar.f8111c);
        dVar.f8119m = true;
        this.f8103h.A(dVar.f8120n, false);
    }
}
