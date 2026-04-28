package O9;

import P9.h;
import W9.p;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f6166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N9.d f6167c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(N9.d dVar, N9.d dVar2, p pVar) {
        super(dVar);
        this.f6166b = pVar;
        this.f6167c = dVar2;
        Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        int i7 = this.f6165a;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f6165a = 2;
            I4.d.u(obj);
            return obj;
        }
        this.f6165a = 1;
        I4.d.u(obj);
        p pVar = this.f6166b;
        Intrinsics.checkNotNull(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        return ((p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(this.f6167c, this);
    }
}
