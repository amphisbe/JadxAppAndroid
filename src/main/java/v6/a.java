package V6;

import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7947b;

    public a(String str, String str2) {
        this.f7946a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f7947b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f7946a.equals(aVar.f7946a) && this.f7947b.equals(aVar.f7947b);
    }

    public final int hashCode() {
        return ((this.f7946a.hashCode() ^ 1000003) * 1000003) ^ this.f7947b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f7946a);
        sb2.append(", version=");
        return e.i(sb2, this.f7947b, "}");
    }
}
