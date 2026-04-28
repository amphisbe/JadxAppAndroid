package androidx.work;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes.dex */
public final class f extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f10377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f10379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f10380d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar, CoroutineWorker coroutineWorker, N9.d dVar) {
        super(2, dVar);
        this.f10379c = mVar;
        this.f10380d = coroutineWorker;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new f(this.f10379c, this.f10380d, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        m mVar;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f10378b;
        if (i7 == 0) {
            I4.d.u(obj);
            m mVar2 = this.f10379c;
            this.f10377a = mVar2;
            this.f10378b = 1;
            Object foregroundInfo = this.f10380d.getForegroundInfo(this);
            if (foregroundInfo == aVar) {
                return aVar;
            }
            mVar = mVar2;
            obj = foregroundInfo;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = this.f10377a;
            I4.d.u(obj);
        }
        mVar.f10425a.i(obj);
        return J9.A.f4453a;
    }
}
