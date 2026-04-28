package I6;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f4074b;

    public c(String str, Map map) {
        this.f4073a = str;
        this.f4074b = map;
    }

    public static c a(String str) {
        return new c(str, Collections.emptyMap());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f4073a.equals(cVar.f4073a) && this.f4074b.equals(cVar.f4074b);
    }

    public final int hashCode() {
        return this.f4074b.hashCode() + (this.f4073a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f4073a + ", properties=" + this.f4074b.values() + "}";
    }
}
