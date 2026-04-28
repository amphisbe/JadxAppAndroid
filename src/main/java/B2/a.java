package B2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f470d;

    static {
        a aVar = new a("PREFER_ARGB_8888", 0);
        f467a = aVar;
        a aVar2 = new a("PREFER_RGB_565", 1);
        f468b = aVar2;
        f470d = new a[]{aVar, aVar2};
        f469c = aVar;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f470d.clone();
    }
}
