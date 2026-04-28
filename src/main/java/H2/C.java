package H2;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class C implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f3733b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3734a;

    public C(B b8) {
        this.f3734a = b8;
    }

    @Override // H2.q
    public final boolean a(Object obj) {
        return f3733b.contains(((Uri) obj).getScheme());
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [H2.B, java.lang.Object] */
    @Override // H2.q
    public final p b(Object obj, int i7, int i9, B2.h hVar) {
        Uri uri = (Uri) obj;
        return new p(new W2.b(uri), this.f3734a.l(uri));
    }
}
