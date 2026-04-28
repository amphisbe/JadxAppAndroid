package ha;

import K9.AbstractC0528l;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f32843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f32844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f32845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f32846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f32847i;
    public static final k j;
    public static final k k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f32848l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f32849m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ k[] f32850n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.f f32851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ia.f f32852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32854d;

    static {
        k kVar = new k("BOOLEAN", 0, "Boolean");
        f32844f = kVar;
        k kVar2 = new k("CHAR", 1, "Char");
        f32845g = kVar2;
        k kVar3 = new k("BYTE", 2, "Byte");
        f32846h = kVar3;
        k kVar4 = new k("SHORT", 3, "Short");
        f32847i = kVar4;
        k kVar5 = new k("INT", 4, "Int");
        j = kVar5;
        k kVar6 = new k("FLOAT", 5, "Float");
        k = kVar6;
        k kVar7 = new k("LONG", 6, "Long");
        f32848l = kVar7;
        k kVar8 = new k("DOUBLE", 7, "Double");
        f32849m = kVar8;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7, kVar8};
        f32850n = kVarArr;
        com.facebook.appevents.n.m(kVarArr);
        k[] elements = {kVar2, kVar3, kVar4, kVar5, kVar6, kVar7, kVar8};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f32843e = AbstractC0528l.H0(elements);
    }

    public k(String str, int i7, String str2) {
        Ia.f fVarE = Ia.f.e(str2);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        this.f32851a = fVarE;
        Ia.f fVarE2 = Ia.f.e(str2.concat("Array"));
        Intrinsics.checkNotNullExpressionValue(fVarE2, "identifier(...)");
        this.f32852b = fVarE2;
        J9.h hVar = J9.h.f4468b;
        this.f32853c = C8.a.k(hVar, new j(this, 0));
        this.f32854d = C8.a.k(hVar, new j(this, 1));
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f32850n.clone();
    }
}
