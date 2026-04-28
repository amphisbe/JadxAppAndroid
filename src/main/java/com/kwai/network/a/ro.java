package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ro extends mo<r1> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zn f23217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r1 f23218f;

    public ro(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull r1 r1Var) {
        super(ulVar, map, r1Var);
        this.f23217e = new zn();
        this.f23218f = r1Var;
    }

    @Override // com.kwai.network.a.so
    public boolean a() {
        gc.a("ADBrowserLogger", "触发器将要执行了execute 触发器类型：ADTimeoutTrigger 触发器key: " + e());
        long j = this.f23218f.f23161b;
        if (j <= 0) {
            return false;
        }
        this.f23217e.f23935a.postDelayed(new B(this, 2), j);
        return true;
    }

    @Override // com.kwai.network.a.so
    public void b() {
        c();
        this.f23217e.f23935a.removeCallbacksAndMessages(null);
    }
}
