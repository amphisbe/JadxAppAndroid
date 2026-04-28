package Fb;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3123b;

    public q(Serializable body, boolean z3) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f3122a = z3;
        this.f3123b = body.toString();
    }

    @Override // Fb.z
    public final String b() {
        return this.f3123b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(q.class), Reflection.getOrCreateKotlinClass(obj.getClass()))) {
            return false;
        }
        q qVar = (q) obj;
        return this.f3122a == qVar.f3122a && Intrinsics.areEqual(this.f3123b, qVar.f3123b);
    }

    public final int hashCode() {
        return this.f3123b.hashCode() + (Boolean.hashCode(this.f3122a) * 31);
    }

    @Override // Fb.z
    public final String toString() {
        boolean z3 = this.f3122a;
        String str = this.f3123b;
        if (!z3) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        Gb.z.a(str, sb2);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
