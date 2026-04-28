package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ii implements ti {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final wj f22362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final el f22363b;

    public ii(@NonNull wj wjVar, @Nullable el elVar) {
        this.f22362a = wjVar;
        this.f22363b = elVar;
    }

    @Override // com.kwai.network.a.ti
    public void a(int i7) {
        jj jjVar;
        wj wjVar = this.f22362a;
        pj pjVar = wjVar.f23119c.f23128d;
        if (this.f22363b == null || pjVar == null) {
            return;
        }
        if (i7 == 3) {
            jjVar = pjVar.f23040a;
        } else if (i7 == 4) {
            jjVar = pjVar.f23041b;
        } else if (i7 == 5) {
            jjVar = pjVar.f23042c;
        } else if (i7 == 6) {
            jjVar = pjVar.f23043d;
        } else {
            if (i7 != 7) {
                u8.b(u8.a(wjVar), "MediaHandlerImpl 无法识别的type类型 " + i7);
                return;
            }
            jjVar = pjVar.f23044e;
        }
        a(i7, jjVar);
    }

    public final void a(int i7, @Nullable jj jjVar) {
        el elVar = this.f22363b;
        if (elVar == null || jjVar == null) {
            return;
        }
        elVar.a(i7, this.f22362a.f23119c.f23131g, jjVar);
    }
}
