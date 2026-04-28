package ta;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ta.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4453b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4453b f37553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4453b f37554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC4453b f37555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC4453b f37556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC4453b f37557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC4453b[] f37558g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37559a;

    static {
        EnumC4453b enumC4453b = new EnumC4453b("METHOD_RETURN_TYPE", 0, "METHOD");
        f37553b = enumC4453b;
        EnumC4453b enumC4453b2 = new EnumC4453b("VALUE_PARAMETER", 1, "PARAMETER");
        f37554c = enumC4453b2;
        EnumC4453b enumC4453b3 = new EnumC4453b("FIELD", 2, "FIELD");
        f37555d = enumC4453b3;
        EnumC4453b enumC4453b4 = new EnumC4453b("TYPE_USE", 3, "TYPE_USE");
        f37556e = enumC4453b4;
        EnumC4453b enumC4453b5 = new EnumC4453b("TYPE_PARAMETER_BOUNDS", 4, "TYPE_USE");
        f37557f = enumC4453b5;
        EnumC4453b[] enumC4453bArr = {enumC4453b, enumC4453b2, enumC4453b3, enumC4453b4, enumC4453b5, new EnumC4453b("TYPE_PARAMETER", 5, "TYPE_PARAMETER")};
        f37558g = enumC4453bArr;
        com.facebook.appevents.n.m(enumC4453bArr);
    }

    public EnumC4453b(String str, int i7, String str2) {
        this.f37559a = str2;
    }

    public static EnumC4453b valueOf(String str) {
        return (EnumC4453b) Enum.valueOf(EnumC4453b.class, str);
    }

    public static EnumC4453b[] values() {
        return (EnumC4453b[]) f37558g.clone();
    }
}
