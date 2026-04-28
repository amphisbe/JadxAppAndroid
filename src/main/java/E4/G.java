package E4;

import com.example.shortsky.data.JinbiInfoData;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8.f f2157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JinbiInfoData f2158c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(t8.f fVar, JinbiInfoData jinbiInfoData, N9.d dVar) {
        super(1, dVar);
        this.f2157b = fVar;
        this.f2158c = jinbiInfoData;
    }

    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new G(this.f2157b, this.f2158c, dVar);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((G) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2156a;
        if (i7 == 0) {
            I4.d.u(obj);
            String scene = this.f2158c.getScene();
            this.f2156a = 1;
            obj = C0404b.a(this.f2157b, scene, this);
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
