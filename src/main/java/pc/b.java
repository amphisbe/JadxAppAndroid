package pc;

import P9.c;
import Tb.j;
import Za.J;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f36107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f36109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(J j, c cVar) {
        super(cVar);
        this.f36109c = j;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f36108b = obj;
        this.f36110d |= Integer.MIN_VALUE;
        return this.f36109c.c(this);
    }
}
