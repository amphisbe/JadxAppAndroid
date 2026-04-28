package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ag extends vf {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final bd f21745w;

    public ag(pc pcVar, yf yfVar) {
        super(pcVar, yfVar);
        bd bdVar = new bd(pcVar, this, new rf("__container", yfVar.g()));
        this.f21745w = bdVar;
        bdVar.a(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.kwai.network.a.vf, com.kwai.network.a.cd
    public void a(RectF rectF, Matrix matrix) {
        this.f23490m.set(matrix);
        this.f23490m.preConcat(this.f23498u.a());
        this.f21745w.a(rectF, this.f23490m);
    }

    @Override // com.kwai.network.a.vf
    public void b(@NonNull Canvas canvas, Matrix matrix, int i7) {
        this.f21745w.a(canvas, matrix, i7);
    }

    @Override // com.kwai.network.a.vf
    public void b(me meVar, int i7, List<me> list, me meVar2) {
        this.f21745w.a(meVar, i7, list, meVar2);
    }
}
