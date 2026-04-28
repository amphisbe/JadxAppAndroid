package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class yl extends xl<m0> {
    public yl(@NonNull ul ulVar, @NonNull m0 m0Var) {
        super(ulVar, m0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void d() {
        qn qnVar = qn.f23137b;
        String str = ((m0) this.f23714b).f22673a;
        qnVar.a();
    }

    @Override // com.kwai.network.a.wl
    public void b() {
        tn.f23349a.submit(new H4.a(19));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.wl
    public boolean a() {
        if (TextUtils.isEmpty(((m0) this.f23714b).f22673a)) {
            return false;
        }
        tn.f23349a.submit(new B(this, 6));
        return true;
    }
}
