package mb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f34552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ k[] f34553b;

    static {
        k kVar = new k("IGNORE_CASE", 0, 2);
        f34552a = kVar;
        k[] kVarArr = {kVar, new k("MULTILINE", 1, 8), new k("LITERAL", 2, 16), new k("UNIX_LINES", 3, 1), new k("COMMENTS", 4, 4), new k("DOT_MATCHES_ALL", 5, 32), new k("CANON_EQ", 6, 128)};
        f34553b = kVarArr;
        com.facebook.appevents.n.m(kVarArr);
    }

    public k(String str, int i7, int i9) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f34553b.clone();
    }
}
