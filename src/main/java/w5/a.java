package W5;

import android.graphics.Typeface;
import y6.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Typeface f8100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V6.c f8101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8102f;

    public a(V6.c cVar, Typeface typeface) {
        this.f8100d = typeface;
        this.f8101e = cVar;
    }

    @Override // y6.u0
    public final void A(Typeface typeface, boolean z3) {
        if (this.f8102f) {
            return;
        }
        R5.b bVar = (R5.b) this.f8101e.f7952b;
        if (bVar.j(typeface)) {
            bVar.h(false);
        }
    }

    @Override // y6.u0
    public final void z(int i7) {
        if (this.f8102f) {
            return;
        }
        R5.b bVar = (R5.b) this.f8101e.f7952b;
        if (bVar.j(this.f8100d)) {
            bVar.h(false);
        }
    }
}
