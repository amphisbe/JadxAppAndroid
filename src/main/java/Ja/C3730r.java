package ja;

import K9.y;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import ka.InterfaceC3792G;
import ka.InterfaceC3796K;
import kotlin.jvm.internal.Intrinsics;
import na.z;
import pa.C4227c;

/* JADX INFO: renamed from: ja.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3730r implements InterfaceC3796K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ya.l f33500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f33501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Va.j f33502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.j f33503d;

    public C3730r(Ya.l storageManager, C4227c finder, z moduleDescriptor) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        this.f33500a = storageManager;
        this.f33501b = moduleDescriptor;
        this.f33503d = storageManager.c(new Aa.b(this, 9));
    }

    @Override // ka.InterfaceC3793H
    public final List a(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return K9.p.g0(this.f33503d.invoke(fqName));
    }

    @Override // ka.InterfaceC3796K
    public final void b(Ia.c fqName, ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        jb.m.b(packageFragments, this.f33503d.invoke(fqName));
    }

    @Override // ka.InterfaceC3796K
    public final boolean c(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Ya.j jVar = this.f33503d;
        Object obj = ((ConcurrentHashMap) jVar.f8679c).get(fqName);
        return ((obj == null || obj == Ya.k.f8682b) ? e(fqName) : (InterfaceC3792G) jVar.invoke(fqName)) == null;
    }

    @Override // ka.InterfaceC3793H
    public final Collection d(Ia.c fqName, W9.l nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return y.f4884a;
    }

    public final Wa.d e(Ia.c packageFqName) {
        InputStream inputStreamA;
        Intrinsics.checkNotNullParameter(packageFqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        if (packageFqName.h(ha.p.k)) {
            Wa.a.f8130m.getClass();
            inputStreamA = Wa.e.a(Wa.a.a(packageFqName));
        } else {
            inputStreamA = null;
        }
        if (inputStreamA != null) {
            return I4.d.c(packageFqName, this.f33500a, this.f33501b, inputStreamA);
        }
        return null;
    }
}
