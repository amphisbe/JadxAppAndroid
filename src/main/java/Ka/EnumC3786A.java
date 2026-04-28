package ka;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ka.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3786A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3804T f33961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3786A f33962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3786A f33963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC3786A f33964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC3786A f33965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC3786A[] f33966f;

    static {
        EnumC3786A enumC3786A = new EnumC3786A("FINAL", 0);
        f33962b = enumC3786A;
        EnumC3786A enumC3786A2 = new EnumC3786A("SEALED", 1);
        f33963c = enumC3786A2;
        EnumC3786A enumC3786A3 = new EnumC3786A("OPEN", 2);
        f33964d = enumC3786A3;
        EnumC3786A enumC3786A4 = new EnumC3786A("ABSTRACT", 3);
        f33965e = enumC3786A4;
        EnumC3786A[] enumC3786AArr = {enumC3786A, enumC3786A2, enumC3786A3, enumC3786A4};
        f33966f = enumC3786AArr;
        com.facebook.appevents.n.m(enumC3786AArr);
        f33961a = new C3804T(5);
    }

    public static EnumC3786A valueOf(String str) {
        return (EnumC3786A) Enum.valueOf(EnumC3786A.class, str);
    }

    public static EnumC3786A[] values() {
        return (EnumC3786A[]) f33966f.clone();
    }
}
