package lc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f34282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f34283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f34284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f34285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f34286e;

    static {
        e eVar = new e("ONLY_NETWORK", 0);
        f34282a = eVar;
        e eVar2 = new e("ONLY_CACHE", 1);
        f34283b = eVar2;
        e eVar3 = new e("NETWORK_SUCCESS_WRITE_CACHE", 2);
        e eVar4 = new e("READ_CACHE_FAILED_REQUEST_NETWORK", 3);
        f34284c = eVar4;
        e eVar5 = new e("REQUEST_NETWORK_FAILED_READ_CACHE", 4);
        f34285d = eVar5;
        f34286e = new e[]{eVar, eVar2, eVar3, eVar4, eVar5};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f34286e.clone();
    }
}
