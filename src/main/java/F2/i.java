package f2;

import J9.A;
import W9.p;
import android.graphics.Bitmap;
import java.util.ArrayList;
import k2.C3759l;
import ob.InterfaceC4131A;
import q2.C4249f;

/* JADX INFO: loaded from: classes.dex */
public final class i extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p2.h f31760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f31761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4249f f31762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3429c f31763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f31764f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p2.h hVar, k kVar, C4249f c4249f, C3429c c3429c, Bitmap bitmap, N9.d dVar) {
        super(2, dVar);
        this.f31760b = hVar;
        this.f31761c = kVar;
        this.f31762d = c4249f;
        this.f31763e = c3429c;
        this.f31764f = bitmap;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new i(this.f31760b, this.f31761c, this.f31762d, this.f31763e, this.f31764f, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31759a;
        if (i7 == 0) {
            I4.d.u(obj);
            ArrayList arrayList = this.f31761c.f31773h;
            boolean z3 = this.f31764f != null;
            p2.h hVar = this.f31760b;
            C3759l c3759l = new C3759l(hVar, arrayList, 0, hVar, this.f31762d, this.f31763e, z3);
            this.f31759a = 1;
            obj = c3759l.b(hVar, this);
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
