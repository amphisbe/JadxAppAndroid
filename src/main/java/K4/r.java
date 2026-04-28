package k4;

import J9.A;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f33841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f33843e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(w wVar, int i7, String str, N9.d dVar, int i9) {
        super(3, dVar);
        this.f33839a = i9;
        this.f33841c = wVar;
        this.f33842d = i7;
        this.f33843e = str;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        N9.d dVar = (N9.d) obj3;
        switch (this.f33839a) {
            case 0:
                return new r(this.f33841c, this.f33842d, this.f33843e, dVar, 0).invokeSuspend(A.f4453a);
            case 1:
                return new r(this.f33841c, this.f33842d, this.f33843e, dVar, 1).invokeSuspend(A.f4453a);
            default:
                return new r(this.f33841c, this.f33842d, this.f33843e, dVar, 2).invokeSuspend(A.f4453a);
        }
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f33839a) {
            case 0:
                O9.a aVar = O9.a.f6161a;
                int i7 = this.f33840b;
                if (i7 == 0) {
                    I4.d.u(obj);
                    this.f33840b = 1;
                    if (w.d(this.f33841c, this.f33842d, this.f33843e, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return A.f4453a;
            case 1:
                O9.a aVar2 = O9.a.f6161a;
                int i9 = this.f33840b;
                if (i9 == 0) {
                    I4.d.u(obj);
                    this.f33840b = 1;
                    if (w.d(this.f33841c, this.f33842d, this.f33843e, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return A.f4453a;
            default:
                O9.a aVar3 = O9.a.f6161a;
                int i10 = this.f33840b;
                if (i10 == 0) {
                    I4.d.u(obj);
                    this.f33840b = 1;
                    if (w.e(this.f33841c, this.f33842d, this.f33843e, this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return A.f4453a;
        }
    }
}
