package gb;

import a5.AbstractC0702b;
import va.C4538e;

/* JADX INFO: renamed from: gb.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3550n implements InterfaceC3541e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32440b;

    public /* synthetic */ AbstractC3550n(String str, int i7) {
        this.f32439a = i7;
        this.f32440b = str;
    }

    @Override // gb.InterfaceC3541e
    public final String b(C4538e c4538e) {
        switch (this.f32439a) {
        }
        return AbstractC0702b.v(this, c4538e);
    }

    @Override // gb.InterfaceC3541e
    public final String getDescription() {
        switch (this.f32439a) {
        }
        return this.f32440b;
    }
}
