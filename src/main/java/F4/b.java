package F4;

import J9.A;
import W9.p;
import android.app.Activity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f2924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f2925c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, Activity activity, N9.d dVar) {
        super(2, dVar);
        this.f2924b = fVar;
        this.f2925c = activity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new b(this.f2924b, this.f2925c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2923a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f2923a = 1;
            obj = this.f2924b.a(this.f2925c, this);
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
