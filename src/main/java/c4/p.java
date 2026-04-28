package C4;

import com.android.billingclient.api.Purchase;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W9.a f911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Purchase f912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f916g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, P9.c cVar) {
        super(cVar);
        this.f915f = qVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f914e = obj;
        this.f916g |= Integer.MIN_VALUE;
        return this.f915f.e(null, this);
    }
}
