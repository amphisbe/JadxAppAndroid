package ab;

import Za.AbstractC0685y;
import Za.C0667f;
import Za.O;
import Za.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ab.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0722l implements InterfaceC0721k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0715e f9154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final La.n f9155d;

    public C0722l() {
        C0716f kotlinTypeRefiner = C0716f.f9138a;
        C0715e kotlinTypePreparator = C0715e.f9137a;
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        this.f9154c = kotlinTypePreparator;
        La.n nVar = new La.n(La.n.f5432d);
        Intrinsics.checkNotNullExpressionValue(nVar, "createWithTypeRefiner(...)");
        this.f9155d = nVar;
    }

    public final boolean a(AbstractC0685y a3, AbstractC0685y b8) {
        Intrinsics.checkNotNullParameter(a3, "a");
        Intrinsics.checkNotNullParameter(b8, "b");
        O oG = com.bumptech.glide.c.g(false, false, null, this.f9154c, C0716f.f9138a, 6);
        e0 a7 = a3.t0();
        e0 b10 = b8.t0();
        Intrinsics.checkNotNullParameter(oG, "<this>");
        Intrinsics.checkNotNullParameter(a7, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        return C0667f.g(oG, a7, b10);
    }

    public final boolean b(AbstractC0685y subtype, AbstractC0685y supertype) {
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        Intrinsics.checkNotNullParameter(supertype, "supertype");
        O oG = com.bumptech.glide.c.g(true, false, null, this.f9154c, C0716f.f9138a, 6);
        e0 subType = subtype.t0();
        e0 superType = supertype.t0();
        Intrinsics.checkNotNullParameter(oG, "<this>");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return C0667f.k(C0667f.f8982a, oG, subType, superType);
    }
}
