package E4;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class X extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f2214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedHashMap f2215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f2218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2219f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(b0 b0Var, P9.c cVar) {
        super(cVar);
        this.f2218e = b0Var;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f2217d = obj;
        this.f2219f |= Integer.MIN_VALUE;
        return this.f2218e.i(this);
    }
}
