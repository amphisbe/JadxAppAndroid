package Gb;

import J9.C0493b;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0493b f3455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Aa.e f3456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap f3457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Aa.e f3460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3461g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Aa.e eVar, P9.a aVar) {
        super(aVar);
        this.f3460f = eVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f3459e = obj;
        this.f3461g |= Integer.MIN_VALUE;
        return Aa.e.d(this.f3460f, null, this);
    }
}
