package Ka;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f4996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f4997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ u[] f4998c;

    static {
        t tVar = new t();
        f4996a = tVar;
        s sVar = new s();
        f4997b = sVar;
        u[] uVarArr = {tVar, sVar};
        f4998c = uVarArr;
        com.facebook.appevents.n.m(uVarArr);
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f4998c.clone();
    }

    public abstract String a(String str);
}
