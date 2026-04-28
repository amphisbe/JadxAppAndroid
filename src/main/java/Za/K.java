package Za;

import ba.InterfaceC0999d;
import gb.AbstractC3537a;
import gb.AbstractC3540d;
import gb.C3539c;
import gb.C3547k;
import gb.C3553q;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final class K extends AbstractC3540d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J f8938b = new J(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K f8939c = new K(K9.w.f4882a);

    public K(List list) {
        C3547k arrayMap = C3547k.f32432a;
        Intrinsics.checkNotNull(arrayMap, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        Intrinsics.checkNotNullParameter(arrayMap, "arrayMap");
        this.f32414a = arrayMap;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0672k value = (C0672k) it.next();
            value.getClass();
            InterfaceC0999d tClass = Reflection.getOrCreateKotlinClass(C0672k.class);
            Intrinsics.checkNotNullParameter(tClass, "tClass");
            Intrinsics.checkNotNullParameter(value, "value");
            String keyQualifiedName = tClass.getQualifiedName();
            Intrinsics.checkNotNull(keyQualifiedName);
            Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
            Intrinsics.checkNotNullParameter(value, "value");
            int iS = f8938b.s(keyQualifiedName);
            int iB = this.f32414a.b();
            if (iB != 0) {
                if (iB == 1) {
                    AbstractC3537a abstractC3537a = this.f32414a;
                    Intrinsics.checkNotNull(abstractC3537a, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                    C3553q c3553q = (C3553q) abstractC3537a;
                    int i7 = c3553q.f32445b;
                    if (i7 == iS) {
                        this.f32414a = new C3553q(iS, value);
                    } else {
                        C3539c c3539c = new C3539c();
                        c3539c.f32412a = new Object[20];
                        c3539c.f32413b = 0;
                        this.f32414a = c3539c;
                        c3539c.g(i7, c3553q.f32444a);
                    }
                }
                this.f32414a.g(iS, value);
            } else {
                this.f32414a = new C3553q(iS, value);
            }
        }
    }
}
