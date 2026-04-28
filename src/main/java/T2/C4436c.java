package t2;

import p2.C4192d;
import p2.i;
import p2.o;

/* JADX INFO: renamed from: t2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4436c implements InterfaceC4438e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r2.a f37426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f37427b;

    public C4436c(r2.a aVar, i iVar) {
        this.f37426a = aVar;
        this.f37427b = iVar;
    }

    @Override // t2.InterfaceC4438e
    public final void a() {
        i iVar = this.f37427b;
        boolean z3 = iVar instanceof o;
        r2.a aVar = this.f37426a;
        if (z3) {
            aVar.f(((o) iVar).f35909a);
        } else if (iVar instanceof C4192d) {
            aVar.f(((C4192d) iVar).f35843a);
        }
    }
}
