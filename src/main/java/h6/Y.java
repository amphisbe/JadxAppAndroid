package h6;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Comparator;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes3.dex */
public class Y extends T {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient W f32689e;

    public Y(q0 q0Var, int i7) {
        super(q0Var, i7);
        int i9 = W.f32686c;
        this.f32689e = r0.j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object objQ;
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i7 = objectInputStream.readInt();
        if (i7 < 0) {
            throw new InvalidObjectException(AbstractC4653o.a(29, i7, "Invalid key count "));
        }
        B8.d dVarA = Q.a();
        int i9 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            Object object = objectInputStream.readObject();
            int i11 = objectInputStream.readInt();
            if (i11 <= 0) {
                throw new InvalidObjectException(AbstractC4653o.a(31, i11, "Invalid value count "));
            }
            U u10 = comparator == null ? new U() : new Z(comparator);
            for (int i12 = 0; i12 < i11; i12++) {
                Object object2 = objectInputStream.readObject();
                object2.getClass();
                u10.a(object2);
            }
            W wF = u10.f();
            if (wF.size() != i11) {
                String strValueOf = String.valueOf(object);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 40);
                sb2.append("Duplicate key-value pairs exist for key ");
                sb2.append(strValueOf);
                throw new InvalidObjectException(sb2.toString());
            }
            dVarA.k(object, wF);
            i9 += i11;
        }
        try {
            q0 q0VarC = dVarA.c();
            Z6.a aVar = S.f32682a;
            aVar.getClass();
            try {
                ((Field) aVar.f8862b).set(this, q0VarC);
                Z6.a aVar2 = S.f32683b;
                aVar2.getClass();
                try {
                    ((Field) aVar2.f8862b).set(this, Integer.valueOf(i9));
                    Z6.a aVar3 = X.f32688a;
                    if (comparator == null) {
                        int i13 = W.f32686c;
                        objQ = r0.j;
                    } else {
                        objQ = AbstractC3605b0.q(comparator);
                    }
                    aVar3.getClass();
                    try {
                        ((Field) aVar3.f8862b).set(this, objQ);
                    } catch (IllegalAccessException e2) {
                        throw new AssertionError(e2);
                    }
                } catch (IllegalAccessException e10) {
                    throw new AssertionError(e10);
                }
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        } catch (IllegalArgumentException e12) {
            throw ((InvalidObjectException) new InvalidObjectException(e12.getMessage()).initCause(e12));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        W w9 = this.f32689e;
        objectOutputStream.writeObject(w9 instanceof AbstractC3605b0 ? ((AbstractC3605b0) w9).f32695d : null);
        AbstractC3622t.r(this, objectOutputStream);
    }
}
