package h6;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class Z extends U {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Comparator f32690d;

    public Z(Comparator comparator) {
        this.f32690d = comparator;
    }

    @Override // h6.U
    public final W f() {
        s0 s0VarP = AbstractC3605b0.p(this.f32690d, this.f32660b, this.f32659a);
        this.f32660b = s0VarP.f32763f.size();
        this.f32661c = true;
        return s0VarP;
    }
}
