package o4;

import J9.A;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f35461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f35462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f35463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f35464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Collection f35465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f35467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f35468h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, int i7, N9.d dVar) {
        super(2, dVar);
        this.f35467g = qVar;
        this.f35468h = i7;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new o(this.f35467g, this.f35468h, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0093 A[Catch: all -> 0x00d4, Exception -> 0x00d6, TryCatch #6 {Exception -> 0x00d6, all -> 0x00d4, blocks: (B:33:0x008d, B:35:0x0093, B:37:0x009b, B:52:0x00d8, B:53:0x00df, B:54:0x00e0, B:57:0x00fe, B:60:0x010c, B:32:0x007c), top: B:101:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf A[Catch: all -> 0x003a, Exception -> 0x003e, TryCatch #7 {Exception -> 0x003e, all -> 0x003a, blocks: (B:16:0x0035, B:41:0x00bb, B:43:0x00bf, B:44:0x00c6, B:45:0x00cd), top: B:99:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6 A[Catch: all -> 0x003a, Exception -> 0x003e, TryCatch #7 {Exception -> 0x003e, all -> 0x003a, blocks: (B:16:0x0035, B:41:0x00bb, B:43:0x00bf, B:44:0x00c6, B:45:0x00cd), top: B:99:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0 A[Catch: all -> 0x00d4, Exception -> 0x00d6, TryCatch #6 {Exception -> 0x00d6, all -> 0x00d4, blocks: (B:33:0x008d, B:35:0x0093, B:37:0x009b, B:52:0x00d8, B:53:0x00df, B:54:0x00e0, B:57:0x00fe, B:60:0x010c, B:32:0x007c), top: B:101:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00b7 -> B:41:0x00bb). Please report as a decompilation issue!!! */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
