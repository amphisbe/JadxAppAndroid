package f3;

import b7.InterfaceC0981b;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import com.vungle.ads.internal.ui.AdActivity;
import g3.C3507a;
import g3.C3509c;
import g3.C3510d;
import g3.C3511e;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001:\u00014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010$\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010*\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010-\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006R\u001c\u00100\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006R\u001c\u00103\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u0004\u001a\u0004\b2\u0010\u0006¨\u00065"}, d2 = {"Lf3/d;", "", "", "a", "Ljava/lang/String;", "getPageref", "()Ljava/lang/String;", "pageref", "b", "getStartedDateTime", "startedDateTime", "", t.j, "J", "getTime", "()J", "setTime", "(J)V", "time", "Lg3/c;", "d", "Lg3/c;", "getRequest", "()Lg3/c;", AdActivity.REQUEST_KEY_EXTRA, "Lg3/d;", "e", "Lg3/d;", "getResponse", "()Lg3/d;", "response", "Lg3/a;", "f", "Lg3/a;", "getCache", "()Lg3/a;", "cache", "Lg3/e;", "g", "Lg3/e;", "getTimings", "()Lg3/e;", "timings", "h", "getServerIPAddress", "serverIPAddress", t.f21488e, "getConnection", "connection", "j", "getComment", IStrategyStateSupplier.KEY_INFO_COMMENT, "f3/c", "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("pageref")
    private final String pageref;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("startedDateTime")
    private final String startedDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("time")
    private long time;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(AdActivity.REQUEST_KEY_EXTRA)
    private final C3509c request;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("response")
    private final C3510d response;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("cache")
    private final C3507a cache;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("timings")
    private final C3511e timings;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("serverIPAddress")
    private final String serverIPAddress;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("connection")
    private final String connection;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @InterfaceC0981b(IStrategyStateSupplier.KEY_INFO_COMMENT)
    private final String comment;

    public d(HttpTransaction transaction) {
        String startedDateTime;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Long requestDate = transaction.getRequestDate();
        if (requestDate != null) {
            long jLongValue = requestDate.longValue();
            Object obj = c.f31780a.get();
            Intrinsics.checkNotNull(obj);
            startedDateTime = ((SimpleDateFormat) obj).format(new Date(jLongValue));
            Intrinsics.checkNotNullExpressionValue(startedDateTime, "format(...)");
        } else {
            startedDateTime = null;
        }
        startedDateTime = startedDateTime == null ? "" : startedDateTime;
        long jA = new C3511e(transaction).a();
        C3509c request = new C3509c(transaction);
        C3510d response = new C3510d(transaction);
        C3507a cache = new C3507a(0);
        C3511e timings = new C3511e(transaction);
        Intrinsics.checkNotNullParameter(startedDateTime, "startedDateTime");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(timings, "timings");
        this.pageref = null;
        this.startedDateTime = startedDateTime;
        this.time = jA;
        this.request = request;
        this.response = response;
        this.cache = cache;
        this.timings = timings;
        this.serverIPAddress = null;
        this.connection = null;
        this.comment = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.pageref, dVar.pageref) && Intrinsics.areEqual(this.startedDateTime, dVar.startedDateTime) && this.time == dVar.time && Intrinsics.areEqual(this.request, dVar.request) && Intrinsics.areEqual(this.response, dVar.response) && Intrinsics.areEqual(this.cache, dVar.cache) && Intrinsics.areEqual(this.timings, dVar.timings) && Intrinsics.areEqual(this.serverIPAddress, dVar.serverIPAddress) && Intrinsics.areEqual(this.connection, dVar.connection) && Intrinsics.areEqual(this.comment, dVar.comment);
    }

    public final int hashCode() {
        String str = this.pageref;
        int iHashCode = (this.timings.hashCode() + ((this.cache.hashCode() + ((this.response.hashCode() + ((this.request.hashCode() + AbstractC4549a.c(this.time, AbstractC3879d.f((str == null ? 0 : str.hashCode()) * 31, 31, this.startedDateTime), 31)) * 31)) * 31)) * 31)) * 31;
        String str2 = this.serverIPAddress;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.connection;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.comment;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.pageref;
        String str2 = this.startedDateTime;
        long j = this.time;
        C3509c c3509c = this.request;
        C3510d c3510d = this.response;
        C3507a c3507a = this.cache;
        C3511e c3511e = this.timings;
        String str3 = this.serverIPAddress;
        String str4 = this.connection;
        String str5 = this.comment;
        StringBuilder sbQ = Z1.a.q("Entry(pageref=", str, ", startedDateTime=", str2, ", time=");
        sbQ.append(j);
        sbQ.append(", request=");
        sbQ.append(c3509c);
        sbQ.append(", response=");
        sbQ.append(c3510d);
        sbQ.append(", cache=");
        sbQ.append(c3507a);
        sbQ.append(", timings=");
        sbQ.append(c3511e);
        sbQ.append(", serverIPAddress=");
        sbQ.append(str3);
        AbstractC3879d.w(sbQ, ", connection=", str4, ", comment=", str5);
        sbQ.append(")");
        return sbQ.toString();
    }
}
