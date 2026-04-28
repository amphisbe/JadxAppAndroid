package g3;

import b7.InterfaceC0981b;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import h3.C3595a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lg3/a;", "", "Lh3/a;", "a", "Lh3/a;", "getAfterRequest", "()Lh3/a;", "afterRequest", "b", "getBeforeRequest", "beforeRequest", "", t.j, "Ljava/lang/String;", "getComment", "()Ljava/lang/String;", IStrategyStateSupplier.KEY_INFO_COMMENT, "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class C3507a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("afterRequest")
    private final C3595a afterRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("beforeRequest")
    private final C3595a beforeRequest;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(IStrategyStateSupplier.KEY_INFO_COMMENT)
    private final String comment;

    public C3507a() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3507a)) {
            return false;
        }
        C3507a c3507a = (C3507a) obj;
        return Intrinsics.areEqual(this.afterRequest, c3507a.afterRequest) && Intrinsics.areEqual(this.beforeRequest, c3507a.beforeRequest) && Intrinsics.areEqual(this.comment, c3507a.comment);
    }

    public final int hashCode() {
        C3595a c3595a = this.afterRequest;
        int iHashCode = (c3595a == null ? 0 : c3595a.hashCode()) * 31;
        C3595a c3595a2 = this.beforeRequest;
        int iHashCode2 = (iHashCode + (c3595a2 == null ? 0 : c3595a2.hashCode())) * 31;
        String str = this.comment;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        C3595a c3595a = this.afterRequest;
        C3595a c3595a2 = this.beforeRequest;
        String str = this.comment;
        StringBuilder sb2 = new StringBuilder("Cache(afterRequest=");
        sb2.append(c3595a);
        sb2.append(", beforeRequest=");
        sb2.append(c3595a2);
        sb2.append(", comment=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, str, ")");
    }

    public C3507a(int i7) {
        this.afterRequest = null;
        this.beforeRequest = null;
        this.comment = null;
    }
}
