package N6;

import android.content.Context;
import p6.C4213b;
import p6.C4217f;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements O6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5949c;

    public /* synthetic */ b(int i7, Object obj, Object obj2) {
        this.f5947a = i7;
        this.f5948b = obj;
        this.f5949c = obj2;
    }

    @Override // O6.b
    public final Object get() {
        switch (this.f5947a) {
            case 0:
                return new h((Context) this.f5948b, (String) this.f5949c);
            case 1:
                k6.g gVar = (k6.g) this.f5949c;
                String strD = gVar.d();
                return new T6.a((Context) this.f5948b, strD);
            default:
                C4217f c4217f = (C4217f) this.f5948b;
                c4217f.getClass();
                C4213b c4213b = (C4213b) this.f5949c;
                return c4213b.f36049f.a(new Ba.d(c4213b, c4217f));
        }
    }

    public /* synthetic */ b(k6.g gVar, Context context) {
        this.f5947a = 1;
        this.f5949c = gVar;
        this.f5948b = context;
    }
}
