package u4;

import J9.A;
import W9.p;
import com.drake.statelayout.StateLayout;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StateLayout f37805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f37806c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(StateLayout stateLayout, j jVar, N9.d dVar) {
        super(2, dVar);
        this.f37805b = stateLayout;
        this.f37806c = jVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new h(this.f37805b, this.f37806c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d5 A[LOOP:2: B:50:0x01cf->B:52:0x01d5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021b A[LOOP:4: B:60:0x0215->B:62:0x021b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x027f  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u4.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
