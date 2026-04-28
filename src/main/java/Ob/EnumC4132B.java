package ob;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ob.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4132B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4132B f35551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4132B f35552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4132B f35553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC4132B f35554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC4132B[] f35555e;

    static {
        EnumC4132B enumC4132B = new EnumC4132B("DEFAULT", 0);
        f35551a = enumC4132B;
        EnumC4132B enumC4132B2 = new EnumC4132B("LAZY", 1);
        f35552b = enumC4132B2;
        EnumC4132B enumC4132B3 = new EnumC4132B("ATOMIC", 2);
        f35553c = enumC4132B3;
        EnumC4132B enumC4132B4 = new EnumC4132B("UNDISPATCHED", 3);
        f35554d = enumC4132B4;
        EnumC4132B[] enumC4132BArr = {enumC4132B, enumC4132B2, enumC4132B3, enumC4132B4};
        f35555e = enumC4132BArr;
        com.facebook.appevents.n.m(enumC4132BArr);
    }

    public static EnumC4132B valueOf(String str) {
        return (EnumC4132B) Enum.valueOf(EnumC4132B.class, str);
    }

    public static EnumC4132B[] values() {
        return (EnumC4132B[]) f35555e.clone();
    }
}
