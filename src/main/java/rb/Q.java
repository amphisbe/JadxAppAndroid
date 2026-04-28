package rb;

import qb.EnumC4291a;

/* JADX INFO: loaded from: classes4.dex */
public final class Q implements a0, InterfaceC4368e, sb.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P f37027a;

    public Q(P p7) {
        this.f37027a = p7;
    }

    @Override // rb.InterfaceC4368e
    public final Object collect(InterfaceC4369f interfaceC4369f, N9.d dVar) {
        ((c0) this.f37027a).collect(interfaceC4369f, dVar);
        return O9.a.f6161a;
    }

    @Override // rb.a0
    public final Object getValue() {
        return ((c0) this.f37027a).getValue();
    }

    @Override // sb.p
    public final InterfaceC4368e j(N9.i iVar, int i7, EnumC4291a enumC4291a) {
        return (((i7 < 0 || i7 >= 2) && i7 != -2) || enumC4291a != EnumC4291a.f36457b) ? W.k(this, iVar, i7, enumC4291a) : this;
    }
}
