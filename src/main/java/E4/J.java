package E4;

import com.example.shortsky.data.JinbiInfoData;
import d.AbstractActivityC3295p;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC3295p f2169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JinbiInfoData f2170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4.m f2171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W9.a f2172e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(AbstractActivityC3295p abstractActivityC3295p, JinbiInfoData jinbiInfoData, x4.m mVar, W9.a aVar, N9.d dVar) {
        super(1, dVar);
        this.f2169b = abstractActivityC3295p;
        this.f2170c = jinbiInfoData;
        this.f2171d = mVar;
        this.f2172e = aVar;
    }

    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new J(this.f2169b, this.f2170c, this.f2171d, this.f2172e, dVar);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((J) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2168a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f2168a = 1;
            obj = C0404b.b(this.f2169b, this.f2170c, this.f2171d, this.f2172e, this);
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
