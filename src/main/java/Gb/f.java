package Gb;

import D2.F;
import Fb.AbstractC0478b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0478b f3423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3424e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(A0.o writer, AbstractC0478b json) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.f3423d = json;
    }

    @Override // D2.F
    public final void f() {
        this.f1254b = true;
        this.f3424e++;
    }

    @Override // D2.F
    public final void i() {
        this.f1254b = false;
        n("\n");
        int i7 = this.f3424e;
        for (int i9 = 0; i9 < i7; i9++) {
            n(this.f3423d.f3081a.f3107g);
        }
    }

    @Override // D2.F
    public final void r() {
        k(' ');
    }

    @Override // D2.F
    public final void s() {
        this.f3424e--;
    }
}
