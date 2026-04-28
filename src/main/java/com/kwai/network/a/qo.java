package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class qo extends mo<d1> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final yn f23139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final d1 f23140f;

    public qo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull d1 d1Var) {
        super(ulVar, map, d1Var);
        this.f23139e = new yn();
        this.f23140f = d1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j9, long j10) {
        d();
    }

    @Override // com.kwai.network.a.so
    public boolean a() {
        gc.a("ADBrowserLogger", "触发器将要执行了execute 触发器类型：ADHeartBeatTrigger 触发器key: " + e());
        d1 d1Var = this.f23140f;
        int i7 = d1Var.f21898c;
        if (i7 <= 0) {
            return false;
        }
        long j = d1Var.f21897b;
        if (j <= 0) {
            return false;
        }
        this.f23139e.a(j, i7, new F0.r(this, 26));
        return true;
    }

    @Override // com.kwai.network.a.so
    public void b() {
        c();
        this.f23139e.a();
    }
}
