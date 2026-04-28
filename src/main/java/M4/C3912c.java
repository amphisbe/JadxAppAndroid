package m4;

import E4.b0;
import J9.A;
import W9.p;
import i4.C3677h;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: m4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3912c extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3917h f34487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34488b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3912c(C3917h c3917h, String str, N9.d dVar) {
        super(2, dVar);
        this.f34487a = c3917h;
        this.f34488b = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3912c(this.f34487a, this.f34488b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C3912c c3912c = (C3912c) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        c3912c.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        C3917h c3917h = this.f34487a;
        c3917h.getClass();
        String str = this.f34488b;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c3917h.f34494c = str;
        b0.p(new C3677h(1));
        return A.f4453a;
    }
}
