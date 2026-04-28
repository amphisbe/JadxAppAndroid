package Z6;

import xb.InterfaceC4636a;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC4636a f8864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f8865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f8866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8867e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, P9.c cVar) {
        super(cVar);
        this.f8866d = eVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f8865c = obj;
        this.f8867e |= Integer.MIN_VALUE;
        return this.f8866d.d(this);
    }
}
