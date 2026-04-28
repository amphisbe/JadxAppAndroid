package v6;

import com.applovin.impl.N;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38297b;

    public v(String str, String str2) {
        this.f38296a = str;
        this.f38297b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.areEqual(this.f38296a, vVar.f38296a) && Intrinsics.areEqual(this.f38297b, vVar.f38297b);
    }

    public final int hashCode() {
        String str = this.f38296a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f38297b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FirebaseInstallationId(fid=");
        sb2.append(this.f38296a);
        sb2.append(", authToken=");
        return N.n(sb2, this.f38297b, ')');
    }
}
