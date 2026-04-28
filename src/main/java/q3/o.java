package q3;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f36228f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(p pVar, int i7) {
        super(0);
        this.f36227e = i7;
        this.f36228f = pVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f36227e) {
            case 0:
                return this.f36228f.requireActivity().getViewModelStore();
            default:
                return this.f36228f.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
