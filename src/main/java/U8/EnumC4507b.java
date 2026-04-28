package u8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: u8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC4507b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4507b f37858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4507b f37859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4507b f37860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC4507b f37861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC4507b[] f37862e;

    static {
        EnumC4507b enumC4507b = new EnumC4507b("Open", 0);
        f37858a = enumC4507b;
        EnumC4507b enumC4507b2 = new EnumC4507b("Close", 1);
        f37859b = enumC4507b2;
        EnumC4507b enumC4507b3 = new EnumC4507b("Opening", 2);
        f37860c = enumC4507b3;
        EnumC4507b enumC4507b4 = new EnumC4507b("Closing", 3);
        f37861d = enumC4507b4;
        f37862e = new EnumC4507b[]{enumC4507b, enumC4507b2, enumC4507b3, enumC4507b4};
    }

    public static EnumC4507b valueOf(String str) {
        return (EnumC4507b) Enum.valueOf(EnumC4507b.class, str);
    }

    public static EnumC4507b[] values() {
        return (EnumC4507b[]) f37862e.clone();
    }
}
