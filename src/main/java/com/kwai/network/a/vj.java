package com.kwai.network.a;

import android.graphics.Bitmap;
import com.kwai.network.a.wj;

/* JADX INFO: loaded from: classes3.dex */
public class vj implements ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wj f23509a;

    public vj(wj wjVar) {
        this.f23509a = wjVar;
    }

    @Override // com.kwai.network.a.al.a
    public void a(Bitmap bitmap) {
        if (bitmap != null) {
            nj njVar = new nj();
            njVar.f22859a = bitmap.getWidth();
            njVar.f22860b = bitmap.getHeight();
            wj wjVar = this.f23509a;
            wjVar.a(((wj.a) wjVar.f23119c.f23125a).f23654m, wjVar.f23647i, wjVar.f23118b, njVar);
        }
    }
}
