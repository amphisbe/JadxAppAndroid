package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0738o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9837c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f9838a = new c0(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9839b;

    static {
        new C0738o(0);
    }

    public C0738o() {
    }

    public static void b(C0732i c0732i, y0 y0Var, int i7, Object obj) throws IOException {
        if (y0Var == y0.f9863d) {
            c0732i.e0(i7, 3);
            ((AbstractC0724a) obj).c(c0732i);
            c0732i.e0(i7, 4);
            return;
        }
        c0732i.e0(i7, y0Var.f9867b);
        switch (y0Var.ordinal()) {
            case 0:
                c0732i.Z(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c0732i.X(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c0732i.i0(((Long) obj).longValue());
                break;
            case 3:
                c0732i.i0(((Long) obj).longValue());
                break;
            case 4:
                c0732i.b0(((Integer) obj).intValue());
                break;
            case 5:
                c0732i.Z(((Long) obj).longValue());
                break;
            case 6:
                c0732i.X(((Integer) obj).intValue());
                break;
            case 7:
                c0732i.R(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof C0729f)) {
                    c0732i.d0((String) obj);
                } else {
                    c0732i.V((C0729f) obj);
                }
                break;
            case 9:
                ((AbstractC0724a) obj).c(c0732i);
                break;
            case 10:
                AbstractC0724a abstractC0724a = (AbstractC0724a) obj;
                c0732i.getClass();
                c0732i.g0(abstractC0724a.a());
                abstractC0724a.c(c0732i);
                break;
            case 11:
                if (!(obj instanceof C0729f)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0732i.g0(length);
                    c0732i.S(bArr, 0, length);
                } else {
                    c0732i.V((C0729f) obj);
                }
                break;
            case 12:
                c0732i.g0(((Integer) obj).intValue());
                break;
            case 13:
                c0732i.b0(((Integer) obj).intValue());
                break;
            case 14:
                c0732i.X(((Integer) obj).intValue());
                break;
            case 15:
                c0732i.Z(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c0732i.g0((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c0732i.i0((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.f9839b) {
            return;
        }
        c0 c0Var = this.f9838a;
        if (!c0Var.f9795d) {
            if (c0Var.f9793b.size() > 0) {
                c0Var.d(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = c0Var.e().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!c0Var.f9795d) {
            c0Var.f9794c = c0Var.f9794c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c0Var.f9794c);
            c0Var.f9797f = c0Var.f9797f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c0Var.f9797f);
            c0Var.f9795d = true;
        }
        this.f9839b = true;
    }

    public final Object clone() {
        C0738o c0738o = new C0738o();
        c0 c0Var = this.f9838a;
        if (c0Var.f9793b.size() > 0) {
            Map.Entry entryD = c0Var.d(0);
            if (entryD.getKey() != null) {
                throw new ClassCastException();
            }
            entryD.getValue();
            throw null;
        }
        Iterator it = c0Var.e().iterator();
        if (!it.hasNext()) {
            return c0738o;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0738o) {
            return this.f9838a.equals(((C0738o) obj).f9838a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9838a.hashCode();
    }

    public C0738o(int i7) {
        a();
        a();
    }
}
