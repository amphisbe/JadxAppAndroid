package K6;

import I6.g;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements J6.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f4718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f4719g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f4721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f4722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f4723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f4717e = new a(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f4720h = new c();

    /* JADX WARN: Type inference failed for: r0v1, types: [K6.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [K6.b] */
    static {
        final int i7 = 0;
        f4718f = new I6.f() { // from class: K6.b
            @Override // I6.a
            public final void a(Object obj, Object obj2) {
                switch (i7) {
                    case 0:
                        ((g) obj2).f((String) obj);
                        break;
                    default:
                        ((g) obj2).g(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i9 = 1;
        f4719g = new I6.f() { // from class: K6.b
            @Override // I6.a
            public final void a(Object obj, Object obj2) {
                switch (i9) {
                    case 0:
                        ((g) obj2).f((String) obj);
                        break;
                    default:
                        ((g) obj2).g(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public d() {
        HashMap map = new HashMap();
        this.f4721a = map;
        HashMap map2 = new HashMap();
        this.f4722b = map2;
        this.f4723c = f4717e;
        this.f4724d = false;
        map2.put(String.class, f4718f);
        map.remove(String.class);
        map2.put(Boolean.class, f4719g);
        map.remove(Boolean.class);
        map2.put(Date.class, f4720h);
        map.remove(Date.class);
    }

    public final J6.a a(Class cls, I6.d dVar) {
        this.f4721a.put(cls, dVar);
        this.f4722b.remove(cls);
        return this;
    }
}
