package Wb;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends Sb.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f8200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ EnumC0635b f8202h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(String str, q qVar, int i7, EnumC0635b enumC0635b, int i9) {
        super(str, true);
        this.f8199e = i9;
        this.f8200f = qVar;
        this.f8201g = i7;
        this.f8202h = enumC0635b;
    }

    @Override // Sb.a
    public final long a() {
        switch (this.f8199e) {
            case 0:
                B b8 = this.f8200f.k;
                EnumC0635b errorCode = this.f8202h;
                b8.getClass();
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                synchronized (this.f8200f) {
                    this.f8200f.f8229y.remove(Integer.valueOf(this.f8201g));
                }
                return -1L;
            default:
                q qVar = this.f8200f;
                try {
                    int i7 = this.f8201g;
                    EnumC0635b statusCode = this.f8202h;
                    qVar.getClass();
                    Intrinsics.checkNotNullParameter(statusCode, "statusCode");
                    qVar.f8227w.i(i7, statusCode);
                    return -1L;
                } catch (IOException e2) {
                    qVar.c(e2);
                    return -1L;
                }
        }
    }
}
