package m4;

import J9.A;
import W9.p;
import com.example.shortsky.modules.h5.H5Activity;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: m4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3913d extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3917h f34489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34490b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3913d(C3917h c3917h, String str, N9.d dVar) {
        super(2, dVar);
        this.f34489a = c3917h;
        this.f34490b = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3913d(this.f34489a, this.f34490b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C3913d c3913d = (C3913d) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        c3913d.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        boolean zAreEqual = Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName());
        String str = this.f34490b;
        C3917h c3917h = this.f34489a;
        if (zAreEqual) {
            c3917h.a(null, str);
        } else {
            H5Activity activity = c3917h.f34492a;
            androidx.viewpager.widget.b bVar = new androidx.viewpager.widget.b(8, c3917h, str);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter("draw_video", "position");
            boolean z3 = M3.c.f5634a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter("draw_video", "position");
            M3.c.b(0, bVar, activity, "draw_video");
        }
        return A.f4453a;
    }
}
