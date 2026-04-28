package m0;

import androidx.datastore.preferences.protobuf.AbstractC0741s;
import androidx.datastore.preferences.protobuf.AbstractC0743u;
import androidx.datastore.preferences.protobuf.C0730g;
import androidx.datastore.preferences.protobuf.C0735l;
import androidx.datastore.preferences.protobuf.C0742t;
import androidx.datastore.preferences.protobuf.C0748z;
import androidx.datastore.preferences.protobuf.L;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.Z;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.g0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC0743u {
    private static final e DEFAULT_INSTANCE;
    private static volatile V PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private L preferences_ = L.f9749b;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        AbstractC0743u.h(e.class, eVar);
    }

    public static L i(e eVar) {
        L l9 = eVar.preferences_;
        if (!l9.f9750a) {
            eVar.preferences_ = l9.b();
        }
        return eVar.preferences_;
    }

    public static C3904c k() {
        return (C3904c) ((AbstractC0741s) DEFAULT_INSTANCE.d(5));
    }

    public static e l(FileInputStream fileInputStream) throws C0748z {
        e eVar = DEFAULT_INSTANCE;
        C0730g c0730g = new C0730g(fileInputStream);
        C0735l c0735lA = C0735l.a();
        AbstractC0743u abstractC0743u = (AbstractC0743u) eVar.d(4);
        try {
            X x3 = X.f9774c;
            x3.getClass();
            a0 a0VarA = x3.a(abstractC0743u.getClass());
            E5.h hVar = c0730g.f9807b;
            if (hVar == null) {
                hVar = new E5.h(c0730g);
            }
            a0VarA.c(abstractC0743u, hVar, c0735lA);
            a0VarA.makeImmutable(abstractC0743u);
            if (abstractC0743u.g()) {
                return (e) abstractC0743u;
            }
            throw new C0748z(new g0().getMessage());
        } catch (IOException e2) {
            if (e2.getCause() instanceof C0748z) {
                throw ((C0748z) e2.getCause());
            }
            throw new C0748z(e2.getMessage());
        } catch (RuntimeException e10) {
            if (e10.getCause() instanceof C0748z) {
                throw ((C0748z) e10.getCause());
            }
            throw e10;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0743u
    public final Object d(int i7) {
        switch (AbstractC4428f.d(i7)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new Z(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC3905d.f34448a});
            case 3:
                return new e();
            case 4:
                return new C3904c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                V c0742t = PARSER;
                if (c0742t == null) {
                    synchronized (e.class) {
                        try {
                            c0742t = PARSER;
                            if (c0742t == null) {
                                c0742t = new C0742t();
                                PARSER = c0742t;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return c0742t;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map j() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
