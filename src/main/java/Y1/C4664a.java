package y1;

import A1.g;
import J9.A;
import N9.d;
import P9.j;
import W9.p;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: y1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4664a extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4665b f39228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A1.a f39229c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4664a(C4665b c4665b, A1.a aVar, d dVar) {
        super(2, dVar);
        this.f39228b = c4665b;
        this.f39229c = aVar;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        return new C4664a(this.f39228b, this.f39229c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4664a) create((InterfaceC4131A) obj, (d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f39227a;
        if (i7 == 0) {
            I4.d.u(obj);
            g gVar = this.f39228b.f39230a;
            this.f39227a = 1;
            obj = gVar.b(this.f39229c, this);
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
