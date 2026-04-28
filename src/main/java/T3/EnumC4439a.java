package t3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: t3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4439a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4439a f37429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4439a f37430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4439a f37431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC4439a[] f37432d;

    static {
        EnumC4439a enumC4439a = new EnumC4439a("VERTICAL", 0);
        f37429a = enumC4439a;
        EnumC4439a enumC4439a2 = new EnumC4439a("HORIZONTAL", 1);
        f37430b = enumC4439a2;
        EnumC4439a enumC4439a3 = new EnumC4439a("GRID", 2);
        f37431c = enumC4439a3;
        f37432d = new EnumC4439a[]{enumC4439a, enumC4439a2, enumC4439a3};
    }

    public static EnumC4439a valueOf(String str) {
        return (EnumC4439a) Enum.valueOf(EnumC4439a.class, str);
    }

    public static EnumC4439a[] values() {
        return (EnumC4439a[]) f37432d.clone();
    }
}
