package ta;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public class G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G f37529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G f37530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G f37531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F f37532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ G[] f37533f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f37534a;

    static {
        G g10 = new G("NULL", 0, null);
        f37529b = g10;
        G g11 = new G("INDEX", 1, -1);
        f37530c = g11;
        G g12 = new G("FALSE", 2, Boolean.FALSE);
        f37531d = g12;
        F f5 = new F("MAP_GET_OR_DEFAULT", 3, null);
        f37532e = f5;
        G[] gArr = {g10, g11, g12, f5};
        f37533f = gArr;
        com.facebook.appevents.n.m(gArr);
    }

    public G(String str, int i7, Object obj) {
        this.f37534a = obj;
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f37533f.clone();
    }
}
