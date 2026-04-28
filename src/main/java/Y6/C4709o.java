package y6;

import com.bytedance.vodsetting.Module;

/* JADX INFO: renamed from: y6.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4709o implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4709o f39711a = new C4709o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39712b = I6.c.a("name");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39713c = I6.c.a(Module.ResponseKey.Code);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f39714d = I6.c.a("address");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        V v10 = (V) ((z0) obj);
        eVar.a(f39712b, v10.f39544a);
        eVar.a(f39713c, v10.f39545b);
        eVar.d(f39714d, v10.f39546c);
    }
}
