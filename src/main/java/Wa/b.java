package Wa;

import Ia.f;
import W9.l;
import Xa.h;
import Xa.k;
import ab.C0715e;
import ab.C0716f;
import ba.InterfaceC1001f;
import db.InterfaceC3329d;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import xa.C4624n;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b extends FunctionReference implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8131a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i7, Object obj, int i9) {
        super(i7, obj);
        this.f8131a = i9;
    }

    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public final String getName() {
        switch (this.f8131a) {
            case 0:
                return "loadResource";
            case 1:
                return "getValueClassPropertyType";
            case 2:
                return "<init>";
            case 3:
                return "prepareType";
            case 4:
                return "searchMethodsByNameWithoutBuiltinMagic";
            default:
                return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1001f getOwner() {
        switch (this.f8131a) {
        }
        return Reflection.getOrCreateKotlinClass(C4624n.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        switch (this.f8131a) {
            case 0:
                return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
            case 1:
                return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
            case 2:
                return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
            case 3:
                return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
            case 4:
                return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
            default:
                return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f8131a) {
            case 0:
                String p02 = (String) obj;
                Intrinsics.checkNotNullParameter(p02, "p0");
                ((e) this.receiver).getClass();
                return e.a(p02);
            case 1:
                f p03 = (f) obj;
                Intrinsics.checkNotNullParameter(p03, "p0");
                return ((k) this.receiver).c0(p03);
            case 2:
                C0716f p04 = (C0716f) obj;
                Intrinsics.checkNotNullParameter(p04, "p0");
                return new h((k) this.receiver, p04);
            case 3:
                InterfaceC3329d p05 = (InterfaceC3329d) obj;
                Intrinsics.checkNotNullParameter(p05, "p0");
                return ((C0715e) this.receiver).a(p05);
            case 4:
                f p06 = (f) obj;
                Intrinsics.checkNotNullParameter(p06, "p0");
                return ((C4624n) this.receiver).N(p06);
            default:
                f p07 = (f) obj;
                Intrinsics.checkNotNullParameter(p07, "p0");
                return ((C4624n) this.receiver).O(p07);
        }
    }
}
