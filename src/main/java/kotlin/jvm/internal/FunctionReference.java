package kotlin.jvm.internal;

import ba.InterfaceC0998c;
import ba.InterfaceC1002g;

/* JADX INFO: loaded from: classes4.dex */
public class FunctionReference extends CallableReference implements FunctionBase, InterfaceC1002g {
    private final int arity;
    private final int flags;

    public FunctionReference(int i7) {
        this(i7, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC0998c computeReflected() {
        return Reflection.function(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && Intrinsics.areEqual(getBoundReceiver(), functionReference.getBoundReceiver()) && Intrinsics.areEqual(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof InterfaceC1002g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // ba.InterfaceC1002g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // ba.InterfaceC1002g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // ba.InterfaceC1002g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // ba.InterfaceC1002g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC0998c interfaceC0998cCompute = compute();
        if (interfaceC0998cCompute != this) {
            return interfaceC0998cCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public FunctionReference(int i7, Object obj) {
        this(i7, obj, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC1002g getReflected() {
        return (InterfaceC1002g) super.getReflected();
    }

    public FunctionReference(int i7, Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, (i9 & 1) == 1);
        this.arity = i7;
        this.flags = i9 >> 1;
    }
}
