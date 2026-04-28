package Xa;

import Da.Q;
import Va.D;
import ba.InterfaceC1001f;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j extends FunctionReference implements W9.l {
    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public final String getName() {
        return "simpleType";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1001f getOwner() {
        return Reflection.getOrCreateKotlinClass(Intrinsics.Kotlin.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        Q p02 = (Q) obj;
        Intrinsics.checkNotNullParameter(p02, "p0");
        return ((D) this.receiver).d(p02, true);
    }
}
