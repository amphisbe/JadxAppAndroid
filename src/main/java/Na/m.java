package Na;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ m[] f5984a;

    static {
        m[] mVarArr = {new m("COMMON_SUPER_TYPE", 0), new m("INTERSECTION_TYPE", 1)};
        f5984a = mVarArr;
        com.facebook.appevents.n.m(mVarArr);
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f5984a.clone();
    }
}
