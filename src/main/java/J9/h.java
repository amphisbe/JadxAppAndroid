package J9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f4467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f4468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f4469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ h[] f4470d;

    static {
        h hVar = new h("SYNCHRONIZED", 0);
        f4467a = hVar;
        h hVar2 = new h("PUBLICATION", 1);
        f4468b = hVar2;
        h hVar3 = new h("NONE", 2);
        f4469c = hVar3;
        h[] hVarArr = {hVar, hVar2, hVar3};
        f4470d = hVarArr;
        com.facebook.appevents.n.m(hVarArr);
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f4470d.clone();
    }
}
