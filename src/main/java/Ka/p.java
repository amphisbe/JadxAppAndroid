package Ka;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f4986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f4987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ p[] f4988c;

    static {
        p pVar = new p("RENDER_OVERRIDE", 0);
        f4986a = pVar;
        p pVar2 = new p("RENDER_OPEN", 1);
        f4987b = pVar2;
        p[] pVarArr = {pVar, pVar2, new p("RENDER_OPEN_OVERRIDE", 2)};
        f4988c = pVarArr;
        com.facebook.appevents.n.m(pVarArr);
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f4988c.clone();
    }
}
