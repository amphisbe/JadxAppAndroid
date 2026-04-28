package F4;

import J9.A;
import W9.p;
import android.net.Uri;
import com.example.shortsky.modules.launch.LaunchActivity;
import kotlin.jvm.internal.Intrinsics;
import ob.F0;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LaunchActivity f2932b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(LaunchActivity launchActivity, N9.d dVar) {
        super(2, dVar);
        this.f2932b = launchActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new d(this.f2932b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String queryParameter;
        String queryParameter2;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2931a;
        if (i7 == 0) {
            I4.d.u(obj);
            c cVar = new c(this.f2932b, null);
            this.f2931a = 1;
            obj = F0.c(5000L, cVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        k kVar = (k) obj;
        if (kVar == null) {
            return null;
        }
        int i9 = kVar.f2948c;
        Uri uri = kVar.f2946a;
        if (i9 == 0) {
            if (uri == null || (queryParameter2 = uri.getQueryParameter("r_id")) == null) {
                queryParameter2 = "0";
            }
            kVar.f2948c = com.facebook.appevents.i.D(queryParameter2);
        }
        if (uri == null || (queryParameter = uri.getQueryParameter("page_type")) == null) {
            queryParameter = "";
        }
        Intrinsics.checkNotNullParameter(queryParameter, "<set-?>");
        kVar.f2949d = queryParameter;
        return kVar;
    }
}
