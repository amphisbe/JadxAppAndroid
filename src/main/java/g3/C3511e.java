package g3;

import b7.InterfaceC0981b;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.strategrycenter.IStrategyStateSupplier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: g3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010!\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lg3/e;", "", "", "a", "Ljava/lang/Long;", "getBlocked", "()Ljava/lang/Long;", "blocked", "b", "getDns", "dns", t.j, "getSsl", TTVideoEngineInterface.PLAY_API_KEY_SSL, "d", "J", "getConnect", "()J", "connect", "e", "getSend", "send", "f", "getWait", "wait", "g", "getReceive", "receive", "", "h", "Ljava/lang/String;", "getComment", "()Ljava/lang/String;", IStrategyStateSupplier.KEY_INFO_COMMENT, "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class C3511e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("blocked")
    private final Long blocked;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("dns")
    private final Long dns;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(TTVideoEngineInterface.PLAY_API_KEY_SSL)
    private final Long ssl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("connect")
    private final long connect;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("send")
    private final long send;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("wait")
    private final long wait;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("receive")
    private final long receive;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b(IStrategyStateSupplier.KEY_INFO_COMMENT)
    private final String comment;

    public C3511e(HttpTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Long tookMs = transaction.getTookMs();
        long jLongValue = tookMs != null ? tookMs.longValue() : 0L;
        Intrinsics.checkNotNullParameter("The information described by this object is incomplete.", IStrategyStateSupplier.KEY_INFO_COMMENT);
        this.blocked = null;
        this.dns = null;
        this.ssl = null;
        this.connect = 0L;
        this.send = 0L;
        this.wait = jLongValue;
        this.receive = 0L;
        this.comment = "The information described by this object is incomplete.";
    }

    public final long a() {
        Long l9 = this.blocked;
        long jLongValue = l9 != null ? l9.longValue() : 0L;
        Long l10 = this.dns;
        long jLongValue2 = jLongValue + (l10 != null ? l10.longValue() : 0L);
        Long l11 = this.ssl;
        return jLongValue2 + (l11 != null ? l11.longValue() : 0L) + this.connect + this.send + this.wait + this.receive;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3511e)) {
            return false;
        }
        C3511e c3511e = (C3511e) obj;
        return Intrinsics.areEqual(this.blocked, c3511e.blocked) && Intrinsics.areEqual(this.dns, c3511e.dns) && Intrinsics.areEqual(this.ssl, c3511e.ssl) && this.connect == c3511e.connect && this.send == c3511e.send && this.wait == c3511e.wait && this.receive == c3511e.receive && Intrinsics.areEqual(this.comment, c3511e.comment);
    }

    public final int hashCode() {
        Long l9 = this.blocked;
        int iHashCode = (l9 == null ? 0 : l9.hashCode()) * 31;
        Long l10 = this.dns;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.ssl;
        return this.comment.hashCode() + AbstractC4549a.c(this.receive, AbstractC4549a.c(this.wait, AbstractC4549a.c(this.send, AbstractC4549a.c(this.connect, (iHashCode2 + (l11 != null ? l11.hashCode() : 0)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        Long l9 = this.blocked;
        Long l10 = this.dns;
        Long l11 = this.ssl;
        long j = this.connect;
        long j9 = this.send;
        long j10 = this.wait;
        long j11 = this.receive;
        String str = this.comment;
        StringBuilder sb2 = new StringBuilder("Timings(blocked=");
        sb2.append(l9);
        sb2.append(", dns=");
        sb2.append(l10);
        sb2.append(", ssl=");
        sb2.append(l11);
        sb2.append(", connect=");
        sb2.append(j);
        AbstractC4549a.p(sb2, ", send=", j9, ", wait=");
        sb2.append(j10);
        AbstractC4549a.p(sb2, ", receive=", j11, ", comment=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, str, ")");
    }
}
