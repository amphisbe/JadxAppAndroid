package Za;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ M[] f8941a;

    static {
        M[] mArr = {new M("CHECK_ONLY_LOWER", 0), new M("CHECK_SUBTYPE_AND_LOWER", 1), new M("SKIP_LOWER", 2)};
        f8941a = mArr;
        com.facebook.appevents.n.m(mArr);
    }

    public static M valueOf(String str) {
        return (M) Enum.valueOf(M.class, str);
    }

    public static M[] values() {
        return (M[]) f8941a.clone();
    }
}
