package com.kwai.network.a;

import android.animation.Animator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ei implements ti, zh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final gj f22024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final sj f22025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final el f22026c;

    public ei(@Nullable gj gjVar, @NonNull sj sjVar, @Nullable el elVar) {
        this.f22025b = sjVar;
        this.f22024a = gjVar;
        this.f22026c = elVar;
    }

    @Override // com.kwai.network.a.ti
    public void a(int i7) {
        gj gjVar;
        jj jjVar;
        if (this.f22026c == null || (gjVar = this.f22024a) == null) {
            return;
        }
        switch (i7) {
            case 8:
                jjVar = gjVar.f22210a;
                break;
            case 9:
                jjVar = gjVar.f22211b;
                break;
            case 10:
                jjVar = gjVar.f22212c;
                break;
            case 11:
                jjVar = gjVar.f22213d;
                break;
            default:
                u8.b(u8.a(this.f22025b), "LottieHandlerImpl 无法识别的type类型 " + i7);
                return;
        }
        a(i7, jjVar);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        a(9);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        a(8);
    }

    public final void a(int i7, @Nullable jj jjVar) {
        el elVar = this.f22026c;
        if (elVar == null || jjVar == null) {
            return;
        }
        elVar.a(i7, this.f22025b.f23119c.f23131g, jjVar);
    }
}
