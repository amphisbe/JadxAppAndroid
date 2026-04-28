package v4;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f38176e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar) {
        super(0);
        this.f38176e = xVar;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f38176e.requireActivity().getDefaultViewModelProviderFactory();
    }
}
