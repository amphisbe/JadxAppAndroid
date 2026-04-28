package lb;

import J9.A;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends P9.i implements W9.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f34253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f34255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ J9.j f34256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ U9.h f34257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W9.p f34258h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(J9.j jVar, U9.h hVar, W9.p pVar, N9.d dVar) {
        super(2, dVar);
        this.f34256f = jVar;
        this.f34257g = hVar;
        this.f34258h = pVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        n nVar = new n(this.f34256f, this.f34257g, this.f34258h, dVar);
        nVar.f34255e = obj;
        return nVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((j) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        j jVar;
        Iterator it;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f34254d;
        Object obj2 = this.f34256f;
        if (i7 == 0) {
            I4.d.u(obj);
            j jVar2 = (j) this.f34255e;
            this.f34255e = jVar2;
            this.f34254d = 1;
            jVar2.f34248b = obj2;
            jVar2.f34247a = 3;
            jVar2.f34250d = this;
            Intrinsics.checkNotNullParameter(this, "frame");
            return aVar;
        }
        if (i7 == 1) {
            jVar = (j) this.f34255e;
            I4.d.u(obj);
            it = this.f34257g.iterator();
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f34253c;
            obj2 = this.f34252b;
            jVar = (j) this.f34255e;
            I4.d.u(obj);
        }
        if (!it.hasNext()) {
            return A.f4453a;
        }
        Object objInvoke = this.f34258h.invoke(obj2, it.next());
        this.f34255e = jVar;
        this.f34252b = objInvoke;
        this.f34253c = it;
        this.f34254d = 2;
        jVar.f34248b = objInvoke;
        jVar.f34247a = 3;
        jVar.f34250d = this;
        Intrinsics.checkNotNullParameter(this, "frame");
        return aVar;
    }
}
