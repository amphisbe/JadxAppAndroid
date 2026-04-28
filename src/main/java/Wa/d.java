package Wa;

import Da.C;
import Da.E;
import Da.K;
import Da.L;
import Ka.g;
import Va.j;
import Xa.t;
import Y1.h;
import Ya.o;
import ka.InterfaceC3787B;
import ka.InterfaceC3792G;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;
import na.AbstractC4046B;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends AbstractC4046B implements InterfaceC3792G {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ea.a f8133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4015c f8134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f8135i;
    public E j;
    public t k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Ia.c fqName, o storageManager, InterfaceC3787B module, E proto, Ea.a metadataVersion) {
        super(module, fqName);
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f8133g = metadataVersion;
        L l9 = proto.f1574d;
        Intrinsics.checkNotNullExpressionValue(l9, "getStrings(...)");
        K k = proto.f1575e;
        Intrinsics.checkNotNullExpressionValue(k, "getQualifiedNames(...)");
        C4015c c4015c = new C4015c(l9, k);
        this.f8134h = c4015c;
        this.f8135i = new h(proto, c4015c, metadataVersion, new Aa.b(this, 11));
        this.j = proto;
    }

    public final void G0(j components) {
        Intrinsics.checkNotNullParameter(components, "components");
        E e2 = this.j;
        if (e2 == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.j = null;
        C c5 = e2.f1576f;
        Intrinsics.checkNotNullExpressionValue(c5, "getPackage(...)");
        this.k = new t(this, c5, this.f8134h, this.f8133g, null, components, "scope of " + this, new g(this, 6));
    }

    @Override // na.AbstractC4046B, na.AbstractC4074l
    public final String toString() {
        return "builtins package fragment for " + this.f35045e + " from " + Pa.e.j(this);
    }

    @Override // ka.InterfaceC3792G
    public final Sa.o v() {
        t tVar = this.k;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_memberScope");
        return null;
    }
}
