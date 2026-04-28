package J0;

import android.text.TextUtils;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4315c;

    public s(String str, boolean z3, boolean z7) {
        this.f4313a = str;
        this.f4314b = z3;
        this.f4315c = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != s.class) {
            return false;
        }
        s sVar = (s) obj;
        return TextUtils.equals(this.f4313a, sVar.f4313a) && this.f4314b == sVar.f4314b && this.f4315c == sVar.f4315c;
    }

    public final int hashCode() {
        return ((AbstractC3879d.f(31, 31, this.f4313a) + (this.f4314b ? 1231 : 1237)) * 31) + (this.f4315c ? 1231 : 1237);
    }
}
