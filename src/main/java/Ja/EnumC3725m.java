package ja;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ja.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3725m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3725m f33481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3725m f33482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3725m f33483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC3725m f33484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC3725m f33485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC3725m[] f33486f;

    static {
        EnumC3725m enumC3725m = new EnumC3725m("HIDDEN", 0);
        f33481a = enumC3725m;
        EnumC3725m enumC3725m2 = new EnumC3725m("VISIBLE", 1);
        f33482b = enumC3725m2;
        EnumC3725m enumC3725m3 = new EnumC3725m("DEPRECATED_LIST_METHODS", 2);
        f33483c = enumC3725m3;
        EnumC3725m enumC3725m4 = new EnumC3725m("NOT_CONSIDERED", 3);
        f33484d = enumC3725m4;
        EnumC3725m enumC3725m5 = new EnumC3725m("DROP", 4);
        f33485e = enumC3725m5;
        EnumC3725m[] enumC3725mArr = {enumC3725m, enumC3725m2, enumC3725m3, enumC3725m4, enumC3725m5};
        f33486f = enumC3725mArr;
        com.facebook.appevents.n.m(enumC3725mArr);
    }

    public static EnumC3725m valueOf(String str) {
        return (EnumC3725m) Enum.valueOf(EnumC3725m.class, str);
    }

    public static EnumC3725m[] values() {
        return (EnumC3725m[]) f33486f.clone();
    }
}
