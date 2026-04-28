package Za;

import ab.C0715e;
import ab.C0716f;
import ab.InterfaceC0712b;
import db.InterfaceC3329d;
import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f8953h;

    public O(boolean z3, boolean z7, InterfaceC0712b typeSystemContext, C0715e kotlinTypePreparator, C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f8947b = z3;
        this.f8948c = z7;
        this.f8949d = typeSystemContext;
        this.f8950e = kotlinTypePreparator;
        this.f8951f = kotlinTypeRefiner;
    }

    public void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.f8952g;
        Intrinsics.checkNotNull(arrayDeque);
        arrayDeque.clear();
        jb.j jVar = (jb.j) this.f8953h;
        Intrinsics.checkNotNull(jVar);
        jVar.clear();
    }

    public void b() {
        if (((ArrayDeque) this.f8952g) == null) {
            this.f8952g = new ArrayDeque(4);
        }
        if (((jb.j) this.f8953h) == null) {
            this.f8953h = new jb.j();
        }
    }

    public e0 c(InterfaceC3329d type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ((C0715e) this.f8950e).a(type);
    }

    public AbstractC0685y d(InterfaceC3329d type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ((C0716f) this.f8951f).a(type);
    }
}
