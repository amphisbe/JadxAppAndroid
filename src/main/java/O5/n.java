package o5;

import java.util.Set;
import l5.C3845b;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements l5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f35516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f35517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f35518c;

    public n(Set set, i iVar, o oVar) {
        this.f35516a = set;
        this.f35517b = iVar;
        this.f35518c = oVar;
    }

    public final A5.e a(String str, C3845b c3845b, l5.d dVar) {
        Set set = this.f35516a;
        if (set.contains(c3845b)) {
            return new A5.e(this.f35517b, str, c3845b, dVar, this.f35518c, 9);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c3845b, set));
    }
}
