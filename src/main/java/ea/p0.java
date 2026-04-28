package ea;

import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import qa.AbstractC4285c;

/* JADX INFO: loaded from: classes4.dex */
public final class p0 implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0 f31591b;

    public /* synthetic */ p0(r0 r0Var, int i7) {
        this.f31590a = i7;
        this.f31591b = r0Var;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f31590a) {
            case 0:
                r0 this$0 = this.f31591b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.a(this$0.f31604a);
            default:
                r0 this$02 = this.f31591b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Type javaType = this$02.getJavaType();
                Intrinsics.checkNotNull(javaType);
                return AbstractC4285c.c(javaType);
        }
    }
}
