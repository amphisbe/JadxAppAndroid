package com.kwai.network.a;

import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class pl extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kj f23045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hj f23046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ bl f23047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ el f23048d;

    public pl(ql qlVar, kj kjVar, hj hjVar, bl blVar, el elVar) {
        this.f23045a = kjVar;
        this.f23046b = hjVar;
        this.f23047c = blVar;
        this.f23048d = elVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        ej ejVar = this.f23045a.f22537a;
        hj hjVar = this.f23046b;
        bl blVar = this.f23047c;
        el elVar = this.f23048d;
        if (ejVar.f22027a == null || elVar == null) {
            return;
        }
        u8.c(blVar, "key =  " + hjVar.f22310a + " invalid action =  onClick");
        elVar.a(0, hjVar, ejVar.f22027a);
    }
}
