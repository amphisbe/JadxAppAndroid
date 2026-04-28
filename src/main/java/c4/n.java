package C4;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f900e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, P9.c cVar) {
        super(cVar);
        this.f899d = qVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f898c = obj;
        this.f900e |= Integer.MIN_VALUE;
        return this.f899d.b(this);
    }
}
