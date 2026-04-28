package k4;

import com.example.shortsky.data.JinbiInfoData;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f33856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JinbiInfoData f33857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f33859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33860e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, P9.c cVar) {
        super(cVar);
        this.f33859d = wVar;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33858c = obj;
        this.f33860e |= Integer.MIN_VALUE;
        return this.f33859d.h(0, null, null, this);
    }
}
