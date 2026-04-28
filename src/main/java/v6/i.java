package v6;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f38229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f38230b;

    public i(s sVar, B6.e eVar) {
        this.f38229a = sVar;
        this.f38230b = new h(eVar);
    }

    public final void a(String str) {
        h hVar = this.f38230b;
        synchronized (hVar) {
            if (!Objects.equals(hVar.f38227b, str)) {
                h.a(hVar.f38226a, str, hVar.f38228c);
                hVar.f38227b = str;
            }
        }
    }
}
