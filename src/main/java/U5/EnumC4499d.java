package u5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: u5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4499d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4499d f37825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4499d f37826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4499d f37827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC4499d[] f37828d;

    static {
        EnumC4499d enumC4499d = new EnumC4499d("NETWORK_UNMETERED", 0);
        f37825a = enumC4499d;
        EnumC4499d enumC4499d2 = new EnumC4499d("DEVICE_IDLE", 1);
        f37826b = enumC4499d2;
        EnumC4499d enumC4499d3 = new EnumC4499d("DEVICE_CHARGING", 2);
        f37827c = enumC4499d3;
        f37828d = new EnumC4499d[]{enumC4499d, enumC4499d2, enumC4499d3};
    }

    public static EnumC4499d valueOf(String str) {
        return (EnumC4499d) Enum.valueOf(EnumC4499d.class, str);
    }

    public static EnumC4499d[] values() {
        return (EnumC4499d[]) f37828d.clone();
    }
}
