package s;

import c2.C1030b;

/* JADX INFO: renamed from: s.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4396h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f37189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4398j f37190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C4399k f37191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37192d;

    public final void finalize() {
        C4399k c4399k;
        C4398j c4398j = this.f37190b;
        if (c4398j != null) {
            C4397i c4397i = c4398j.f37195b;
            if (!c4397i.isDone()) {
                c4397i.j(new C1030b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f37189a, 2));
            }
        }
        if (this.f37192d || (c4399k = this.f37191c) == null) {
            return;
        }
        c4399k.i(null);
    }
}
