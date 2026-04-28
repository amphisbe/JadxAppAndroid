package h6;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes3.dex */
public class N extends T {
    private static final long serialVersionUID = 0;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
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
            I i12 = M.f32673b;
            AbstractC3622t.d(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i13 = 0;
            int i14 = 0;
            boolean z3 = false;
            while (i13 < i11) {
                Object object2 = objectInputStream.readObject();
                object2.getClass();
                int i15 = i14 + 1;
                if (objArrCopyOf.length < i15) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, E.d(objArrCopyOf.length, i15));
                } else if (z3) {
                    objArrCopyOf = (Object[]) objArrCopyOf.clone();
                } else {
                    objArrCopyOf[i14] = object2;
                    i13++;
                    i14++;
                }
                z3 = false;
                objArrCopyOf[i14] = object2;
                i13++;
                i14++;
            }
            dVarA.k(object, M.l(i14, objArrCopyOf));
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
                } catch (IllegalAccessException e2) {
                    throw new AssertionError(e2);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        } catch (IllegalArgumentException e11) {
            throw ((InvalidObjectException) new InvalidObjectException(e11.getMessage()).initCause(e11));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        AbstractC3622t.r(this, objectOutputStream);
    }
}
