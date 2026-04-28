package v4;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v4.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4519C extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4520D f38126e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4519C(C4520D c4520d) {
        super(0);
        this.f38126e = c4520d;
    }

    @Override // W9.a
    public final Object invoke() {
        return this.f38126e.requireActivity().getDefaultViewModelProviderFactory();
    }
}
