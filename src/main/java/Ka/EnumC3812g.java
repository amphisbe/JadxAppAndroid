package ka;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ka.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3812g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3812g f34002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3812g f34003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3812g f34004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC3812g f34005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC3812g f34006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC3812g f34007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC3812g[] f34008g;

    static {
        EnumC3812g enumC3812g = new EnumC3812g("CLASS", 0);
        f34002a = enumC3812g;
        EnumC3812g enumC3812g2 = new EnumC3812g("INTERFACE", 1);
        f34003b = enumC3812g2;
        EnumC3812g enumC3812g3 = new EnumC3812g("ENUM_CLASS", 2);
        f34004c = enumC3812g3;
        EnumC3812g enumC3812g4 = new EnumC3812g("ENUM_ENTRY", 3);
        f34005d = enumC3812g4;
        EnumC3812g enumC3812g5 = new EnumC3812g("ANNOTATION_CLASS", 4);
        f34006e = enumC3812g5;
        EnumC3812g enumC3812g6 = new EnumC3812g("OBJECT", 5);
        f34007f = enumC3812g6;
        EnumC3812g[] enumC3812gArr = {enumC3812g, enumC3812g2, enumC3812g3, enumC3812g4, enumC3812g5, enumC3812g6};
        f34008g = enumC3812gArr;
        com.facebook.appevents.n.m(enumC3812gArr);
    }

    public static EnumC3812g valueOf(String str) {
        return (EnumC3812g) Enum.valueOf(EnumC3812g.class, str);
    }

    public static EnumC3812g[] values() {
        return (EnumC3812g[]) f34008g.clone();
    }

    public final boolean a() {
        return this == f34007f || this == f34005d;
    }
}
