package R1;

/* JADX INFO: loaded from: classes.dex */
public final class t extends b {
    @Override // R1.c
    public final boolean b() {
        if (!super.b() || !Yb.l.W("MULTI_PROCESS")) {
            return false;
        }
        int i7 = Q1.i.f6657a;
        if (u.f6948e.b()) {
            return w.f6954a.getStatics().isMultiProcessEnabled();
        }
        throw u.a();
    }
}
