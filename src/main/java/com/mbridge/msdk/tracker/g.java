package com.mbridge.msdk.tracker;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f28807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f28808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicLong f28809c = new AtomicLong(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long[] f28810d = new long[2];

    public g(c cVar, s sVar) {
        this.f28807a = cVar;
        this.f28808b = sVar;
    }

    @Override // com.mbridge.msdk.tracker.l
    public void a(e eVar) {
        try {
            long jIncrementAndGet = this.f28809c.incrementAndGet();
            this.f28810d[0] = System.currentTimeMillis();
            this.f28810d[1] = jIncrementAndGet;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("TrackManager", "notice error", e2);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.l
    public void b(e eVar) {
        try {
            i iVar = new i(eVar);
            iVar.a(1);
            iVar.b(0);
            iVar.a(System.currentTimeMillis() + eVar.f());
            this.f28807a.a(iVar);
            this.f28808b.k();
            this.f28808b.e();
            this.f28808b.a(eVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("TrackManager", "process error", e2);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.l
    public long[] a() {
        long[] jArr = this.f28810d;
        return jArr.length == 0 ? new long[]{0, 0} : jArr;
    }
}
