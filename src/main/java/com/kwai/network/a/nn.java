package com.kwai.network.a;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class nn extends mn {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public xh f22868i;

    public nn(@NonNull ul ulVar, @NonNull m1 m1Var) {
        super(ulVar, m1Var);
    }

    @Override // com.kwai.network.a.ln
    public void a(@NonNull xh xhVar, View view) {
        this.f22868i = xhVar;
        this.f22748c = view;
        this.f22747b.removeAllViews();
    }

    @Override // com.kwai.network.a.ln
    @Nullable
    public View b(int i7) {
        qj<?> qjVar;
        vi viVarA;
        xh xhVar = this.f22868i;
        if (xhVar == null || (qjVar = xhVar.f23706b) == null || (viVarA = u8.a(i7, qjVar)) == null) {
            return null;
        }
        return viVarA.d();
    }

    @Override // com.kwai.network.a.ln
    @Nullable
    public vi c(int i7) {
        qj<?> qjVar;
        xh xhVar = this.f22868i;
        if (xhVar == null || (qjVar = xhVar.f23706b) == null) {
            return null;
        }
        return u8.a(i7, qjVar);
    }

    @Override // com.kwai.network.a.ln
    public void d() {
        this.f22868i = null;
        this.f22748c = null;
        this.f22747b.removeAllViews();
    }

    @Override // com.kwai.network.a.ln
    public int f() {
        qj<?> qjVar;
        if (this.f22868i == null) {
            q();
        }
        xh xhVar = this.f22868i;
        if (xhVar == null || (qjVar = xhVar.f23706b) == null) {
            return 0;
        }
        return u8.a(qjVar.f23118b, qjVar.f23119c.f23125a.f21749c).f22859a;
    }

    @Override // com.kwai.network.a.ln
    @Nullable
    public y2 g() {
        y2 y2Var;
        k1 k1Var = this.f22750e.f22676b;
        if (k1Var == null || (y2Var = k1Var.f22474a) == null) {
            return null;
        }
        return y2Var;
    }

    @Override // com.kwai.network.a.ln
    @Nullable
    public xh j() {
        return this.f22868i;
    }
}
