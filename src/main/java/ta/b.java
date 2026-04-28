package Ta;

import B.L;
import Za.AbstractC0685y;
import ka.InterfaceC3807b;
import na.AbstractC4075m;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC4075m f7609b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(InterfaceC3807b interfaceC3807b, AbstractC0685y abstractC0685y) {
        super(abstractC0685y);
        if (abstractC0685y == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.f7609b = (AbstractC4075m) interfaceC3807b;
    }

    public final String toString() {
        return getType() + ": Ext {" + this.f7609b + "}";
    }
}
