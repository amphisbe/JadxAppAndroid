package s;

/* JADX INFO: renamed from: s.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4397i extends AbstractC4395g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C4398j f37193h;

    public C4397i(C4398j c4398j) {
        this.f37193h = c4398j;
    }

    @Override // s.AbstractC4395g
    public final String g() {
        C4396h c4396h = (C4396h) this.f37193h.f37194a.get();
        if (c4396h == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + c4396h.f37189a + "]";
    }
}
