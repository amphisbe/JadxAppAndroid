package Ka;

import K9.AbstractC0528l;
import java.util.ArrayList;
import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f4919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f4920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f4921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f4922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f4923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f4924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f4925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j f4926i;
    public static final j j;
    public static final j k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final j f4927l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final j f4928m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final j f4929n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final j f4930o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final j f4931p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final j f4932q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ j[] f4933r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4934a;

    static {
        j jVar = new j("VISIBILITY", 0, true);
        f4921d = jVar;
        j jVar2 = new j("MODALITY", 1, true);
        f4922e = jVar2;
        j jVar3 = new j("OVERRIDE", 2, true);
        f4923f = jVar3;
        j jVar4 = new j("ANNOTATIONS", 3, false);
        f4924g = jVar4;
        j jVar5 = new j("INNER", 4, true);
        f4925h = jVar5;
        j jVar6 = new j("MEMBER_KIND", 5, true);
        f4926i = jVar6;
        j jVar7 = new j("DATA", 6, true);
        j = jVar7;
        j jVar8 = new j("INLINE", 7, true);
        k = jVar8;
        j jVar9 = new j("EXPECT", 8, true);
        f4927l = jVar9;
        j jVar10 = new j("ACTUAL", 9, true);
        f4928m = jVar10;
        j jVar11 = new j("CONST", 10, true);
        f4929n = jVar11;
        j jVar12 = new j("LATEINIT", 11, true);
        f4930o = jVar12;
        j jVar13 = new j("FUN", 12, true);
        f4931p = jVar13;
        j jVar14 = new j("VALUE", 13, true);
        f4932q = jVar14;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14};
        f4933r = jVarArr;
        com.facebook.appevents.n.m(jVarArr);
        j[] jVarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (j jVar15 : jVarArrValues) {
            if (jVar15.f4934a) {
                arrayList.add(jVar15);
            }
        }
        f4919b = K9.t.g1(arrayList);
        f4920c = AbstractC0528l.H0(values());
    }

    public j(String str, int i7, boolean z3) {
        this.f4934a = z3;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f4933r.clone();
    }
}
