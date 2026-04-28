package La;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f5415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f5416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f5417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g[] f5418d;

    static {
        g gVar = new g("OVERRIDABLE", 0);
        f5415a = gVar;
        g gVar2 = new g("INCOMPATIBLE", 1);
        f5416b = gVar2;
        g gVar3 = new g("UNKNOWN", 2);
        f5417c = gVar3;
        f5418d = new g[]{gVar, gVar2, gVar3};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f5418d.clone();
    }
}
