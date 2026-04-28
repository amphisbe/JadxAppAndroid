package v4;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v4.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4518B extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4520D f38125f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4518B(C4520D c4520d, int i7) {
        super(0);
        this.f38124e = i7;
        this.f38125f = c4520d;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38124e) {
            case 0:
                return this.f38125f.requireActivity().getViewModelStore();
            default:
                return this.f38125f.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
