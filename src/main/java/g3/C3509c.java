package g3;

import K9.q;
import K9.w;
import Pb.E;
import Pb.F;
import b7.InterfaceC0981b;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import d3.C3300a;
import i3.C3669a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: g3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R\u001c\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010*\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u001a\u0010-\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&R\u001c\u00100\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006¨\u00061"}, d2 = {"Lg3/c;", "", "", "a", "Ljava/lang/String;", "getMethod", "()Ljava/lang/String;", "method", "b", "getUrl", "url", t.j, "getHttpVersion", "httpVersion", "", "d", "Ljava/util/List;", "getCookies", "()Ljava/util/List;", "cookies", "Lg3/b;", "e", "getHeaders", IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS, "Li3/b;", "f", "getQueryString", "queryString", "Li3/a;", "g", "Li3/a;", "getPostData", "()Li3/a;", "postData", "", "h", "J", "getHeadersSize", "()J", "headersSize", t.f21488e, "getBodySize", "bodySize", "j", "getTotalSize", "totalSize", "k", "getComment", IStrategyStateSupplier.KEY_INFO_COMMENT, "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Request.kt\ncom/chuckerteam/chucker/internal/data/har/log/entry/Request\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1557#2:37\n1628#2,3:38\n1#3:41\n*S KotlinDebug\n*F\n+ 1 Request.kt\ncom/chuckerteam/chucker/internal/data/har/log/entry/Request\n*L\n28#1:37\n28#1:38,3\n*E\n"})
public final /* data */ class C3509c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("method")
    private final String method;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("url")
    private final String url;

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
    @InterfaceC0981b("queryString")
    private final List<i3.b> queryString;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("postData")
    private final C3669a postData;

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
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List<i3.b>] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List<g3.b>] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    public C3509c(HttpTransaction transaction) {
        ?? headers;
        ?? queryString;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        String method = transaction.getMethod();
        method = method == null ? "" : method;
        String url = transaction.getUrl();
        url = url == null ? "" : url;
        String httpVersion = transaction.getProtocol();
        httpVersion = httpVersion == null ? "" : httpVersion;
        List<C3300a> parsedRequestHeaders = transaction.getParsedRequestHeaders();
        w cookies = w.f4882a;
        if (parsedRequestHeaders != null) {
            List<C3300a> list = parsedRequestHeaders;
            headers = new ArrayList(q.k0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                headers.add(new C3508b((C3300a) it.next()));
            }
        } else {
            headers = cookies;
        }
        String url2 = transaction.getUrl();
        if (url2 != null) {
            Intrinsics.checkNotNullParameter(url2, "<this>");
            E e2 = new E();
            e2.d(url2, null);
            F url3 = e2.a();
            Intrinsics.checkNotNullParameter(url3, "url");
            ArrayList arrayList = url3.f6419g;
            int size = arrayList != null ? arrayList.size() / 2 : 0;
            queryString = new ArrayList(size);
            for (int i7 = 0; i7 < size; i7++) {
                if (arrayList == null) {
                    throw new IndexOutOfBoundsException();
                }
                int i9 = i7 * 2;
                Object obj = arrayList.get(i9);
                Intrinsics.checkNotNull(obj);
                String str = (String) obj;
                String str2 = (String) arrayList.get(i9 + 1);
                if (str2 == null) {
                    str2 = "";
                }
                queryString.add(new i3.b(str, str2));
            }
        } else {
            queryString = cookies;
        }
        C3669a c3669a = transaction.getRequestPayloadSize() != null ? new C3669a(transaction) : null;
        Long requestHeadersSize = transaction.getRequestHeadersSize();
        long jLongValue = requestHeadersSize != null ? requestHeadersSize.longValue() : 0L;
        Long requestPayloadSize = transaction.getRequestPayloadSize();
        long jLongValue2 = requestPayloadSize != null ? requestPayloadSize.longValue() : 0L;
        long requestTotalSize = transaction.getRequestTotalSize();
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(httpVersion, "httpVersion");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryString, "queryString");
        this.method = method;
        this.url = url;
        this.httpVersion = httpVersion;
        this.cookies = cookies;
        this.headers = headers;
        this.queryString = queryString;
        this.postData = c3669a;
        this.headersSize = jLongValue;
        this.bodySize = jLongValue2;
        this.totalSize = requestTotalSize;
        this.comment = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3509c)) {
            return false;
        }
        C3509c c3509c = (C3509c) obj;
        return Intrinsics.areEqual(this.method, c3509c.method) && Intrinsics.areEqual(this.url, c3509c.url) && Intrinsics.areEqual(this.httpVersion, c3509c.httpVersion) && Intrinsics.areEqual(this.cookies, c3509c.cookies) && Intrinsics.areEqual(this.headers, c3509c.headers) && Intrinsics.areEqual(this.queryString, c3509c.queryString) && Intrinsics.areEqual(this.postData, c3509c.postData) && this.headersSize == c3509c.headersSize && this.bodySize == c3509c.bodySize && this.totalSize == c3509c.totalSize && Intrinsics.areEqual(this.comment, c3509c.comment);
    }

    public final int hashCode() {
        int iD = AbstractC4549a.d(this.queryString, AbstractC4549a.d(this.headers, AbstractC4549a.d(this.cookies, AbstractC3879d.f(AbstractC3879d.f(this.method.hashCode() * 31, 31, this.url), 31, this.httpVersion), 31), 31), 31);
        C3669a c3669a = this.postData;
        int iC = AbstractC4549a.c(this.totalSize, AbstractC4549a.c(this.bodySize, AbstractC4549a.c(this.headersSize, (iD + (c3669a == null ? 0 : c3669a.hashCode())) * 31, 31), 31), 31);
        String str = this.comment;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str = this.method;
        String str2 = this.url;
        String str3 = this.httpVersion;
        List<Object> list = this.cookies;
        List<C3508b> list2 = this.headers;
        List<i3.b> list3 = this.queryString;
        C3669a c3669a = this.postData;
        long j = this.headersSize;
        long j9 = this.bodySize;
        long j10 = this.totalSize;
        String str4 = this.comment;
        StringBuilder sbQ = Z1.a.q("Request(method=", str, ", url=", str2, ", httpVersion=");
        sbQ.append(str3);
        sbQ.append(", cookies=");
        sbQ.append(list);
        sbQ.append(", headers=");
        sbQ.append(list2);
        sbQ.append(", queryString=");
        sbQ.append(list3);
        sbQ.append(", postData=");
        sbQ.append(c3669a);
        sbQ.append(", headersSize=");
        sbQ.append(j);
        AbstractC4549a.p(sbQ, ", bodySize=", j9, ", totalSize=");
        sbQ.append(j10);
        sbQ.append(", comment=");
        sbQ.append(str4);
        sbQ.append(")");
        return sbQ.toString();
    }
}
