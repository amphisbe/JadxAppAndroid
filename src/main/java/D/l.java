package D;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f1127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f1128b;

    public l(Resources resources, Resources.Theme theme) {
        this.f1127a = resources;
        this.f1128b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f1127a.equals(lVar.f1127a) && Objects.equals(this.f1128b, lVar.f1128b);
    }

    public final int hashCode() {
        return Objects.hash(this.f1127a, this.f1128b);
    }
}
