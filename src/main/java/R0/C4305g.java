package r0;

import android.text.InputFilter;
import android.widget.TextView;
import p0.C4179h;

/* JADX INFO: renamed from: r0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4305g extends android.support.v4.media.session.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4304f f36592c;

    public C4305g(TextView textView) {
        this.f36592c = new C4304f(textView);
    }

    @Override // android.support.v4.media.session.a
    public final boolean E() {
        return this.f36592c.f36591e;
    }

    @Override // android.support.v4.media.session.a
    public final void N(boolean z3) {
        if (C4179h.j != null) {
            this.f36592c.N(z3);
        }
    }

    @Override // android.support.v4.media.session.a
    public final void O(boolean z3) {
        boolean z7 = C4179h.j != null;
        C4304f c4304f = this.f36592c;
        if (z7) {
            c4304f.O(z3);
        } else {
            c4304f.f36591e = z3;
        }
    }

    @Override // android.support.v4.media.session.a
    public final InputFilter[] w(InputFilter[] inputFilterArr) {
        return !(C4179h.j != null) ? inputFilterArr : this.f36592c.w(inputFilterArr);
    }
}
