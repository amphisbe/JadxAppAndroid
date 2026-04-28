package h3;

import b7.InterfaceC0981b;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: renamed from: h3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u0017"}, d2 = {"Lh3/a;", "", "", "a", "Ljava/lang/String;", "getExpires", "()Ljava/lang/String;", "expires", "b", "getLastAccess", "lastAccess", t.j, "getETag", "eTag", "", "d", "I", "getHitCount", "()I", "hitCount", "e", "getComment", IStrategyStateSupplier.KEY_INFO_COMMENT, "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class C3595a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("expires")
    private final String expires;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("lastAccess")
    private final String lastAccess;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("eTag")
    private final String eTag;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("hitCount")
    private final int hitCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(IStrategyStateSupplier.KEY_INFO_COMMENT)
    private final String comment;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3595a)) {
            return false;
        }
        C3595a c3595a = (C3595a) obj;
        return Intrinsics.areEqual(this.expires, c3595a.expires) && Intrinsics.areEqual(this.lastAccess, c3595a.lastAccess) && Intrinsics.areEqual(this.eTag, c3595a.eTag) && this.hitCount == c3595a.hitCount && Intrinsics.areEqual(this.comment, c3595a.comment);
    }

    public final int hashCode() {
        String str = this.expires;
        int iA = e.a(this.hitCount, AbstractC3879d.f(AbstractC3879d.f((str == null ? 0 : str.hashCode()) * 31, 31, this.lastAccess), 31, this.eTag), 31);
        String str2 = this.comment;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.expires;
        String str2 = this.lastAccess;
        String str3 = this.eTag;
        int i7 = this.hitCount;
        String str4 = this.comment;
        StringBuilder sbQ = Z1.a.q("SecondaryRequest(expires=", str, ", lastAccess=", str2, ", eTag=");
        AbstractC3879d.u(i7, str3, ", hitCount=", ", comment=", sbQ);
        return e.i(sbQ, str4, ")");
    }
}
