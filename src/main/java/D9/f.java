package D9;

import java.io.Serializable;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Serializable {
    private static final long serialVersionUID = 8613291105982758093L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f1547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f1548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1549f;

    public f(int i7, int i9, String str) {
        this(i9, str, str, null, null);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Property \"");
        sb2.append(this.f1545b);
        sb2.append("\" (ID: ");
        return AbstractC3879d.p(sb2, this.f1544a, ")");
    }

    public f(int i7, String str, String str2, Class cls, Class cls2) {
        this.f1544a = i7;
        this.f1545b = str;
        this.f1546c = str2;
        this.f1547d = cls;
        this.f1548e = cls2;
    }
}
