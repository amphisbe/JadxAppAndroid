package androidx.fragment.app;

import f.AbstractC3412c;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.fragment.app.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0787z extends AbstractC3412c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f10185a;

    public C0787z(AtomicReference atomicReference) {
        this.f10185a = atomicReference;
    }

    @Override // f.AbstractC3412c
    public final void a(Object obj) {
        AbstractC3412c abstractC3412c = (AbstractC3412c) this.f10185a.get();
        if (abstractC3412c == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        abstractC3412c.a(obj);
    }
}
