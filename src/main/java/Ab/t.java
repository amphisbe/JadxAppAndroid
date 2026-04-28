package ab;

import Za.AbstractC0685y;
import ba.InterfaceC1001f;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t extends FunctionReference implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9164a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(int i7, Object obj, int i9) {
        super(i7, obj);
        this.f9164a = i9;
    }

    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public final String getName() {
        switch (this.f9164a) {
            case 0:
                return "isStrictSupertype";
            default:
                return "equalTypes";
        }
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1001f getOwner() {
        switch (this.f9164a) {
            case 0:
                return Reflection.getOrCreateKotlinClass(u.class);
            default:
                return Reflection.getOrCreateKotlinClass(C0722l.class);
        }
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        switch (this.f9164a) {
            case 0:
                return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
            default:
                return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9164a) {
            case 0:
                AbstractC0685y p02 = (AbstractC0685y) obj;
                AbstractC0685y p12 = (AbstractC0685y) obj2;
                Intrinsics.checkNotNullParameter(p02, "p0");
                Intrinsics.checkNotNullParameter(p12, "p1");
                ((u) this.receiver).getClass();
                InterfaceC0721k.f9153b.getClass();
                C0722l c0722l = C0720j.f9152b;
                return Boolean.valueOf(c0722l.b(p02, p12) && !c0722l.b(p12, p02));
            default:
                AbstractC0685y p03 = (AbstractC0685y) obj;
                AbstractC0685y p13 = (AbstractC0685y) obj2;
                Intrinsics.checkNotNullParameter(p03, "p0");
                Intrinsics.checkNotNullParameter(p13, "p1");
                return Boolean.valueOf(((C0722l) this.receiver).a(p03, p13));
        }
    }
}
