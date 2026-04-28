package H0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class t implements InterfaceC0484e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0482c f3675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0482c f3676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0482c f3677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0482c f3678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f3679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f3680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3681h;

    public t() {
        ByteBuffer byteBuffer = InterfaceC0484e.f3604a;
        this.f3679f = byteBuffer;
        this.f3680g = byteBuffer;
        C0482c c0482c = C0482c.f3599e;
        this.f3677d = c0482c;
        this.f3678e = c0482c;
        this.f3675b = c0482c;
        this.f3676c = c0482c;
    }

    @Override // H0.InterfaceC0484e
    public final C0482c a(C0482c c0482c) {
        this.f3677d = c0482c;
        this.f3678e = b(c0482c);
        return isActive() ? this.f3678e : C0482c.f3599e;
    }

    public abstract C0482c b(C0482c c0482c);

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }

    public final ByteBuffer f(int i7) {
        if (this.f3679f.capacity() < i7) {
            this.f3679f = ByteBuffer.allocateDirect(i7).order(ByteOrder.nativeOrder());
        } else {
            this.f3679f.clear();
        }
        ByteBuffer byteBuffer = this.f3679f;
        this.f3680g = byteBuffer;
        return byteBuffer;
    }

    @Override // H0.InterfaceC0484e
    public final void flush() {
        this.f3680g = InterfaceC0484e.f3604a;
        this.f3681h = false;
        this.f3675b = this.f3677d;
        this.f3676c = this.f3678e;
        c();
    }

    @Override // H0.InterfaceC0484e
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.f3680g;
        this.f3680g = InterfaceC0484e.f3604a;
        return byteBuffer;
    }

    @Override // H0.InterfaceC0484e
    public boolean isActive() {
        return this.f3678e != C0482c.f3599e;
    }

    @Override // H0.InterfaceC0484e
    public boolean isEnded() {
        return this.f3681h && this.f3680g == InterfaceC0484e.f3604a;
    }

    @Override // H0.InterfaceC0484e
    public final void queueEndOfStream() {
        this.f3681h = true;
        d();
    }

    @Override // H0.InterfaceC0484e
    public final void reset() {
        flush();
        this.f3679f = InterfaceC0484e.f3604a;
        C0482c c0482c = C0482c.f3599e;
        this.f3677d = c0482c;
        this.f3678e = c0482c;
        this.f3675b = c0482c;
        this.f3676c = c0482c;
        e();
    }
}
