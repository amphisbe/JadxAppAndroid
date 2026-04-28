package p4;

import kotlin.jvm.internal.Ref;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref.ObjectRef f35998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f36001d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(int i7, q qVar, N9.d dVar) {
        super(2, dVar);
        this.f36000c = i7;
        this.f36001d = qVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new p(this.f36000c, this.f36001d, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ff  */
    /* JADX WARN: Type inference failed for: r10v0, types: [T, com.example.shortsky.model.PageModel] */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p4.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
