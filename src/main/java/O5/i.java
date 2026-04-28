package o5;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f35504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l5.c f35505c;

    public i(String str, byte[] bArr, l5.c cVar) {
        this.f35503a = str;
        this.f35504b = bArr;
        this.f35505c = cVar;
    }

    public static a2.f a() {
        a2.f fVar = new a2.f(15, false);
        fVar.f9078d = l5.c.f34142a;
        return fVar;
    }

    public final i b(l5.c cVar) {
        a2.f fVarA = a();
        fVarA.D(this.f35503a);
        if (cVar == null) {
            throw new NullPointerException("Null priority");
        }
        fVarA.f9078d = cVar;
        fVarA.f9077c = this.f35504b;
        return fVarA.i();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f35503a.equals(iVar.f35503a) && Arrays.equals(this.f35504b, iVar.f35504b) && this.f35505c.equals(iVar.f35505c);
    }

    public final int hashCode() {
        return ((((this.f35503a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f35504b)) * 1000003) ^ this.f35505c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f35504b;
        return "TransportContext(" + this.f35503a + ", " + this.f35505c + ", " + (bArr == null ? "" : Base64.encodeToString(bArr, 2)) + ")";
    }
}
