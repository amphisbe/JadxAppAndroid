package u1;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: renamed from: u1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4486e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f37739i;

    public C4486e(int i7, int i9) {
        this.f37731a = Color.red(i7);
        this.f37732b = Color.green(i7);
        this.f37733c = Color.blue(i7);
        this.f37734d = i7;
        this.f37735e = i9;
    }

    public final void a() {
        if (this.f37736f) {
            return;
        }
        int i7 = this.f37734d;
        int iF = E.a.f(4.5f, -1, i7);
        int iF2 = E.a.f(3.0f, -1, i7);
        if (iF != -1 && iF2 != -1) {
            this.f37738h = E.a.i(-1, iF);
            this.f37737g = E.a.i(-1, iF2);
            this.f37736f = true;
            return;
        }
        int iF3 = E.a.f(4.5f, -16777216, i7);
        int iF4 = E.a.f(3.0f, -16777216, i7);
        if (iF3 == -1 || iF4 == -1) {
            this.f37738h = iF != -1 ? E.a.i(-1, iF) : E.a.i(-16777216, iF3);
            this.f37737g = iF2 != -1 ? E.a.i(-1, iF2) : E.a.i(-16777216, iF4);
            this.f37736f = true;
        } else {
            this.f37738h = E.a.i(-16777216, iF3);
            this.f37737g = E.a.i(-16777216, iF4);
            this.f37736f = true;
        }
    }

    public final float[] b() {
        if (this.f37739i == null) {
            this.f37739i = new float[3];
        }
        E.a.a(this.f37731a, this.f37732b, this.f37733c, this.f37739i);
        return this.f37739i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4486e.class != obj.getClass()) {
            return false;
        }
        C4486e c4486e = (C4486e) obj;
        return this.f37735e == c4486e.f37735e && this.f37734d == c4486e.f37734d;
    }

    public final int hashCode() {
        return (this.f37734d * 31) + this.f37735e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(C4486e.class.getSimpleName());
        sb2.append(" [RGB: #");
        sb2.append(Integer.toHexString(this.f37734d));
        sb2.append("] [HSL: ");
        sb2.append(Arrays.toString(b()));
        sb2.append("] [Population: ");
        sb2.append(this.f37735e);
        sb2.append("] [Title Text: #");
        a();
        sb2.append(Integer.toHexString(this.f37737g));
        sb2.append("] [Body Text: #");
        a();
        sb2.append(Integer.toHexString(this.f37738h));
        sb2.append(']');
        return sb2.toString();
    }
}
