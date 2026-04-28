package androidx.fragment.app;

import androidx.arch.core.util.Function;
import f.InterfaceC3411b;
import g.AbstractC3493a;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class F extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function f9896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC3493a f9898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3411b f9899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fragment f9900e;

    public F(Fragment fragment, Function function, AtomicReference atomicReference, AbstractC3493a abstractC3493a, InterfaceC3411b interfaceC3411b) {
        this.f9900e = fragment;
        this.f9896a = function;
        this.f9897b = atomicReference;
        this.f9898c = abstractC3493a;
        this.f9899d = interfaceC3411b;
    }

    @Override // androidx.fragment.app.H
    public final void a() {
        Fragment fragment = this.f9900e;
        this.f9897b.set(((f.i) this.f9896a.apply(null)).c(fragment.generateActivityResultKey(), fragment, this.f9898c, this.f9899d));
    }
}
