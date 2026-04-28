package ob;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ob.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4163s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC4151i f35653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W9.q f35654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f35655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f35656e;

    public C4163s(Object obj, InterfaceC4151i interfaceC4151i, W9.q qVar, Object obj2, Throwable th) {
        this.f35652a = obj;
        this.f35653b = interfaceC4151i;
        this.f35654c = qVar;
        this.f35655d = obj2;
        this.f35656e = th;
    }

    public static C4163s a(C4163s c4163s, InterfaceC4151i interfaceC4151i, CancellationException cancellationException, int i7) {
        Object obj = c4163s.f35652a;
        if ((i7 & 2) != 0) {
            interfaceC4151i = c4163s.f35653b;
        }
        InterfaceC4151i interfaceC4151i2 = interfaceC4151i;
        W9.q qVar = c4163s.f35654c;
        Object obj2 = c4163s.f35655d;
        Throwable th = cancellationException;
        if ((i7 & 16) != 0) {
            th = c4163s.f35656e;
        }
        c4163s.getClass();
        return new C4163s(obj, interfaceC4151i2, qVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4163s)) {
            return false;
        }
        C4163s c4163s = (C4163s) obj;
        return Intrinsics.areEqual(this.f35652a, c4163s.f35652a) && Intrinsics.areEqual(this.f35653b, c4163s.f35653b) && Intrinsics.areEqual(this.f35654c, c4163s.f35654c) && Intrinsics.areEqual(this.f35655d, c4163s.f35655d) && Intrinsics.areEqual(this.f35656e, c4163s.f35656e);
    }

    public final int hashCode() {
        Object obj = this.f35652a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC4151i interfaceC4151i = this.f35653b;
        int iHashCode2 = (iHashCode + (interfaceC4151i == null ? 0 : interfaceC4151i.hashCode())) * 31;
        W9.q qVar = this.f35654c;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        Object obj2 = this.f35655d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f35656e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f35652a + ", cancelHandler=" + this.f35653b + ", onCancellation=" + this.f35654c + ", idempotentResume=" + this.f35655d + ", cancelCause=" + this.f35656e + ')';
    }

    public /* synthetic */ C4163s(Object obj, InterfaceC4151i interfaceC4151i, W9.q qVar, CancellationException cancellationException, int i7) {
        this(obj, (i7 & 2) != 0 ? null : interfaceC4151i, (i7 & 4) != 0 ? null : qVar, (Object) null, (i7 & 16) != 0 ? null : cancellationException);
    }
}
