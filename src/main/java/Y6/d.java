package Y6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f8653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f8654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ d[] f8655c;

    static {
        d dVar = new d("CRASHLYTICS", 0);
        f8653a = dVar;
        d dVar2 = new d("PERFORMANCE", 1);
        f8654b = dVar2;
        f8655c = new d[]{dVar, dVar2, new d("MATT_SAYS_HI", 2)};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f8655c.clone();
    }
}
