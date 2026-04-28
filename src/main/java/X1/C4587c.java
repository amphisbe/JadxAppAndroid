package x1;

import J9.A;
import P9.j;
import W9.p;
import android.net.Uri;
import android.view.InputEvent;
import ob.InterfaceC4131A;
import z1.C4739b;

/* JADX INFO: renamed from: x1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4587c extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f38687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f38688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InputEvent f38689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4587c(g gVar, Uri uri, InputEvent inputEvent, N9.d dVar) {
        super(2, dVar);
        this.f38687b = gVar;
        this.f38688c = uri;
        this.f38689d = inputEvent;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4587c(this.f38687b, this.f38688c, this.f38689d, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4587c) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38686a;
        if (i7 == 0) {
            I4.d.u(obj);
            C4739b c4739b = this.f38687b.f38697a;
            this.f38686a = 1;
            if (c4739b.c(this.f38688c, this.f38689d, this) == aVar) {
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
