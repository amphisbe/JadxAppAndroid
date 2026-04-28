package g8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: g8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC3521a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3521a f32383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3521a f32384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3521a f32385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC3521a[] f32386d;

    static {
        EnumC3521a enumC3521a = new EnumC3521a("NORMAL", 0);
        f32383a = enumC3521a;
        EnumC3521a enumC3521a2 = new EnumC3521a("SAFE", 1);
        f32384b = enumC3521a2;
        EnumC3521a enumC3521a3 = new EnumC3521a("MAX", 2);
        f32385c = enumC3521a3;
        f32386d = new EnumC3521a[]{enumC3521a, enumC3521a2, enumC3521a3};
    }

    public static EnumC3521a valueOf(String str) {
        return (EnumC3521a) Enum.valueOf(EnumC3521a.class, str);
    }

    public static EnumC3521a[] values() {
        return (EnumC3521a[]) f32386d.clone();
    }
}
