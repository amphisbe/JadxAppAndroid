package E4;

import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f2286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f2287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2288i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(long j, String str, int i7, String str2, String str3, String str4, String str5, int i9, N9.d dVar) {
        super(2, dVar);
        this.f2281b = j;
        this.f2282c = str;
        this.f2283d = i7;
        this.f2284e = str2;
        this.f2285f = str3;
        this.f2286g = str4;
        this.f2287h = str5;
        this.f2288i = i9;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new k0(this.f2281b, this.f2282c, this.f2283d, this.f2284e, this.f2285f, this.f2286g, this.f2287h, this.f2288i, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((k0) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010a  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
