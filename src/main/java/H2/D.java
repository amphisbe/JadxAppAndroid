package H2;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class D implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f3735b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f3736a;

    public D(q qVar) {
        this.f3736a = qVar;
    }

    @Override // H2.q
    public final boolean a(Object obj) {
        return f3735b.contains(((Uri) obj).getScheme());
    }

    @Override // H2.q
    public final p b(Object obj, int i7, int i9, B2.h hVar) {
        return this.f3736a.b(new f(((Uri) obj).toString()), i7, i9, hVar);
    }
}
