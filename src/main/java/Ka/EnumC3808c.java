package ka;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ka.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3808c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3808c f33990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3808c f33991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3808c f33992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC3808c f33993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC3808c[] f33994e;

    static {
        EnumC3808c enumC3808c = new EnumC3808c("DECLARATION", 0);
        f33990a = enumC3808c;
        EnumC3808c enumC3808c2 = new EnumC3808c("FAKE_OVERRIDE", 1);
        f33991b = enumC3808c2;
        EnumC3808c enumC3808c3 = new EnumC3808c("DELEGATION", 2);
        f33992c = enumC3808c3;
        EnumC3808c enumC3808c4 = new EnumC3808c("SYNTHESIZED", 3);
        f33993d = enumC3808c4;
        f33994e = new EnumC3808c[]{enumC3808c, enumC3808c2, enumC3808c3, enumC3808c4};
    }

    public static EnumC3808c valueOf(String str) {
        return (EnumC3808c) Enum.valueOf(EnumC3808c.class, str);
    }

    public static EnumC3808c[] values() {
        return (EnumC3808c[]) f33994e.clone();
    }
}
