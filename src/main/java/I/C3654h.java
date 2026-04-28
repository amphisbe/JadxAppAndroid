package i;

import androidx.appcompat.app.AppCompatActivity;
import d.AbstractActivityC3295p;
import e.InterfaceC3344b;

/* JADX INFO: renamed from: i.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3654h implements InterfaceC3344b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f33051a;

    public C3654h(AppCompatActivity appCompatActivity) {
        this.f33051a = appCompatActivity;
    }

    @Override // e.InterfaceC3344b
    public final void a(AbstractActivityC3295p abstractActivityC3295p) {
        AppCompatActivity appCompatActivity = this.f33051a;
        AbstractC3658l delegate = appCompatActivity.getDelegate();
        delegate.a();
        appCompatActivity.getSavedStateRegistry().a("androidx:appcompat");
        delegate.d();
    }
}
