package la;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: la.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3857d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3857d f34165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3857d f34166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC3857d f34167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC3857d f34168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC3857d f34169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC3857d f34170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC3857d f34171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC3857d f34172i;
    public static final EnumC3857d j;
    public static final /* synthetic */ EnumC3857d[] k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34173a;

    static {
        EnumC3857d enumC3857d = new EnumC3857d("FIELD", 0, null);
        f34165b = enumC3857d;
        EnumC3857d enumC3857d2 = new EnumC3857d("FILE", 1, null);
        f34166c = enumC3857d2;
        EnumC3857d enumC3857d3 = new EnumC3857d("PROPERTY", 2, null);
        f34167d = enumC3857d3;
        EnumC3857d enumC3857d4 = new EnumC3857d("PROPERTY_GETTER", 3, "get");
        f34168e = enumC3857d4;
        EnumC3857d enumC3857d5 = new EnumC3857d("PROPERTY_SETTER", 4, "set");
        f34169f = enumC3857d5;
        EnumC3857d enumC3857d6 = new EnumC3857d("RECEIVER", 5, null);
        f34170g = enumC3857d6;
        EnumC3857d enumC3857d7 = new EnumC3857d("CONSTRUCTOR_PARAMETER", 6, "param");
        f34171h = enumC3857d7;
        EnumC3857d enumC3857d8 = new EnumC3857d("SETTER_PARAMETER", 7, "setparam");
        f34172i = enumC3857d8;
        EnumC3857d enumC3857d9 = new EnumC3857d("PROPERTY_DELEGATE_FIELD", 8, "delegate");
        j = enumC3857d9;
        EnumC3857d[] enumC3857dArr = {enumC3857d, enumC3857d2, enumC3857d3, enumC3857d4, enumC3857d5, enumC3857d6, enumC3857d7, enumC3857d8, enumC3857d9};
        k = enumC3857dArr;
        com.facebook.appevents.n.m(enumC3857dArr);
    }

    public EnumC3857d(String str, int i7, String str2) {
        this.f34173a = str2 == null ? com.bumptech.glide.c.v(name()) : str2;
    }

    public static EnumC3857d valueOf(String str) {
        return (EnumC3857d) Enum.valueOf(EnumC3857d.class, str);
    }

    public static EnumC3857d[] values() {
        return (EnumC3857d[]) k.clone();
    }
}
