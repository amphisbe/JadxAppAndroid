package M;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0575l0 extends P9.i implements W9.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f5536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0575l0(View view, N9.d dVar) {
        super(2, dVar);
        this.f5536d = view;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C0575l0 c0575l0 = new C0575l0(this.f5536d, dVar);
        c0575l0.f5535c = obj;
        return c0575l0;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0575l0) create((lb.j) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f5534b;
        View view = this.f5536d;
        if (i7 == 0) {
            I4.d.u(obj);
            lb.j jVar = (lb.j) this.f5535c;
            this.f5535c = jVar;
            this.f5534b = 1;
            jVar.f34248b = view;
            jVar.f34247a = 3;
            jVar.f34250d = this;
            Intrinsics.checkNotNullParameter(this, "frame");
            return aVar;
        }
        J9.A a3 = J9.A.f4453a;
        if (i7 == 1) {
            lb.j jVar2 = (lb.j) this.f5535c;
            I4.d.u(obj);
            if (view instanceof ViewGroup) {
                this.f5535c = null;
                this.f5534b = 2;
                jVar2.getClass();
                I i9 = new I(new C0573k0((ViewGroup) view), C0571j0.f5531e);
                if (i9.f5478c.hasNext()) {
                    jVar2.f34249c = i9;
                    jVar2.f34247a = 2;
                    jVar2.f34250d = this;
                    Intrinsics.checkNotNullParameter(this, "frame");
                    obj2 = aVar;
                } else {
                    obj2 = a3;
                }
                if (obj2 != aVar) {
                    obj2 = a3;
                }
                if (obj2 == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return a3;
    }
}
