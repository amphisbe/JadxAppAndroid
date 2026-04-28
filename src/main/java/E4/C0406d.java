package E4;

import com.android.billingclient.api.Purchase;

/* JADX INFO: renamed from: E4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0406d extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Purchase f2238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0413k f2240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2241d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0406d(C0413k c0413k, P9.c cVar) {
        super(cVar);
        this.f2240c = c0413k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2239b = obj;
        this.f2241d |= Integer.MIN_VALUE;
        return this.f2240c.a(null, this);
    }
}
