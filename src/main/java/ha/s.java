package ha;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ s[] f32937d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.b f32938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ia.f f32939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ia.b f32940c;

    static {
        s[] sVarArr = {new s("UBYTE", 0, com.facebook.appevents.g.o("kotlin/UByte", false)), new s("USHORT", 1, com.facebook.appevents.g.o("kotlin/UShort", false)), new s("UINT", 2, com.facebook.appevents.g.o("kotlin/UInt", false)), new s("ULONG", 3, com.facebook.appevents.g.o("kotlin/ULong", false))};
        f32937d = sVarArr;
        com.facebook.appevents.n.m(sVarArr);
    }

    public s(String str, int i7, Ia.b bVar) {
        this.f32938a = bVar;
        Ia.f fVarF = bVar.f();
        this.f32939b = fVarF;
        Ia.f fVarE = Ia.f.e(fVarF.b() + "Array");
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        this.f32940c = new Ia.b(bVar.f4102a, fVarE);
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f32937d.clone();
    }
}
