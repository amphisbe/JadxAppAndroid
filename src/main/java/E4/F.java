package E4;

import com.example.shortsky.data.JinbiInfoData;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t8.f f2154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JinbiInfoData f2155d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(t8.f fVar, JinbiInfoData jinbiInfoData, N9.d dVar, int i7) {
        super(3, dVar);
        this.f2152a = i7;
        this.f2154c = fVar;
        this.f2155d = jinbiInfoData;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        N9.d dVar = (N9.d) obj3;
        switch (this.f2152a) {
            case 0:
                return new F(this.f2154c, this.f2155d, dVar, 0).invokeSuspend(J9.A.f4453a);
            default:
                return new F(this.f2154c, this.f2155d, dVar, 1).invokeSuspend(J9.A.f4453a);
        }
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f2152a) {
            case 0:
                O9.a aVar = O9.a.f6161a;
                int i7 = this.f2153b;
                if (i7 == 0) {
                    I4.d.u(obj);
                    String scene = this.f2155d.getScene();
                    this.f2153b = 1;
                    if (C0404b.a(this.f2154c, scene, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return J9.A.f4453a;
            default:
                O9.a aVar2 = O9.a.f6161a;
                int i9 = this.f2153b;
                if (i9 == 0) {
                    I4.d.u(obj);
                    String scene2 = this.f2155d.getScene();
                    this.f2153b = 1;
                    if (C0404b.a(this.f2154c, scene2, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return J9.A.f4453a;
        }
    }
}
