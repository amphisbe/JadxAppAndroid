package n7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f35030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f35031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f35032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ h[] f35033d;

    static {
        h hVar = new h("FORCE_NONE", 0);
        f35030a = hVar;
        h hVar2 = new h("FORCE_SQUARE", 1);
        f35031b = hVar2;
        h hVar3 = new h("FORCE_RECTANGLE", 2);
        f35032c = hVar3;
        f35033d = new h[]{hVar, hVar2, hVar3};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f35033d.clone();
    }
}
