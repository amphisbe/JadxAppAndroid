package Pb;

import a5.AbstractC0702b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Pb.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0604l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0604l f6601c = new C0604l(K9.t.g1(new ArrayList()), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f6602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0702b f6603b;

    public C0604l(Set pins, AbstractC0702b abstractC0702b) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        this.f6602a = pins;
        this.f6603b = abstractC0702b;
    }

    public final void a(String hostname, W9.a cleanedPeerCertificatesFn) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Iterator it = this.f6602a.iterator();
        if (it.hasNext()) {
            throw com.mbridge.msdk.video.bt.component.e.e(it);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0604l) {
            C0604l c0604l = (C0604l) obj;
            if (Intrinsics.areEqual(c0604l.f6602a, this.f6602a) && Intrinsics.areEqual(c0604l.f6603b, this.f6603b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f6602a.hashCode() + 1517) * 41;
        AbstractC0702b abstractC0702b = this.f6603b;
        return iHashCode + (abstractC0702b != null ? abstractC0702b.hashCode() : 0);
    }
}
