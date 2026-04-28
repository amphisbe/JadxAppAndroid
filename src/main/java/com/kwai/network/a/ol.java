package com.kwai.network.a;

import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class ol extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kj f22951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hj f22952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ bl f22953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ el f22954d;

    public ol(ql qlVar, kj kjVar, hj hjVar, bl blVar, el elVar) {
        this.f22951a = kjVar;
        this.f22952b = hjVar;
        this.f22953c = blVar;
        this.f22954d = elVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        ej ejVar = this.f22951a.f22537a;
        hj hjVar = this.f22952b;
        bl blVar = this.f22953c;
        el elVar = this.f22954d;
        if (ejVar.f22027a == null || elVar == null) {
            return;
        }
        u8.c(blVar, "key =  " + hjVar.f22310a + " invalid action =  onClick");
        elVar.a(0, hjVar, ejVar.f22027a);
    }
}
