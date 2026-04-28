package com.litao.slider.anim;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThumbValueAnimation f24175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24176c;

    public /* synthetic */ a(ThumbValueAnimation thumbValueAnimation, boolean z3, int i7) {
        this.f24174a = i7;
        this.f24175b = thumbValueAnimation;
        this.f24176c = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24174a) {
            case 0:
                ThumbValueAnimation.show$lambda$1(this.f24175b, this.f24176c);
                break;
            default:
                ThumbValueAnimation.hide$lambda$0(this.f24175b, this.f24176c);
                break;
        }
    }
}
