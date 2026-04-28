package p6;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import k6.AbstractC3777b;

/* JADX INFO: renamed from: p6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4213b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f36045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f36046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC4215d f36049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f36050g;

    public C4213b(String str, Set set, Set set2, int i7, int i9, InterfaceC4215d interfaceC4215d, Set set3) {
        this.f36044a = str;
        this.f36045b = Collections.unmodifiableSet(set);
        this.f36046c = Collections.unmodifiableSet(set2);
        this.f36047d = i7;
        this.f36048e = i9;
        this.f36049f = interfaceC4215d;
        this.f36050g = Collections.unmodifiableSet(set3);
    }

    public static C4212a a(Class cls) {
        return new C4212a(cls, new Class[0]);
    }

    public static C4212a b(q qVar) {
        return new C4212a(qVar, new q[0]);
    }

    public static C4213b c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(q.a(cls));
        for (Class cls2 : clsArr) {
            AbstractC3777b.f(cls2, "Null interface");
            hashSet.add(q.a(cls2));
        }
        return new C4213b(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new com.ss.ttvideoengine.strategy.f(obj, 9), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f36045b.toArray()) + ">{" + this.f36047d + ", type=" + this.f36048e + ", deps=" + Arrays.toString(this.f36046c.toArray()) + "}";
    }
}
