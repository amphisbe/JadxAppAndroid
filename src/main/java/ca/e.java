package Ca;

import com.facebook.appevents.g;
import java.security.AccessControlException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f1050i;
    public static final HashMap j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f1054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f1055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f1056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f1057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f1058h;

    static {
        try {
            f1050i = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f1050i = false;
        }
        HashMap map = new HashMap();
        j = map;
        map.put(g.G(new Ia.c("kotlin.jvm.internal.KotlinClass")), a.f1032e);
        map.put(g.G(new Ia.c("kotlin.jvm.internal.KotlinFileFacade")), a.f1033f);
        map.put(g.G(new Ia.c("kotlin.jvm.internal.KotlinMultifileClass")), a.f1035h);
        map.put(g.G(new Ia.c("kotlin.jvm.internal.KotlinMultifileClassPart")), a.f1036i);
        map.put(g.G(new Ia.c("kotlin.jvm.internal.KotlinSyntheticClass")), a.f1034g);
    }
}
