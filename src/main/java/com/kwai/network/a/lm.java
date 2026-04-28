package com.kwai.network.a;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class lm extends xl<a2> {
    public lm(@NonNull ul ulVar, @NonNull a2 a2Var) {
        super(ulVar, a2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.wl
    public boolean a() {
        kn knVar = this.f23713a.f23423g;
        if (!kn.b(((a2) this.f23714b).f21709a)) {
            gc.c("ADBrowserLogger", "ADVariableChangeActionADVariableChangeActionModel 中的变量不合法 mADActionModel：" + u8.a((AbstractC3138e) this.f23714b));
            return false;
        }
        h2 h2Var = ((a2) this.f23714b).f21709a;
        knVar.getClass();
        if (!kn.b(h2Var)) {
            return true;
        }
        knVar.a(h2Var);
        return true;
    }
}
