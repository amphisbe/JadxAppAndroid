package qb;

import ob.InterfaceC4153j;
import tb.AbstractC4469g;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f36489a = new r(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36490b = AbstractC4469g.k(32, 0, 0, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36491c = AbstractC4469g.k(10000, 0, 0, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G1.a f36492d = new G1.a("BUFFERED", 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G1.a f36493e = new G1.a("SHOULD_BUFFER", 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G1.a f36494f = new G1.a("S_RESUMING_BY_RCV", 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G1.a f36495g = new G1.a("RESUMING_BY_EB", 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G1.a f36496h = new G1.a("POISONED", 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final G1.a f36497i = new G1.a("DONE_RCV", 1);
    public static final G1.a j = new G1.a("INTERRUPTED_SEND", 1);
    public static final G1.a k = new G1.a("INTERRUPTED_RCV", 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final G1.a f36498l = new G1.a("CHANNEL_CLOSED", 1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final G1.a f36499m = new G1.a("SUSPEND", 1);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final G1.a f36500n = new G1.a("SUSPEND_NO_WAITER", 1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final G1.a f36501o = new G1.a("FAILED", 1);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final G1.a f36502p = new G1.a("NO_RECEIVE_RESULT", 1);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final G1.a f36503q = new G1.a("CLOSE_HANDLER_CLOSED", 1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final G1.a f36504r = new G1.a("CLOSE_HANDLER_INVOKED", 1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final G1.a f36505s = new G1.a("NO_CLOSE_CAUSE", 1);

    public static final boolean a(InterfaceC4153j interfaceC4153j, Object obj, W9.q qVar) {
        G1.a aVarB = interfaceC4153j.b(obj, qVar);
        if (aVarB == null) {
            return false;
        }
        interfaceC4153j.p(aVarB);
        return true;
    }
}
