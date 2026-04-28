package Va;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Va.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0629a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0629a f7979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC0629a f7980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC0629a f7981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0629a f7982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0629a[] f7983e;

    static {
        EnumC0629a enumC0629a = new EnumC0629a("FUNCTION", 0);
        f7979a = enumC0629a;
        EnumC0629a enumC0629a2 = new EnumC0629a("PROPERTY", 1);
        f7980b = enumC0629a2;
        EnumC0629a enumC0629a3 = new EnumC0629a("PROPERTY_GETTER", 2);
        f7981c = enumC0629a3;
        EnumC0629a enumC0629a4 = new EnumC0629a("PROPERTY_SETTER", 3);
        f7982d = enumC0629a4;
        f7983e = new EnumC0629a[]{enumC0629a, enumC0629a2, enumC0629a3, enumC0629a4};
    }

    public static EnumC0629a valueOf(String str) {
        return (EnumC0629a) Enum.valueOf(EnumC0629a.class, str);
    }

    public static EnumC0629a[] values() {
        return (EnumC0629a[]) f7983e.clone();
    }
}
