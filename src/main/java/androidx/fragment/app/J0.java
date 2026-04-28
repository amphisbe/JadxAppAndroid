package androidx.fragment.app;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J0 f9942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J0 f9943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J0 f9944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ J0[] f9945d;

    static {
        J0 j02 = new J0("NONE", 0);
        f9942a = j02;
        J0 j03 = new J0("ADDING", 1);
        f9943b = j03;
        J0 j04 = new J0("REMOVING", 2);
        f9944c = j04;
        f9945d = new J0[]{j02, j03, j04};
    }

    public static J0 valueOf(String str) {
        return (J0) Enum.valueOf(J0.class, str);
    }

    public static J0[] values() {
        return (J0[]) f9945d.clone();
    }
}
