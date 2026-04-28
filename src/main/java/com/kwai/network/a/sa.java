package com.kwai.network.a;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class sa implements ra {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ra f23247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparator<String> f23248b;

    public sa(ra raVar, Comparator<String> comparator) {
        this.f23247a = raVar;
        this.f23248b = comparator;
    }

    @Override // com.kwai.network.a.ra
    public ga a(String str) {
        return this.f23247a.a(str);
    }

    @Override // com.kwai.network.a.ra
    public ga b(String str) {
        return this.f23247a.b(str);
    }

    @Override // com.kwai.network.a.ra
    public Collection<String> a() {
        return this.f23247a.a();
    }

    @Override // com.kwai.network.a.ra
    public boolean a(String str, ga gaVar) {
        String next;
        synchronized (this.f23247a) {
            try {
                Iterator<String> it = this.f23247a.a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (this.f23248b.compare(str, next) == 0) {
                        break;
                    }
                }
                if (next != null) {
                    this.f23247a.b(next);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f23247a.a(str, gaVar);
    }
}
