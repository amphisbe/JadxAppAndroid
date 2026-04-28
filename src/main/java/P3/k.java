package p3;

import com.chuckerteam.chucker.internal.ui.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MainActivity f35955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnumC4197e f35956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainActivity f35958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35959e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MainActivity mainActivity, P9.c cVar) {
        super(cVar);
        this.f35958d = mainActivity;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f35957c = obj;
        this.f35959e |= Integer.MIN_VALUE;
        return MainActivity.i(this.f35958d, null, this);
    }
}
