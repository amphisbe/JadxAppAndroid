package com.kwai.network.a;

import com.kwai.network.a.C3137d;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class z1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, String> f23862a;

    public z1() {
        a();
    }

    public z1 a() {
        this.f23862a = null;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        C3137d.b bVar = C3137d.f21895a;
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                c3134a.i();
            } else if (iJ == 18) {
                this.f23862a = C3135b.a(c3134a, this.f23862a, bVar, 9, 9, null, 10, 18);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
