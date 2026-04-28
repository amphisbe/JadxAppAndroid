package p4;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f36011f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(v vVar, int i7) {
        super(0);
        this.f36010e = i7;
        this.f36011f = vVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f36010e) {
            case 0:
                return this.f36011f.requireActivity().getViewModelStore();
            default:
                return this.f36011f.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
