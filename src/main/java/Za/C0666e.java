package Za;

import ab.InterfaceC0712b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0666e implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f8978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0712b f8979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final db.e f8980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final db.e f8981d;

    public C0666e(O o9, InterfaceC0712b interfaceC0712b, db.e eVar, db.e eVar2) {
        this.f8978a = o9;
        this.f8979b = interfaceC0712b;
        this.f8980c = eVar;
        this.f8981d = eVar2;
    }

    @Override // W9.a
    public final Object invoke() {
        O state = this.f8978a;
        Intrinsics.checkNotNullParameter(state, "$state");
        InterfaceC0712b this_with = this.f8979b;
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        db.e subTypeArguments = this.f8980c;
        Intrinsics.checkNotNullParameter(subTypeArguments, "$subTypeArguments");
        db.e superType = this.f8981d;
        Intrinsics.checkNotNullParameter(superType, "$superType");
        return Boolean.valueOf(C0667f.j(state, this_with.u0(subTypeArguments), superType));
    }
}
