package V8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f7962f;

    static {
        a aVar = new a("LevelDebug", 0);
        f7957a = aVar;
        a aVar2 = new a("LevelInfo", 1);
        f7958b = aVar2;
        a aVar3 = new a("LevelWarning", 2);
        f7959c = aVar3;
        a aVar4 = new a("LevelError", 3);
        f7960d = aVar4;
        a aVar5 = new a("LevelNone", 4);
        f7961e = aVar5;
        f7962f = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f7962f.clone();
    }
}
