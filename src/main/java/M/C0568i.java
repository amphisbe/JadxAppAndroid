package M;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: M.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0568i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f5529a;

    public C0568i(DisplayCutout displayCutout) {
        this.f5529a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0568i.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f5529a, ((C0568i) obj).f5529a);
    }

    public final int hashCode() {
        return this.f5529a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f5529a + "}";
    }
}
