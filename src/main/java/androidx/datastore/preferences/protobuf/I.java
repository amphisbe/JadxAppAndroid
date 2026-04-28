package androidx.datastore.preferences.protobuf;

import com.unity3d.services.core.fid.Constants;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f9743b = new r(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9744a;

    public I(C0732i c0732i) {
        AbstractC0746x.a(c0732i, "output");
        this.f9744a = c0732i;
        c0732i.f9823c = this;
    }

    public void a(int i7, boolean z3) throws IOException {
        ((C0732i) this.f9744a).T(i7, z3);
    }

    public void b(int i7, C0729f c0729f) {
        ((C0732i) this.f9744a).U(i7, c0729f);
    }

    public void c(int i7, double d9) throws IOException {
        C0732i c0732i = (C0732i) this.f9744a;
        c0732i.getClass();
        c0732i.Y(i7, Double.doubleToRawLongBits(d9));
    }

    public void d(int i7, int i9) throws IOException {
        ((C0732i) this.f9744a).a0(i7, i9);
    }

    public void e(int i7, int i9) {
        ((C0732i) this.f9744a).W(i7, i9);
    }

    public void f(int i7, long j) {
        ((C0732i) this.f9744a).Y(i7, j);
    }

    public void g(int i7, float f5) throws IOException {
        C0732i c0732i = (C0732i) this.f9744a;
        c0732i.getClass();
        c0732i.W(i7, Float.floatToRawIntBits(f5));
    }

    public void h(int i7, Object obj, a0 a0Var) {
        C0732i c0732i = (C0732i) this.f9744a;
        c0732i.e0(i7, 3);
        a0Var.a((AbstractC0724a) obj, c0732i.f9823c);
        c0732i.e0(i7, 4);
    }

    public void i(int i7, int i9) throws IOException {
        ((C0732i) this.f9744a).a0(i7, i9);
    }

    public void j(int i7, long j) {
        ((C0732i) this.f9744a).h0(i7, j);
    }

    public void k(int i7, Object obj, a0 a0Var) throws IOException {
        C0732i c0732i = (C0732i) this.f9744a;
        AbstractC0724a abstractC0724a = (AbstractC0724a) obj;
        c0732i.e0(i7, 2);
        c0732i.g0(abstractC0724a.b(a0Var));
        a0Var.a(abstractC0724a, c0732i.f9823c);
    }

    public void l(int i7, int i9) throws IOException {
        ((C0732i) this.f9744a).W(i7, i9);
    }

    public void m(int i7, long j) throws IOException {
        ((C0732i) this.f9744a).Y(i7, j);
    }

    public void n(int i7, int i9) throws IOException {
        ((C0732i) this.f9744a).f0(i7, (i9 >> 31) ^ (i9 << 1));
    }

    public void o(int i7, long j) throws IOException {
        ((C0732i) this.f9744a).h0(i7, (j >> 63) ^ (j << 1));
    }

    public void p(int i7, int i9) throws IOException {
        ((C0732i) this.f9744a).f0(i7, i9);
    }

    public void q(int i7, long j) throws IOException {
        ((C0732i) this.f9744a).h0(i7, j);
    }

    public I() {
        O o9;
        try {
            o9 = (O) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
        } catch (Exception unused) {
            o9 = f9743b;
        }
        O[] oArr = {r.f9853b, o9};
        H h9 = new H();
        h9.f9742a = oArr;
        Charset charset = AbstractC0746x.f9860a;
        this.f9744a = h9;
    }
}
