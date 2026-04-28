package A1;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractCollection f85a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(List topics) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        this.f85a = (AbstractCollection) topics;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractCollection, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.AbstractCollection, java.util.List] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        ?? r02 = this.f85a;
        b bVar = (b) obj;
        if (r02.size() != bVar.f85a.size()) {
            return false;
        }
        return Intrinsics.areEqual(new HashSet((Collection) r02), new HashSet(bVar.f85a));
    }

    public final int hashCode() {
        return Objects.hash(this.f85a);
    }

    public final String toString() {
        return "Topics=" + this.f85a;
    }
}
