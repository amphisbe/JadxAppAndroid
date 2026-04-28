package la;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: la.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3866m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3866m f34189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3866m f34190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3866m f34191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC3866m[] f34192d;

    static {
        EnumC3866m enumC3866m = new EnumC3866m("RUNTIME", 0);
        f34189a = enumC3866m;
        EnumC3866m enumC3866m2 = new EnumC3866m("BINARY", 1);
        f34190b = enumC3866m2;
        EnumC3866m enumC3866m3 = new EnumC3866m("SOURCE", 2);
        f34191c = enumC3866m3;
        EnumC3866m[] enumC3866mArr = {enumC3866m, enumC3866m2, enumC3866m3};
        f34192d = enumC3866mArr;
        com.facebook.appevents.n.m(enumC3866mArr);
    }

    public static EnumC3866m valueOf(String str) {
        return (EnumC3866m) Enum.valueOf(EnumC3866m.class, str);
    }

    public static EnumC3866m[] values() {
        return (EnumC3866m[]) f34192d.clone();
    }
}
