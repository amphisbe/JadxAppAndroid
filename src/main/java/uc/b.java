package uc;

import B.L;
import Pb.X;
import java.lang.reflect.Type;
import pa.C4227c;
import wc.d;

/* JADX INFO: loaded from: classes4.dex */
public class b<T> extends L {
    public static a D0(Type type) {
        Type typeC = d.c(type);
        if (typeC == null) {
            typeC = type;
        }
        b bVar = new b(new Type[]{typeC});
        return typeC == type ? bVar : new C4227c(bVar, 6);
    }

    @Override // uc.a
    public final Object D(X x3) {
        return d.a(x3, ((Type[]) this.f369a)[0]);
    }
}
