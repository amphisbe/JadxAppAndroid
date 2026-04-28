package v4;

import com.example.shortsky.model.VideoModel;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r3.d f38181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r3.b f38182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoModel f38183d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(r3.d dVar, r3.b bVar, VideoModel videoModel, N9.d dVar2) {
        super(2, dVar2);
        this.f38181b = dVar;
        this.f38182c = bVar;
        this.f38183d = videoModel;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new z(this.f38181b, this.f38182c, this.f38183d, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((z) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38180a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f38180a = 1;
            if (AbstractC4133C.k(300L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        r3.d dVar = this.f38181b;
        dVar.i().remove(this.f38182c.q());
        dVar.i().add(0, this.f38183d);
        dVar.q(dVar.i());
        return J9.A.f4453a;
    }
}
