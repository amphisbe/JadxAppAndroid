package Ka;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f4993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f4994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ r[] f4995c;

    static {
        r rVar = new r("PRETTY", 0);
        r rVar2 = new r("DEBUG", 1);
        f4993a = rVar2;
        r rVar3 = new r("NONE", 2);
        f4994b = rVar3;
        r[] rVarArr = {rVar, rVar2, rVar3};
        f4995c = rVarArr;
        com.facebook.appevents.n.m(rVarArr);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f4995c.clone();
    }
}
