package n2;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f34879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34880b;

    public c(Bitmap bitmap, Map map) {
        this.f34879a = bitmap;
        this.f34880b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f34879a, cVar.f34879a) && Intrinsics.areEqual(this.f34880b, cVar.f34880b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f34880b.hashCode() + (this.f34879a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(bitmap=" + this.f34879a + ", extras=" + this.f34880b + ')';
    }
}
