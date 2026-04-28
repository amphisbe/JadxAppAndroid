package ta;

import K9.AbstractC0528l;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ta.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4454c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ia.c f37560a = new Ia.c("javax.annotation.meta.TypeQualifierNickname");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ia.c f37561b = new Ia.c("javax.annotation.meta.TypeQualifier");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ia.c f37562c = new Ia.c("javax.annotation.meta.TypeQualifierDefault");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ia.c f37563d = new Ia.c("kotlin.annotations.jvm.UnderMigration");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f37564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f37565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinkedHashMap f37566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Set f37567h;

    static {
        EnumC4453b enumC4453b = EnumC4453b.f37555d;
        EnumC4453b enumC4453b2 = EnumC4453b.f37553b;
        EnumC4453b enumC4453b3 = EnumC4453b.f37554c;
        List listF0 = K9.p.f0(enumC4453b, enumC4453b2, enumC4453b3, EnumC4453b.f37557f, EnumC4453b.f37556e);
        f37564e = listF0;
        Ia.c cVar = z.f37628c;
        Aa.j jVar = Aa.j.f286c;
        List list = listF0;
        Map mapC = K9.F.C(new J9.j(cVar, new o(new Aa.k(jVar, false), list, false)), new J9.j(z.f37631f, new o(new Aa.k(jVar, false), list, false)));
        f37565f = mapC;
        f37566g = K9.F.E(K9.F.C(new J9.j(new Ia.c("javax.annotation.ParametersAreNullableByDefault"), new o(new Aa.k(Aa.j.f285b, false), Yb.l.X(enumC4453b3))), new J9.j(new Ia.c("javax.annotation.ParametersAreNonnullByDefault"), new o(new Aa.k(jVar, false), Yb.l.X(enumC4453b3)))), mapC);
        Ia.c[] elements = {z.f37634i, z.j};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f37567h = AbstractC0528l.H0(elements);
    }
}
