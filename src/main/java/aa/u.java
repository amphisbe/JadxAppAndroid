package Aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ u[] f318d;

    static {
        u uVar = new u("FLEXIBLE_LOWER", 0);
        f315a = uVar;
        u uVar2 = new u("FLEXIBLE_UPPER", 1);
        f316b = uVar2;
        u uVar3 = new u("INFLEXIBLE", 2);
        f317c = uVar3;
        u[] uVarArr = {uVar, uVar2, uVar3};
        f318d = uVarArr;
        com.facebook.appevents.n.m(uVarArr);
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f318d.clone();
    }
}
