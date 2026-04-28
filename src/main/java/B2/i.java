package B2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ i[] f480c;

    static {
        i iVar = new i("SRGB", 0);
        f478a = iVar;
        i iVar2 = new i("DISPLAY_P3", 1);
        f479b = iVar2;
        f480c = new i[]{iVar, iVar2};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f480c.clone();
    }
}
