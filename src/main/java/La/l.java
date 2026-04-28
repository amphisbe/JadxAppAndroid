package La;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f5423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f5424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f5425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l[] f5426d;

    static {
        l lVar = new l("OVERRIDABLE", 0);
        f5423a = lVar;
        l lVar2 = new l("INCOMPATIBLE", 1);
        f5424b = lVar2;
        l lVar3 = new l("CONFLICT", 2);
        f5425c = lVar3;
        f5426d = new l[]{lVar, lVar2, lVar3};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f5426d.clone();
    }
}
