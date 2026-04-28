package com.vungle.ads.internal.presenter;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MRAIDPresenter f30875b;

    public /* synthetic */ a(MRAIDPresenter mRAIDPresenter, int i7) {
        this.f30874a = i7;
        this.f30875b = mRAIDPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30874a) {
            case 0:
                MRAIDPresenter.m225processCommand$lambda5(this.f30875b);
                break;
            case 1:
                MRAIDPresenter.m222processCommand$lambda10(this.f30875b);
                break;
            case 2:
                MRAIDPresenter.m223processCommand$lambda11(this.f30875b);
                break;
            default:
                MRAIDPresenter.m221prepare$lambda14(this.f30875b);
                break;
        }
    }
}
