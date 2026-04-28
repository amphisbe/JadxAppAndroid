package X8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f8489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f8490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f8491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f8492d;

    static {
        d dVar = new d("INTERSTITIAL", 0);
        f8489a = dVar;
        d dVar2 = new d("REWARDED", 1);
        f8490b = dVar2;
        d dVar3 = new d("BANNER", 2);
        f8491c = dVar3;
        f8492d = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f8492d.clone();
    }
}
