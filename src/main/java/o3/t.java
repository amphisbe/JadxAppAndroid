package o3;

import K9.AbstractC0528l;
import a5.AbstractC0702b;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f35415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f35416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f35417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f35418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f35419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f35420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f35421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t f35422i;
    public static final t j;
    public static final /* synthetic */ t[] k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f35423a;

    static {
        t tVar = new t("STRING", 0, AbstractC0702b.A("\""));
        f35417d = tVar;
        String[] elements = {"[", "]"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        t tVar2 = new t("ARRAY", 1, AbstractC0528l.H0(elements));
        f35418e = tVar2;
        String[] elements2 = {"{", "}"};
        Intrinsics.checkNotNullParameter(elements2, "elements");
        t tVar3 = new t("OBJECT", 2, AbstractC0528l.H0(elements2));
        f35419f = tVar3;
        t tVar4 = new t("KEY_SEPARATOR", 3, AbstractC0702b.A(":"));
        f35420g = tVar4;
        t tVar5 = new t("VALUE_SEPARATOR", 4, AbstractC0702b.A(","));
        f35421h = tVar5;
        String[] elements3 = {"true", "false"};
        Intrinsics.checkNotNullParameter(elements3, "elements");
        t tVar6 = new t("BOOLEAN", 5, AbstractC0528l.H0(elements3));
        f35422i = tVar6;
        t tVar7 = new t("NONE", 6, K9.y.f4884a);
        j = tVar7;
        t[] tVarArr = {tVar, tVar2, tVar3, tVar4, tVar5, tVar6, tVar7};
        k = tVarArr;
        com.facebook.appevents.n.m(tVarArr);
        f35415b = new k();
        t[] tVarArrValues = values();
        ArrayList arrayList = new ArrayList(tVarArrValues.length);
        for (t tVar8 : tVarArrValues) {
            arrayList.add(tVar8.f35423a);
        }
        f35416c = K9.t.g1(K9.q.l0(arrayList));
    }

    public t(String str, int i7, Set set) {
        this.f35423a = set;
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) k.clone();
    }
}
