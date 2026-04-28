package H1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f3710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f3711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f3712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f3713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f3714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g[] f3715f;

    static {
        g gVar = new g("ON_CONFIGURE", 0);
        f3710a = gVar;
        g gVar2 = new g("ON_CREATE", 1);
        f3711b = gVar2;
        g gVar3 = new g("ON_UPGRADE", 2);
        f3712c = gVar3;
        g gVar4 = new g("ON_DOWNGRADE", 3);
        f3713d = gVar4;
        g gVar5 = new g("ON_OPEN", 4);
        f3714e = gVar5;
        f3715f = new g[]{gVar, gVar2, gVar3, gVar4, gVar5};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f3715f.clone();
    }
}
