package com.kwai.network.a;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class gm extends xl<p1> {
    public gm(@NonNull ul ulVar, @NonNull p1 p1Var) {
        super(ulVar, p1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.wl
    public boolean a() {
        h2 h2VarA = this.f23713a.f23423g.a(((p1) this.f23714b).f22973d);
        if (!kn.b(h2VarA)) {
            gc.c("ADBrowserLogger", "ADStepActionADStepActionModel不合法 mADActionModel:" + u8.a((AbstractC3138e) this.f23714b));
            return false;
        }
        i2 i2Var = h2VarA.f22231b;
        if (i2Var.f22328a != 2) {
            gc.c("ADBrowserLogger", "ADStepActionADStepActionModel提供了不是INTEGER类型的变量 mADActionModel: " + u8.a((AbstractC3138e) this.f23714b));
            return false;
        }
        long j = i2Var.f22330c;
        T t10 = this.f23714b;
        long j9 = j + ((long) ((p1) t10).f22972c);
        if (j9 >= r4.f22971b && j9 <= r4.f22970a) {
            i2Var.f22330c = j9;
        }
        int[] iArr = ((p1) t10).f22974e;
        if (iArr == null || iArr.length <= 0) {
            return true;
        }
        x1 x1Var = new x1();
        x1Var.f23663a = ((p1) this.f23714b).f22974e;
        this.f23713a.f23419c.a(x1.class, x1Var);
        return true;
    }
}
