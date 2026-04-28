package O9;

import N9.i;
import W9.p;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f6169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N9.d f6170c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(N9.d dVar, i iVar, p pVar, N9.d dVar2) {
        super(dVar, iVar);
        this.f6169b = pVar;
        this.f6170c = dVar2;
        Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        int i7 = this.f6168a;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f6168a = 2;
            I4.d.u(obj);
            return obj;
        }
        this.f6168a = 1;
        I4.d.u(obj);
        p pVar = this.f6169b;
        Intrinsics.checkNotNull(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        return ((p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(this.f6170c, this);
    }
}
