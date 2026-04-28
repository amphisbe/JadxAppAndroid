package ba;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ba.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC1011p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1011p f11849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC1011p f11850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC1011p f11851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1011p[] f11852d;

    static {
        EnumC1011p enumC1011p = new EnumC1011p("INSTANCE", 0);
        f11849a = enumC1011p;
        EnumC1011p enumC1011p2 = new EnumC1011p("EXTENSION_RECEIVER", 1);
        f11850b = enumC1011p2;
        EnumC1011p enumC1011p3 = new EnumC1011p("VALUE", 2);
        f11851c = enumC1011p3;
        EnumC1011p[] enumC1011pArr = {enumC1011p, enumC1011p2, enumC1011p3};
        f11852d = enumC1011pArr;
        com.facebook.appevents.n.m(enumC1011pArr);
    }

    public static EnumC1011p valueOf(String str) {
        return (EnumC1011p) Enum.valueOf(EnumC1011p.class, str);
    }

    public static EnumC1011p[] values() {
        return (EnumC1011p[]) f11852d.clone();
    }
}
