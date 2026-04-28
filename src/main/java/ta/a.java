package Ta;

import B.L;
import Ia.f;
import Za.AbstractC0685y;
import ka.InterfaceC3807b;
import ka.InterfaceC3811f;
import ka.InterfaceC3818m;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4075m;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends L implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7606b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f7607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC3818m f7608d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(InterfaceC3807b declarationDescriptor, AbstractC0685y receiverType, f fVar) {
        super(receiverType);
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.f7608d = (AbstractC4075m) declarationDescriptor;
        this.f7607c = fVar;
    }

    public final f D0() {
        switch (this.f7606b) {
        }
        return this.f7607c;
    }

    public final String toString() {
        switch (this.f7606b) {
            case 0:
                return getType() + ": Ctx { " + ((InterfaceC3811f) this.f7608d) + " }";
            default:
                return "Cxt { " + ((AbstractC4075m) this.f7608d) + " }";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(InterfaceC3811f classDescriptor, AbstractC0685y receiverType, f fVar) {
        super(receiverType);
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.f7608d = classDescriptor;
        this.f7607c = fVar;
    }
}
