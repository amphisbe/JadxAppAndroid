package i3;

import b7.InterfaceC0981b;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import j3.C3700a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0014"}, d2 = {"Li3/a;", "", "", "a", "Ljava/lang/String;", "getMimeType", "()Ljava/lang/String;", "mimeType", "Lj3/a;", "b", "Lj3/a;", "getParams", "()Lj3/a;", MetricsSQLiteCacheKt.METRICS_PARAMS, t.j, "getText", MimeTypes.BASE_TYPE_TEXT, "d", "getComment", IStrategyStateSupplier.KEY_INFO_COMMENT, "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class C3669a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("mimeType")
    private final String mimeType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(MetricsSQLiteCacheKt.METRICS_PARAMS)
    private final C3700a params;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(MimeTypes.BASE_TYPE_TEXT)
    private final String text;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(IStrategyStateSupplier.KEY_INFO_COMMENT)
    private final String comment;

    public C3669a(HttpTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        String mimeType = transaction.getRequestContentType();
        mimeType = mimeType == null ? "application/octet-stream" : mimeType;
        String requestBody = transaction.getRequestBody();
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.mimeType = mimeType;
        this.params = null;
        this.text = requestBody;
        this.comment = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3669a)) {
            return false;
        }
        C3669a c3669a = (C3669a) obj;
        return Intrinsics.areEqual(this.mimeType, c3669a.mimeType) && Intrinsics.areEqual(this.params, c3669a.params) && Intrinsics.areEqual(this.text, c3669a.text) && Intrinsics.areEqual(this.comment, c3669a.comment);
    }

    public final int hashCode() {
        int iHashCode = this.mimeType.hashCode() * 31;
        C3700a c3700a = this.params;
        int iHashCode2 = (iHashCode + (c3700a == null ? 0 : c3700a.hashCode())) * 31;
        String str = this.text;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.comment;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.mimeType;
        C3700a c3700a = this.params;
        String str2 = this.text;
        String str3 = this.comment;
        StringBuilder sb2 = new StringBuilder("PostData(mimeType=");
        sb2.append(str);
        sb2.append(", params=");
        sb2.append(c3700a);
        sb2.append(", text=");
        return e.j(sb2, str2, ", comment=", str3, ")");
    }
}
