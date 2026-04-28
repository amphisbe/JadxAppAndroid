package o3;

import J9.A;
import android.app.Activity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f35413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f35414b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(p pVar, Activity activity, N9.d dVar) {
        super(2, dVar);
        this.f35413a = pVar;
        this.f35414b = activity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new r(this.f35413a, this.f35414b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        return com.bumptech.glide.c.w(this.f35413a, this.f35414b);
    }
}
