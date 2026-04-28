package com.kwai.network.a;

import com.kwai.network.a.C3137d;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, String> f23281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0 f23282b;

    public t1() {
        a();
    }

    public t1 a() {
        this.f23281a = null;
        this.f23282b = null;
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
                this.f23281a = C3135b.a(c3134a, this.f23281a, bVar, 9, 9, null, 10, 18);
            } else if (iJ == 18) {
                if (this.f23282b == null) {
                    this.f23282b = new z0();
                }
                c3134a.a(this.f23282b);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
