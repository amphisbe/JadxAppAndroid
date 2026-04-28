package g3;

import K9.q;
import K9.w;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import d3.C3300a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: g3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001c\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b\"\u0010\fR\u001a\u0010)\u001a\u00020$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\u00020$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\u001a\u0010/\u001a\u00020$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\u001c\u00102\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\n\u001a\u0004\b1\u0010\f¨\u00063"}, d2 = {"Lg3/d;", "", "", "a", "I", "getStatus", "()I", NotificationCompat.CATEGORY_STATUS, "", "b", "Ljava/lang/String;", "getStatusText", "()Ljava/lang/String;", "statusText", t.j, "getHttpVersion", "httpVersion", "", "d", "Ljava/util/List;", "getCookies", "()Ljava/util/List;", "cookies", "Lg3/b;", "e", "getHeaders", IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS, "Lk3/a;", "f", "Lk3/a;", "getContent", "()Lk3/a;", "content", "g", "getRedirectUrl", "redirectUrl", "", "h", "J", "getHeadersSize", "()J", "headersSize", t.f21488e, "getBodySize", "bodySize", "j", "getTotalSize", "totalSize", "k", "getComment", IStrategyStateSupplier.KEY_INFO_COMMENT, "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Response.kt\ncom/chuckerteam/chucker/internal/data/har/log/entry/Response\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1557#2:35\n1628#2,3:36\n1#3:39\n*S KotlinDebug\n*F\n+ 1 Response.kt\ncom/chuckerteam/chucker/internal/data/har/log/entry/Response\n*L\n27#1:35\n27#1:36,3\n*E\n"})
public final /* data */ class C3510d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
    private final int status;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("statusText")
    private final String statusText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("httpVersion")
    private final String httpVersion;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("cookies")
    private final List<Object> cookies;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS)
    private final List<C3508b> headers;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("content")
    private final k3.a content;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("redirectURL")
    private final String redirectUrl;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("headersSize")
    private final long headersSize;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("bodySize")
    private final long bodySize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @InterfaceC0981b("totalSize")
    private final long totalSize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @InterfaceC0981b(IStrategyStateSupplier.KEY_INFO_COMMENT)
    private final String comment;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List<g3.b>] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    public C3510d(HttpTransaction transaction) {
        ?? headers;
        k3.a aVar;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Integer responseCode = transaction.getResponseCode();
        int iIntValue = responseCode != null ? responseCode.intValue() : 0;
        String statusText = transaction.getResponseMessage();
        statusText = statusText == null ? "" : statusText;
        String httpVersion = transaction.getProtocol();
        httpVersion = httpVersion == null ? "" : httpVersion;
        List<C3300a> parsedResponseHeaders = transaction.getParsedResponseHeaders();
        w cookies = w.f4882a;
        if (parsedResponseHeaders != null) {
            List<C3300a> list = parsedResponseHeaders;
            headers = new ArrayList(q.k0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                headers.add(new C3508b((C3300a) it.next()));
            }
        } else {
            headers = cookies;
        }
        if (transaction.getResponsePayloadSize() != null) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            Long responsePayloadSize = transaction.getResponsePayloadSize();
            String responseContentType = transaction.getResponseContentType();
            aVar = new k3.a(responsePayloadSize, null, responseContentType == null ? "application/octet-stream" : responseContentType, transaction.getResponseBody(), 50);
        } else {
            aVar = k3.a.f33788g;
        }
        Long responseHeadersSize = transaction.getResponseHeadersSize();
        long jLongValue = responseHeadersSize != null ? responseHeadersSize.longValue() : 0L;
        long harResponseBodySize = transaction.getHarResponseBodySize();
        long responseTotalSize = transaction.getResponseTotalSize();
        Intrinsics.checkNotNullParameter(statusText, "statusText");
        Intrinsics.checkNotNullParameter(httpVersion, "httpVersion");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter("", "redirectUrl");
        this.status = iIntValue;
        this.statusText = statusText;
        this.httpVersion = httpVersion;
        this.cookies = cookies;
        this.headers = headers;
        this.content = aVar;
        this.redirectUrl = "";
        this.headersSize = jLongValue;
        this.bodySize = harResponseBodySize;
        this.totalSize = responseTotalSize;
        this.comment = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3510d)) {
            return false;
        }
        C3510d c3510d = (C3510d) obj;
        return this.status == c3510d.status && Intrinsics.areEqual(this.statusText, c3510d.statusText) && Intrinsics.areEqual(this.httpVersion, c3510d.httpVersion) && Intrinsics.areEqual(this.cookies, c3510d.cookies) && Intrinsics.areEqual(this.headers, c3510d.headers) && Intrinsics.areEqual(this.content, c3510d.content) && Intrinsics.areEqual(this.redirectUrl, c3510d.redirectUrl) && this.headersSize == c3510d.headersSize && this.bodySize == c3510d.bodySize && this.totalSize == c3510d.totalSize && Intrinsics.areEqual(this.comment, c3510d.comment);
    }

    public final int hashCode() {
        int iD = AbstractC4549a.d(this.headers, AbstractC4549a.d(this.cookies, AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.status) * 31, 31, this.statusText), 31, this.httpVersion), 31), 31);
        k3.a aVar = this.content;
        int iC = AbstractC4549a.c(this.totalSize, AbstractC4549a.c(this.bodySize, AbstractC4549a.c(this.headersSize, AbstractC3879d.f((iD + (aVar == null ? 0 : aVar.hashCode())) * 31, 31, this.redirectUrl), 31), 31), 31);
        String str = this.comment;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        int i7 = this.status;
        String str = this.statusText;
        String str2 = this.httpVersion;
        List<Object> list = this.cookies;
        List<C3508b> list2 = this.headers;
        k3.a aVar = this.content;
        String str3 = this.redirectUrl;
        long j = this.headersSize;
        long j9 = this.bodySize;
        long j10 = this.totalSize;
        String str4 = this.comment;
        StringBuilder sbP = Z1.a.p(i7, "Response(status=", ", statusText=", str, ", httpVersion=");
        sbP.append(str2);
        sbP.append(", cookies=");
        sbP.append(list);
        sbP.append(", headers=");
        sbP.append(list2);
        sbP.append(", content=");
        sbP.append(aVar);
        sbP.append(", redirectUrl=");
        sbP.append(str3);
        sbP.append(", headersSize=");
        sbP.append(j);
        AbstractC4549a.p(sbP, ", bodySize=", j9, ", totalSize=");
        sbP.append(j10);
        sbP.append(", comment=");
        sbP.append(str4);
        sbP.append(")");
        return sbP.toString();
    }
}
