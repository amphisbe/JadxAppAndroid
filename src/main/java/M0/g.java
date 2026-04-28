package m0;

import androidx.datastore.preferences.protobuf.AbstractC0725b;
import androidx.datastore.preferences.protobuf.AbstractC0741s;
import androidx.datastore.preferences.protobuf.AbstractC0743u;
import androidx.datastore.preferences.protobuf.AbstractC0746x;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.C0729f;
import androidx.datastore.preferences.protobuf.C0742t;
import androidx.datastore.preferences.protobuf.InterfaceC0745w;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.W;
import androidx.datastore.preferences.protobuf.Y;
import androidx.datastore.preferences.protobuf.Z;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0743u {
    private static final g DEFAULT_INSTANCE;
    private static volatile V PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC0745w strings_ = Y.f9777d;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        AbstractC0743u.h(g.class, gVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void i(g gVar, Iterable iterable) {
        InterfaceC0745w interfaceC0745w = gVar.strings_;
        if (!((AbstractC0725b) interfaceC0745w).f9784a) {
            int size = interfaceC0745w.size();
            gVar.strings_ = interfaceC0745w.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        }
        List list = gVar.strings_;
        Charset charset = AbstractC0746x.f9860a;
        iterable.getClass();
        if (iterable instanceof C) {
            List underlyingElements = ((C) iterable).getUnderlyingElements();
            C c5 = (C) list;
            int size2 = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (c5.size() - size2) + " is null.";
                    for (int size3 = c5.size() - 1; size3 >= size2; size3--) {
                        c5.remove(size3);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof C0729f) {
                    c5.e((C0729f) obj);
                } else {
                    c5.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof W) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size4 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size4) + " is null.";
                for (int size5 = list.size() - 1; size5 >= size4; size5--) {
                    list.remove(size5);
                }
                throw new NullPointerException(str2);
            }
            list.add(obj2);
        }
    }

    public static g j() {
        return DEFAULT_INSTANCE;
    }

    public static f l() {
        return (f) ((AbstractC0741s) DEFAULT_INSTANCE.d(5));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0743u
    public final Object d(int i7) {
        switch (AbstractC4428f.d(i7)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new Z(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new g();
            case 4:
                return new f(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                V c0742t = PARSER;
                if (c0742t == null) {
                    synchronized (g.class) {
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

    public final InterfaceC0745w k() {
        return this.strings_;
    }
}
