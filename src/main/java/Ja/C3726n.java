package ja;

import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4046B;

/* JADX INFO: renamed from: ja.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3726n extends AbstractC4046B {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f33487g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3726n(InterfaceC3787B module, Ia.c fqName, int i7) {
        super(module, fqName);
        this.f33487g = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(module, "module");
                Intrinsics.checkNotNullParameter(fqName, "fqName");
                super(module, fqName);
                break;
            default:
                break;
        }
    }

    @Override // ka.InterfaceC3792G
    public final /* bridge */ /* synthetic */ Sa.o v() {
        switch (this.f33487g) {
        }
        return Sa.n.f7370b;
    }
}
