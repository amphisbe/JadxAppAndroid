package x1;

import J9.A;
import P9.j;
import W9.p;
import android.net.Uri;
import ob.InterfaceC4131A;
import z1.C4739b;

/* JADX INFO: renamed from: x1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4588d extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f38691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f38692c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4588d(g gVar, Uri uri, N9.d dVar) {
        super(2, dVar);
        this.f38691b = gVar;
        this.f38692c = uri;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4588d(this.f38691b, this.f38692c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4588d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38690a;
        if (i7 == 0) {
            I4.d.u(obj);
            C4739b c4739b = this.f38691b.f38697a;
            this.f38690a = 1;
            if (c4739b.d(this.f38692c, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return A.f4453a;
    }
}
