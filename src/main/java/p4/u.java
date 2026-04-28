package p4;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f36012e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(0);
        this.f36012e = vVar;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f36012e.requireActivity().getDefaultViewModelProviderFactory();
    }
}
