package Ka;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f4886d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4888b;

    static {
        a aVar = new a(0, 3, "NO_ARGUMENTS", (boolean) (0 == true ? 1 : 0));
        f4885c = aVar;
        a[] aVarArr = {aVar, new a(1, 2, "UNLESS_EMPTY", true ? 1 : 0), new a(true, 2, "ALWAYS_PARENTHESIZED", true)};
        f4886d = aVarArr;
        com.facebook.appevents.n.m(aVarArr);
    }

    public /* synthetic */ a(int i7, int i9, String str, boolean z3) {
        this((i9 & 1) != 0 ? false : z3, i7, str, false);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f4886d.clone();
    }

    public a(boolean z3, int i7, String str, boolean z7) {
        this.f4887a = z3;
        this.f4888b = z7;
    }
}
