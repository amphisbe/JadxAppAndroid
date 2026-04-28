package Ka;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f4989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f4990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f4991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ q[] f4992d;

    static {
        q qVar = new q("ALL", 0);
        f4989a = qVar;
        q qVar2 = new q("ONLY_NON_SYNTHESIZED", 1);
        f4990b = qVar2;
        q qVar3 = new q("NONE", 2);
        f4991c = qVar3;
        q[] qVarArr = {qVar, qVar2, qVar3};
        f4992d = qVarArr;
        com.facebook.appevents.n.m(qVarArr);
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f4992d.clone();
    }
}
