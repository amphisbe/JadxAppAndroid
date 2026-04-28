package B;

import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f379f;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        String str = this.f377d;
        String str2 = a0Var.f377d;
        return (str == null && str2 == null) ? Objects.equals(Objects.toString(this.f374a), Objects.toString(a0Var.f374a)) && Objects.equals(this.f376c, a0Var.f376c) && Boolean.valueOf(this.f378e).equals(Boolean.valueOf(a0Var.f378e)) && Boolean.valueOf(this.f379f).equals(Boolean.valueOf(a0Var.f379f)) : Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f377d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.f374a, this.f376c, Boolean.valueOf(this.f378e), Boolean.valueOf(this.f379f));
    }
}
