package k3;

import b7.InterfaceC0981b;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001d"}, d2 = {"Lk3/a;", "", "", "a", "Ljava/lang/Long;", "getSize", "()Ljava/lang/Long;", "size", "", "b", "Ljava/lang/Integer;", "getCompression", "()Ljava/lang/Integer;", "compression", "", t.j, "Ljava/lang/String;", "getMimeType", "()Ljava/lang/String;", "mimeType", "d", "getText", MimeTypes.BASE_TYPE_TEXT, "e", "getEncoding", "encoding", "f", "getComment", IStrategyStateSupplier.KEY_INFO_COMMENT, "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f33788g = new a(0L, 0, "text/plain", "", 48);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("size")
    private final Long size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("compression")
    private final Integer compression;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("mimeType")
    private final String mimeType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(MimeTypes.BASE_TYPE_TEXT)
    private final String text;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("encoding")
    private final String encoding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(IStrategyStateSupplier.KEY_INFO_COMMENT)
    private final String comment;

    public a(Long l9, Integer num, String mimeType, String str, int i7) {
        num = (i7 & 2) != 0 ? null : num;
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.size = l9;
        this.compression = num;
        this.mimeType = mimeType;
        this.text = str;
        this.encoding = null;
        this.comment = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.size, aVar.size) && Intrinsics.areEqual(this.compression, aVar.compression) && Intrinsics.areEqual(this.mimeType, aVar.mimeType) && Intrinsics.areEqual(this.text, aVar.text) && Intrinsics.areEqual(this.encoding, aVar.encoding) && Intrinsics.areEqual(this.comment, aVar.comment);
    }

    public final int hashCode() {
        Long l9 = this.size;
        int iHashCode = (l9 == null ? 0 : l9.hashCode()) * 31;
        Integer num = this.compression;
        int iF = AbstractC3879d.f((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.mimeType);
        String str = this.text;
        int iHashCode2 = (iF + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.encoding;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.comment;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        Long l9 = this.size;
        Integer num = this.compression;
        String str = this.mimeType;
        String str2 = this.text;
        String str3 = this.encoding;
        String str4 = this.comment;
        StringBuilder sb2 = new StringBuilder("Content(size=");
        sb2.append(l9);
        sb2.append(", compression=");
        sb2.append(num);
        sb2.append(", mimeType=");
        AbstractC3879d.w(sb2, str, ", text=", str2, ", encoding=");
        return e.j(sb2, str3, ", comment=", str4, ")");
    }
}
