package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0746x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f9860a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f9861b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f9861b = bArr;
        ByteBuffer.wrap(bArr);
        if (0 + 0 <= Integer.MAX_VALUE) {
            return;
        }
        try {
            throw C0748z.f();
        } catch (C0748z e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static AbstractC0743u c(Object obj, Object obj2) {
        AbstractC0743u abstractC0743u = (AbstractC0743u) ((AbstractC0724a) obj);
        AbstractC0741s abstractC0741s = (AbstractC0741s) abstractC0743u.d(5);
        abstractC0741s.c();
        AbstractC0741s.d(abstractC0741s.f9857b, abstractC0743u);
        AbstractC0724a abstractC0724a = (AbstractC0724a) obj2;
        if (!abstractC0741s.f9856a.getClass().isInstance(abstractC0724a)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        abstractC0741s.c();
        AbstractC0741s.d(abstractC0741s.f9857b, (AbstractC0743u) abstractC0724a);
        return abstractC0741s.b();
    }
}
