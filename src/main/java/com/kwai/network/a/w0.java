package com.kwai.network.a;

import com.kwai.network.a.C3137d;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, String> f23544c;

    public w0() {
        a();
    }

    public w0 a() {
        this.f23542a = "";
        this.f23543b = "";
        this.f23544c = null;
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
                this.f23542a = c3134a.i();
            } else if (iJ == 18) {
                this.f23543b = c3134a.i();
            } else if (iJ == 26) {
                this.f23544c = C3135b.a(c3134a, this.f23544c, bVar, 9, 9, null, 10, 18);
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
