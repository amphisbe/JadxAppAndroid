package v7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f38319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f38320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f38321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f38322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f38323e;

    static {
        e eVar = new e("VIDEO_CONTROLS", 0);
        f38319a = eVar;
        e eVar2 = new e("CLOSE_AD", 1);
        f38320b = eVar2;
        e eVar3 = new e("NOT_VISIBLE", 2);
        f38321c = eVar3;
        e eVar4 = new e("OTHER", 3);
        f38322d = eVar4;
        f38323e = new e[]{eVar, eVar2, eVar3, eVar4};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f38323e.clone();
    }
}
