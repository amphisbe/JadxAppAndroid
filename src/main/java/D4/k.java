package D4;

import com.example.shortsky.data.GiftCardData;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f1453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GiftCardData f1454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f1456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1457e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, P9.c cVar) {
        super(cVar);
        this.f1456d = lVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f1455c = obj;
        this.f1457e |= Integer.MIN_VALUE;
        return this.f1456d.d(this);
    }
}
