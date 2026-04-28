package Xa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f8531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f8532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ l[] f8533c;

    static {
        l lVar = new l("STABLE", 0);
        f8531a = lVar;
        l lVar2 = new l("UNSTABLE", 1);
        f8532b = lVar2;
        l[] lVarArr = {lVar, lVar2};
        f8533c = lVarArr;
        com.facebook.appevents.n.m(lVarArr);
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f8533c.clone();
    }
}
