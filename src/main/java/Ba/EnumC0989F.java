package ba;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ba.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0989F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0989F f11833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC0989F f11834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC0989F f11835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0989F f11836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0989F[] f11837e;

    static {
        EnumC0989F enumC0989F = new EnumC0989F("PUBLIC", 0);
        f11833a = enumC0989F;
        EnumC0989F enumC0989F2 = new EnumC0989F("PROTECTED", 1);
        f11834b = enumC0989F2;
        EnumC0989F enumC0989F3 = new EnumC0989F("INTERNAL", 2);
        f11835c = enumC0989F3;
        EnumC0989F enumC0989F4 = new EnumC0989F("PRIVATE", 3);
        f11836d = enumC0989F4;
        EnumC0989F[] enumC0989FArr = {enumC0989F, enumC0989F2, enumC0989F3, enumC0989F4};
        f11837e = enumC0989FArr;
        com.facebook.appevents.n.m(enumC0989FArr);
    }

    public static EnumC0989F valueOf(String str) {
        return (EnumC0989F) Enum.valueOf(EnumC0989F.class, str);
    }

    public static EnumC0989F[] values() {
        return (EnumC0989F[]) f11837e.clone();
    }
}
