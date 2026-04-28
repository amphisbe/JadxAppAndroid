package com.kwai.network.a;

import F0.C0470q;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class wo extends mo<d2> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yn f23660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d2 f23661f;

    public wo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull d2 d2Var) {
        super(ulVar, map, d2Var);
        this.f23660e = new yn();
        this.f23661f = d2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(qj qjVar, long j, long j9, long j10) {
        if (u8.a(this.f23661f.f21901b, 1, (qj<?>) qjVar) >= this.f23661f.f21902c) {
            d();
            this.f23660e.a();
        }
    }

    @Override // com.kwai.network.a.so
    public boolean a() {
        d2 d2Var = this.f23661f;
        if (d2Var.f21902c <= 0) {
            return false;
        }
        Pair<ln, View> pairA = tl.a(this.f22754a, d2Var.f21901b);
        if (pairA == null || ((ln) pairA.first).j() == null || ((ln) pairA.first).j().f23706b == null) {
            gc.c("ADBrowserLogger", "ADVideoDurationTimeoutT 查找view失败，viewKey: " + this.f23661f.f21901b);
            return false;
        }
        this.f23660e.a(this.f23661f.f21902c / 10, new C0470q(22, this, ((ln) pairA.first).j().f23706b));
        return true;
    }

    @Override // com.kwai.network.a.so
    public void b() {
        c();
        this.f23660e.a();
    }
}
