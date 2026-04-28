package R0;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f6786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f6787b;

    public A(C c5, C c8) {
        this.f6786a = c5;
        this.f6787b = c8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || A.class != obj.getClass()) {
            return false;
        }
        A a3 = (A) obj;
        return this.f6786a.equals(a3.f6786a) && this.f6787b.equals(a3.f6787b);
    }

    public final int hashCode() {
        return this.f6787b.hashCode() + (this.f6786a.hashCode() * 31);
    }

    public final String toString() {
        String string;
        C c5 = this.f6786a;
        String strValueOf = String.valueOf(c5);
        C c8 = this.f6787b;
        if (c5.equals(c8)) {
            string = "";
        } else {
            String strValueOf2 = String.valueOf(c8);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 2);
            sb2.append(", ");
            sb2.append(strValueOf2);
            string = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder(AbstractC3879d.g(strValueOf.length() + 2, string));
        sb3.append("[");
        sb3.append(strValueOf);
        sb3.append(string);
        sb3.append("]");
        return sb3.toString();
    }
}
