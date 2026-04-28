package q3;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f36255f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(y yVar, int i7) {
        super(0);
        this.f36254e = i7;
        this.f36255f = yVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f36254e) {
            case 0:
                return this.f36255f.requireActivity().getViewModelStore();
            default:
                return this.f36255f.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
