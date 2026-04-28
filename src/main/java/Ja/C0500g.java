package Ja;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Ja.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0500g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f4547b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f4548a;

    static {
        new C0500g(0);
    }

    public C0500g() {
        this.f4548a = new HashMap();
    }

    public final void a(C0506m c0506m) {
        this.f4548a.put(new C0499f(c0506m.f4562d.f4556a, c0506m.f4559a), c0506m);
    }

    public C0500g(int i7) {
        this.f4548a = Collections.emptyMap();
    }
}
