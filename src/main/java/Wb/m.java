package Wb;

import dc.C3337h;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends Sb.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f8191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3337h f8193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8194h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, q qVar, int i7, C3337h c3337h, int i9, boolean z3) {
        super(str, true);
        this.f8191e = qVar;
        this.f8192f = i7;
        this.f8193g = c3337h;
        this.f8194h = i9;
    }

    @Override // Sb.a
    public final long a() {
        try {
            B b8 = this.f8191e.k;
            C3337h source = this.f8193g;
            int i7 = this.f8194h;
            b8.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            source.skip(i7);
            this.f8191e.f8227w.i(this.f8192f, EnumC0635b.CANCEL);
            synchronized (this.f8191e) {
                this.f8191e.f8229y.remove(Integer.valueOf(this.f8192f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
