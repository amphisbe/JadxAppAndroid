package com.mbridge.msdk.tracker;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
class q implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f29021a;

    public q(g gVar) {
        this.f29021a = gVar;
    }

    @Override // com.mbridge.msdk.tracker.l
    public void a(e eVar) {
        if (y.b(this.f29021a)) {
            return;
        }
        this.f29021a.a(eVar);
    }

    @Override // com.mbridge.msdk.tracker.l
    public void b(e eVar) {
        if (y.b(this.f29021a)) {
            return;
        }
        try {
            h hVarE = eVar.e();
            if (y.a(hVarE)) {
                eVar.a(hVarE.a(eVar));
            }
            this.f29021a.b(eVar);
        } catch (Exception e2) {
            if (a.f28793a) {
                Log.e("TrackManager", "process event error", e2);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.l
    public long[] a() {
        if (y.b(this.f29021a)) {
            return new long[]{0, 0};
        }
        return this.f29021a.a();
    }
}
