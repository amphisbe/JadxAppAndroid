package sb;

import J9.A;
import kotlin.jvm.internal.Intrinsics;
import o4.C4113f;
import ob.AbstractC4133C;
import rb.InterfaceC4369f;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends P9.c implements InterfaceC4369f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4369f f37341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N9.i f37342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N9.i f37344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N9.d f37345e;

    public s(InterfaceC4369f interfaceC4369f, N9.i iVar) {
        super(q.f37339a, N9.j.f5971a);
        this.f37341a = interfaceC4369f;
        this.f37342b = iVar;
        this.f37343c = ((Number) iVar.fold(0, new C4113f(11))).intValue();
    }

    public final Object a(N9.d dVar, Object obj) {
        N9.i context = dVar.getContext();
        AbstractC4133C.m(context);
        N9.i iVar = this.f37344d;
        if (iVar != context) {
            if (iVar instanceof m) {
                throw new IllegalStateException(mb.m.D("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((m) iVar).f37334b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new A4.f(this, 11))).intValue() != this.f37343c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f37342b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f37344d = context;
        }
        this.f37345e = dVar;
        W9.q qVar = u.f37347a;
        InterfaceC4369f interfaceC4369f = this.f37341a;
        Intrinsics.checkNotNull(interfaceC4369f, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = qVar.invoke(interfaceC4369f, obj, this);
        if (!Intrinsics.areEqual(objInvoke, O9.a.f6161a)) {
            this.f37345e = null;
        }
        return objInvoke;
    }

    @Override // rb.InterfaceC4369f
    public final Object emit(Object obj, N9.d frame) {
        try {
            Object objA = a(frame, obj);
            O9.a aVar = O9.a.f6161a;
            if (objA == aVar) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
            return objA == aVar ? objA : A.f4453a;
        } catch (Throwable th) {
            this.f37344d = new m(frame.getContext(), th);
            throw th;
        }
    }

    @Override // P9.a, P9.d
    public final P9.d getCallerFrame() {
        N9.d dVar = this.f37345e;
        if (dVar instanceof P9.d) {
            return (P9.d) dVar;
        }
        return null;
    }

    @Override // P9.c, N9.d
    public final N9.i getContext() {
        N9.i iVar = this.f37344d;
        return iVar == null ? N9.j.f5971a : iVar;
    }

    @Override // P9.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        Throwable thA = J9.l.a(obj);
        if (thA != null) {
            this.f37344d = new m(getContext(), thA);
        }
        N9.d dVar = this.f37345e;
        if (dVar != null) {
            dVar.resumeWith(obj);
        }
        return O9.a.f6161a;
    }
}
