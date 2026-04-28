package com.kwai.network.a;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class wn implements el {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final om f23659a;

    public wn(@NonNull om omVar) {
        this.f23659a = omVar;
    }

    @Override // com.kwai.network.a.el
    public void a(int i7, @NonNull hj hjVar, @NonNull jj jjVar) {
        int[] iArr = jjVar.f22451a;
        gc.a("ADBrowserLogger", "ResumeActionService resumeRenderEvent schemes:".concat(iArr == null ? "" : String.valueOf(iArr)));
        if (jjVar.f22451a == null) {
            return;
        }
        Log.i("TextItemNode", "triggerKey = " + jjVar.f22451a);
        x1 x1Var = new x1();
        x1Var.f23663a = jjVar.f22451a;
        this.f23659a.a(x1.class, x1Var);
    }
}
