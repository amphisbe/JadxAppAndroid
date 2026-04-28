package f4;

import com.example.shortsky.modules.drama.DramaPlayActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: f4.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3463n extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31886a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3463n(DramaPlayActivity dramaPlayActivity, N9.d dVar) {
        super(2, dVar);
        this.f31886a = dramaPlayActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3463n(this.f31886a, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C3463n c3463n = (C3463n) create((InterfaceC4131A) obj, (N9.d) obj2);
        J9.A a3 = J9.A.f4453a;
        c3463n.invokeSuspend(a3);
        return a3;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001d  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.C3463n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
