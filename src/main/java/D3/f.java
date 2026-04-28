package D3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f1414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f1415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f1416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f1417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f1418e;

    static {
        f fVar = new f("LOADING", 0);
        f1414a = fVar;
        f fVar2 = new f("EMPTY", 1);
        f1415b = fVar2;
        f fVar3 = new f("ERROR", 2);
        f1416c = fVar3;
        f fVar4 = new f("CONTENT", 3);
        f1417d = fVar4;
        f1418e = new f[]{fVar, fVar2, fVar3, fVar4};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f1418e.clone();
    }
}
