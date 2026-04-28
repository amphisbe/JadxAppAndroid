package Aa;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f309a;

    public s(int i7) {
        switch (i7) {
            case 1:
                this.f309a = new LinkedHashMap();
                break;
            default:
                this.f309a = new LinkedHashMap();
                break;
        }
    }

    public Fb.w a() {
        return new Fb.w(this.f309a);
    }

    public Fb.j b(Fb.j element, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        return (Fb.j) this.f309a.put(key, element);
    }
}
