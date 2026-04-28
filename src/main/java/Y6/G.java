package y6;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class G extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f39460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39461b;

    public G(List list, String str) {
        this.f39460a = list;
        this.f39461b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        if (this.f39460a.equals(((G) t0Var).f39460a)) {
            String str = this.f39461b;
            if (str == null) {
                if (((G) t0Var).f39461b == null) {
                    return true;
                }
            } else if (str.equals(((G) t0Var).f39461b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f39460a.hashCode() ^ 1000003) * 1000003;
        String str = this.f39461b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f39460a);
        sb2.append(", orgId=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f39461b, "}");
    }
}
