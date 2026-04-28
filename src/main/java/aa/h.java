package Aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ h[] f282c;

    static {
        h hVar = new h("READ_ONLY", 0);
        f280a = hVar;
        h hVar2 = new h("MUTABLE", 1);
        f281b = hVar2;
        h[] hVarArr = {hVar, hVar2};
        f282c = hVarArr;
        com.facebook.appevents.n.m(hVarArr);
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f282c.clone();
    }
}
