package V8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f7964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b[] f7965c;

    static {
        b bVar = new b("OnErrorDiscard", 0);
        f7963a = bVar;
        b bVar2 = new b("OnErrorRecover", 1);
        f7964b = bVar2;
        f7965c = new b[]{bVar, bVar2};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f7965c.clone();
    }
}
