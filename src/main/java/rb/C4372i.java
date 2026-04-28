package rb;

import kotlin.jvm.internal.Ref;
import sb.AbstractC4422c;

/* JADX INFO: renamed from: rb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4372i extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f37097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f37098c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4372i(N9.d dVar, Ref.ObjectRef objectRef, InterfaceC4369f interfaceC4369f) {
        super(1, dVar);
        this.f37097b = interfaceC4369f;
        this.f37098c = objectRef;
    }

    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new C4372i(dVar, this.f37098c, this.f37097b);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((C4372i) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37096a;
        Ref.ObjectRef objectRef = this.f37098c;
        if (i7 == 0) {
            I4.d.u(obj);
            G1.a aVar2 = AbstractC4422c.f37301b;
            Object obj2 = objectRef.element;
            if (obj2 == aVar2) {
                obj2 = null;
            }
            this.f37096a = 1;
            if (this.f37097b.emit(obj2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        objectRef.element = null;
        return J9.A.f4453a;
    }
}
