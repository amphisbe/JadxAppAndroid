package E4;

import com.example.shortsky.data.JinbiInfoData;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ t8.f f2144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JinbiInfoData f2145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8.f f2146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W9.a f2147f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(JinbiInfoData jinbiInfoData, t8.f fVar, W9.a aVar, N9.d dVar, int i7) {
        super(3, dVar);
        this.f2142a = i7;
        this.f2145d = jinbiInfoData;
        this.f2146e = fVar;
        this.f2147f = aVar;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        t8.f fVar = (t8.f) obj2;
        N9.d dVar = (N9.d) obj3;
        switch (this.f2142a) {
            case 0:
                D d9 = new D(this.f2145d, this.f2146e, this.f2147f, dVar, 0);
                d9.f2144c = fVar;
                return d9.invokeSuspend(J9.A.f4453a);
            default:
                D d10 = new D(this.f2145d, this.f2146e, this.f2147f, dVar, 1);
                d10.f2144c = fVar;
                return d10.invokeSuspend(J9.A.f4453a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0176  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.D.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
