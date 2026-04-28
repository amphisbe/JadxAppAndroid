package sb;

import J9.A;
import rb.InterfaceC4369f;
import tb.AbstractC4469g;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements InterfaceC4369f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N9.i f37354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f37355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f37356c;

    public z(InterfaceC4369f interfaceC4369f, N9.i iVar) {
        this.f37354a = iVar;
        this.f37355b = AbstractC4469g.l(iVar);
        this.f37356c = new y(interfaceC4369f, null);
    }

    @Override // rb.InterfaceC4369f
    public final Object emit(Object obj, N9.d dVar) {
        Object objB = AbstractC4422c.b(this.f37354a, obj, this.f37355b, this.f37356c, dVar);
        return objB == O9.a.f6161a ? objB : A.f4453a;
    }
}
