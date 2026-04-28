package La;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f5411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f5412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f5413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f5414d;

    static {
        f fVar = new f("CONFLICTS_ONLY", 0);
        f5411a = fVar;
        f fVar2 = new f("SUCCESS_ONLY", 1);
        f5412b = fVar2;
        f fVar3 = new f("BOTH", 2);
        f5413c = fVar3;
        f5414d = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f5414d.clone();
    }
}
