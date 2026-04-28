package com.kwai.network.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ao implements io {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Map<Integer, ln> f21754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ul f21755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public AnimatorSet f21756c;

    public ao(@NonNull ul ulVar, @NonNull Map<Integer, ln> map) {
        this.f21755b = ulVar;
        this.f21754a = map;
    }

    public void a(List<Animator> list) {
        if (list.size() <= 0) {
            return;
        }
        AnimatorSet animatorSet = this.f21756c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f21756c = animatorSet2;
        animatorSet2.playTogether(list);
        try {
            this.f21756c.start();
        } catch (IllegalStateException e2) {
            gc.a("ADBaseTransition", "playAnimator: ", e2);
        }
    }

    @Override // com.kwai.network.a.io
    public void b() {
        AnimatorSet animatorSet = this.f21756c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
