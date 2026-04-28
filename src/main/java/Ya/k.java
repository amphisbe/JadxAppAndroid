package Ya;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f8681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f8682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f8683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k[] f8684d;

    static {
        k kVar = new k("NOT_COMPUTED", 0);
        f8681a = kVar;
        k kVar2 = new k("COMPUTING", 1);
        f8682b = kVar2;
        k kVar3 = new k("RECURSION_WAS_DETECTED", 2);
        f8683c = kVar3;
        f8684d = new k[]{kVar, kVar2, kVar3};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f8684d.clone();
    }
}
