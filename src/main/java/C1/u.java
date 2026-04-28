package C1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ u[] f815d;

    static {
        u uVar = new u("AUTOMATIC", 0);
        f812a = uVar;
        u uVar2 = new u("TRUNCATE", 1);
        f813b = uVar2;
        u uVar3 = new u("WRITE_AHEAD_LOGGING", 2);
        f814c = uVar3;
        f815d = new u[]{uVar, uVar2, uVar3};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f815d.clone();
    }
}
