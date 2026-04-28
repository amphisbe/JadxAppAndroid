package rc;

import Pb.O;
import Pb.X;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f37162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37163b;

    public a(X x3) {
        super(x3.f6530c);
        this.f37162a = x3.f6529b;
        this.f37163b = x3.f6531d;
        x3.f6528a.getClass();
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return String.valueOf(this.f37163b);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Z1.a.x(a.class, sb2, ": ");
        sb2.append(this.f37162a);
        sb2.append(" ");
        sb2.append(this.f37163b);
        sb2.append(" ");
        sb2.append(getMessage());
        return sb2.toString();
    }
}
