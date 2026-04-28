package wc;

import com.google.gson.o;
import com.google.gson.p;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f38664a;

    static {
        p pVar = new p();
        pVar.j = false;
        pVar.b(String.class, d.f38665a);
        Class cls = Integer.TYPE;
        b bVar = d.f38666b;
        pVar.b(cls, bVar);
        pVar.b(Integer.class, bVar);
        Class cls2 = Float.TYPE;
        b bVar2 = d.f38667c;
        pVar.b(cls2, bVar2);
        pVar.b(Float.class, bVar2);
        Class cls3 = Double.TYPE;
        b bVar3 = d.f38668d;
        pVar.b(cls3, bVar3);
        pVar.b(Double.class, bVar3);
        Class cls4 = Long.TYPE;
        b bVar4 = d.f38669e;
        pVar.b(cls4, bVar4);
        pVar.b(Long.class, bVar4);
        f38664a = pVar.a();
    }
}
