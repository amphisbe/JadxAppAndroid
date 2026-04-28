package sb;

import J9.A;
import java.util.concurrent.atomic.AtomicInteger;
import ob.InterfaceC4131A;
import rb.InterfaceC4368e;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4368e[] f37320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f37322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb.j f37323e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(InterfaceC4368e[] interfaceC4368eArr, int i7, AtomicInteger atomicInteger, qb.j jVar, N9.d dVar) {
        super(2, dVar);
        this.f37320b = interfaceC4368eArr;
        this.f37321c = i7;
        this.f37322d = atomicInteger;
        this.f37323e = jVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new k(this.f37320b, this.f37321c, this.f37322d, this.f37323e, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37319a;
        AtomicInteger atomicInteger = this.f37322d;
        qb.j jVar = this.f37323e;
        try {
            if (i7 == 0) {
                I4.d.u(obj);
                InterfaceC4368e[] interfaceC4368eArr = this.f37320b;
                int i9 = this.f37321c;
                InterfaceC4368e interfaceC4368e = interfaceC4368eArr[i9];
                j jVar2 = new j(jVar, i9);
                this.f37319a = 1;
                if (interfaceC4368e.collect(jVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                jVar.i(null);
            }
            return A.f4453a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                jVar.i(null);
            }
        }
    }
}
