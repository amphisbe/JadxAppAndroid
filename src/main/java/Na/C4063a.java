package na;

import Za.AbstractC0664c;
import Za.c0;
import java.util.List;

/* JADX INFO: renamed from: na.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4063a implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC4064b f35094b;

    public /* synthetic */ C4063a(AbstractC4064b abstractC4064b, int i7) {
        this.f35093a = i7;
        this.f35094b = abstractC4064b;
    }

    @Override // W9.a
    public final Object invoke() {
        AbstractC4064b abstractC4064b = this.f35094b;
        switch (this.f35093a) {
            case 0:
                Sa.o oVarK = abstractC4064b.K();
                Aa.b bVar = new Aa.b(this, 15);
                bb.i iVar = c0.f8969a;
                if (bb.l.f(abstractC4064b)) {
                    return bb.l.c(bb.k.k, abstractC4064b.toString());
                }
                Za.P pL = abstractC4064b.l();
                if (pL == null) {
                    c0.a(12);
                    throw null;
                }
                if (oVarK == null) {
                    c0.a(13);
                    throw null;
                }
                List listD = c0.d(pL.getParameters());
                Za.K.f8938b.getClass();
                return AbstractC0664c.x(Za.K.f8939c, pL, listD, false, oVarK, bVar);
            case 1:
                return new Sa.i(abstractC4064b.K());
            default:
                return new C4082t(abstractC4064b);
        }
    }
}
