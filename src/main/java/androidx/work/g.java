package androidx.work;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes.dex */
public final class g extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f10382b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CoroutineWorker coroutineWorker, N9.d dVar) {
        super(2, dVar);
        this.f10382b = coroutineWorker;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new g(this.f10382b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f10381a;
        CoroutineWorker coroutineWorker = this.f10382b;
        try {
            if (i7 == 0) {
                I4.d.u(obj);
                this.f10381a = 1;
                obj = coroutineWorker.doWork(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
            }
            coroutineWorker.getFuture().i((q) obj);
        } catch (Throwable th) {
            coroutineWorker.getFuture().j(th);
        }
        return J9.A.f4453a;
    }
}
