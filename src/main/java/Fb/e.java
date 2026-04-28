package Fb;

import Eb.C0430b;
import Eb.C0431c;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f3088a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f3089b = d.f3085b;

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Yb.l.G(decoder);
        m elementSerializer = m.f3119a;
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new c((List) new C0431c(elementSerializer, 0).deserialize(decoder));
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f3089b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        c value = (c) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Yb.l.H(encoder);
        m element = m.f3119a;
        Intrinsics.checkNotNullParameter(element, "elementSerializer");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(element, "element");
        Cb.g elementDesc = element.getDescriptor();
        Intrinsics.checkNotNullParameter(elementDesc, "elementDesc");
        C0430b c0430b = new C0430b(elementDesc, 1);
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "<this>");
        int size = value.size();
        Db.b bVarC = encoder.C(c0430b, size);
        Intrinsics.checkNotNullParameter(value, "<this>");
        Iterator<E> it = value.iterator();
        for (int i7 = 0; i7 < size; i7++) {
            bVarC.m(c0430b, i7, element, it.next());
        }
        bVarC.c(c0430b);
    }
}
