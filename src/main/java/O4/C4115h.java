package o4;

import com.example.shortsky.modules.help.HelpCenterActivity;

/* JADX INFO: renamed from: o4.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4115h extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HelpCenterActivity f35446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HelpCenterActivity f35448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35449d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4115h(HelpCenterActivity helpCenterActivity, P9.c cVar) {
        super(cVar);
        this.f35448c = helpCenterActivity;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f35447b = obj;
        this.f35449d |= Integer.MIN_VALUE;
        return HelpCenterActivity.s(this.f35448c, this);
    }
}
