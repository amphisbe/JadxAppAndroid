package F4;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f2939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f2941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2942e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, P9.c cVar) {
        super(cVar);
        this.f2941d = jVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2940c = obj;
        this.f2942e |= Integer.MIN_VALUE;
        return this.f2941d.a(null, this);
    }
}
