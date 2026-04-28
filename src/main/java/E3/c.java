package E3;

import J9.A;
import P9.j;
import W9.p;
import com.example.shortsky.App;
import com.google.android.gms.ads.MobileAds;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ App f2126a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(App app, N9.d dVar) {
        super(2, dVar);
        this.f2126a = app;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new c(this.f2126a, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        cVar.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        MobileAds.initialize(this.f2126a, new b());
        return A.f4453a;
    }
}
