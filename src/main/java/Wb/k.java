package Wb;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends Sb.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f8186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8188g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, q qVar, int i7, int i9) {
        super(str, true);
        this.f8186e = qVar;
        this.f8187f = i7;
        this.f8188g = i9;
    }

    @Override // Sb.a
    public final long a() {
        int i7 = this.f8187f;
        int i9 = this.f8188g;
        q qVar = this.f8186e;
        qVar.getClass();
        try {
            qVar.f8227w.h(i7, i9, true);
            return -1L;
        } catch (IOException e2) {
            qVar.c(e2);
            return -1L;
        }
    }
}
