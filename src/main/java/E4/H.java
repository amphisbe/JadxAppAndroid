package E4;

import com.example.shortsky.data.JinbiInfoData;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8.f f2160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JinbiInfoData f2161c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(t8.f fVar, JinbiInfoData jinbiInfoData, N9.d dVar) {
        super(1, dVar);
        this.f2160b = fVar;
        this.f2161c = jinbiInfoData;
    }

    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new H(this.f2160b, this.f2161c, dVar);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((H) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2159a;
        if (i7 == 0) {
            I4.d.u(obj);
            String scene = this.f2161c.getScene();
            this.f2159a = 1;
            obj = C0404b.a(this.f2160b, scene, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return obj;
    }
}
