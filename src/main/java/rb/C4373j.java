package rb;

import kotlin.jvm.internal.Ref;
import sb.AbstractC4422c;

/* JADX INFO: renamed from: rb.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4373j extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref.ObjectRef f37099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f37101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f37102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f37103e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4373j(N9.d dVar, Ref.ObjectRef objectRef, InterfaceC4369f interfaceC4369f) {
        super(2, dVar);
        this.f37102d = objectRef;
        this.f37103e = interfaceC4369f;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C4373j c4373j = new C4373j(dVar, this.f37102d, this.f37103e);
        c4373j.f37101c = obj;
        return c4373j;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4373j) create(new qb.q(((qb.q) obj).f36511a), (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [G1.a, T] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37100b;
        if (i7 == 0) {
            I4.d.u(obj);
            ?? r7 = ((qb.q) this.f37101c).f36511a;
            boolean z3 = r7 instanceof qb.p;
            objectRef = this.f37102d;
            if (!z3) {
                objectRef.element = r7;
            }
            if (z3) {
                qb.o oVar = r7 instanceof qb.o ? (qb.o) r7 : null;
                Throwable th = oVar != null ? oVar.f36509a : null;
                if (th != null) {
                    throw th;
                }
                Object obj2 = objectRef.element;
                if (obj2 != null) {
                    Object obj3 = obj2 != AbstractC4422c.f37301b ? obj2 : null;
                    this.f37101c = r7;
                    this.f37099a = objectRef;
                    this.f37100b = 1;
                    if (this.f37103e.emit(obj3, this) == aVar) {
                        return aVar;
                    }
                    objectRef2 = objectRef;
                }
                objectRef.element = AbstractC4422c.f37303d;
            }
            return J9.A.f4453a;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef2 = this.f37099a;
        I4.d.u(obj);
        objectRef = objectRef2;
        objectRef.element = AbstractC4422c.f37303d;
        return J9.A.f4453a;
    }
}
