package v4;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f38175f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(x xVar, int i7) {
        super(0);
        this.f38174e = i7;
        this.f38175f = xVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38174e) {
            case 0:
                return this.f38175f.requireActivity().getViewModelStore();
            default:
                return this.f38175f.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
