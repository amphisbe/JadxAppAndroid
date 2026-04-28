package Gb;

import Eb.X;
import Fb.AbstractC0478b;
import K9.F;
import K9.K;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class p extends AbstractC0479a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fb.w f3440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Cb.g f3442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3444i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AbstractC0478b json, Fb.w value) {
        super(json);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f3440e = value;
        this.f3441f = null;
        this.f3442g = null;
    }

    @Override // Gb.AbstractC0479a, Db.c
    public final boolean B() {
        return !this.f3444i && super.B();
    }

    @Override // Gb.AbstractC0479a
    public Fb.j G(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (Fb.j) F.y(U(), tag);
    }

    @Override // Gb.AbstractC0479a
    public String R(Cb.g desc, int i7) {
        Object next;
        Intrinsics.checkNotNullParameter(desc, "desc");
        String strE = desc.e(i7);
        if (!this.f3412d.f3110l || U().f3130a.keySet().contains(strE)) {
            return strE;
        }
        AbstractC0478b abstractC0478b = this.f3411c;
        Intrinsics.checkNotNullParameter(abstractC0478b, "<this>");
        Map map = (Map) abstractC0478b.f3083c.y(desc, new k(0, desc, l.class, "buildAlternativeNamesMap", "buildAlternativeNamesMap(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", 1, 1));
        Iterator it = U().f3130a.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = (Integer) map.get((String) next);
            if (num != null && num.intValue() == i7) {
                break;
            }
        }
        String str = (String) next;
        return str == null ? strE : str;
    }

    @Override // Gb.AbstractC0479a
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Fb.w U() {
        return this.f3440e;
    }

    @Override // Gb.AbstractC0479a, Db.c
    public final Db.a b(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return descriptor == this.f3442g ? this : super.b(descriptor);
    }

    @Override // Gb.AbstractC0479a, Db.a
    public void c(Cb.g descriptor) {
        Set setE;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Fb.h hVar = this.f3412d;
        if (hVar.f3102b || (descriptor.getKind() instanceof Cb.d)) {
            return;
        }
        if (hVar.f3110l) {
            Intrinsics.checkNotNullParameter(descriptor, "<this>");
            Set setB = X.b(descriptor);
            AbstractC0478b abstractC0478b = this.f3411c;
            Intrinsics.checkNotNullParameter(abstractC0478b, "<this>");
            Map map = (Map) abstractC0478b.f3083c.n(descriptor);
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = K9.y.f4884a;
            }
            setE = K.E(setB, setKeySet);
        } else {
            Intrinsics.checkNotNullParameter(descriptor, "<this>");
            setE = X.b(descriptor);
        }
        for (String key : U().f3130a.keySet()) {
            if (!setE.contains(key) && !Intrinsics.areEqual(key, this.f3441f)) {
                String input = U().toString();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(input, "input");
                StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Encountered unknown key '", key, "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: ");
                sbK.append((Object) l.m(input, -1));
                throw l.c(-1, sbK.toString());
            }
        }
    }

    @Override // Db.a
    public int j(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (this.f3443h < descriptor.d()) {
            int i7 = this.f3443h;
            this.f3443h = i7 + 1;
            String strT = T(descriptor, i7);
            int i9 = this.f3443h - 1;
            this.f3444i = false;
            boolean zContainsKey = U().containsKey(strT);
            AbstractC0478b abstractC0478b = this.f3411c;
            if (!zContainsKey) {
                boolean z3 = (abstractC0478b.f3081a.f3106f || descriptor.i(i9) || !descriptor.g(i9).b()) ? false : true;
                this.f3444i = z3;
                if (!z3) {
                    continue;
                }
            }
            if (this.f3412d.f3108h) {
                Cb.g gVarG = descriptor.g(i9);
                if (gVarG.b() || !(G(strT) instanceof Fb.u)) {
                    if (Intrinsics.areEqual(gVarG.getKind(), Cb.l.f1094d)) {
                        Fb.j jVarG = G(strT);
                        String strB = null;
                        Fb.z zVar = jVarG instanceof Fb.z ? (Fb.z) jVarG : null;
                        if (zVar != null) {
                            Intrinsics.checkNotNullParameter(zVar, "<this>");
                            if (!(zVar instanceof Fb.u)) {
                                strB = zVar.b();
                            }
                        }
                        if (strB != null && l.k(gVarG, abstractC0478b, strB) == -3) {
                        }
                    }
                }
            }
            return i9;
        }
        return -1;
    }
}
