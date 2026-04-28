package k4;

import com.example.shortsky.model.WithdrawModel;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WithdrawModel f33862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f33864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33865e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, P9.c cVar) {
        super(cVar);
        this.f33864d = wVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33863c = obj;
        this.f33865e |= Integer.MIN_VALUE;
        return this.f33864d.j(0, null, this);
    }
}
