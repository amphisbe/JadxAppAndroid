package kotlin.jvm.internal;

import V9.a;
import ba.EnumC0989F;
import ba.InterfaceC0984A;
import ba.InterfaceC0985B;
import ba.InterfaceC0998c;
import ba.InterfaceC1001f;
import ba.InterfaceC1012q;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CallableReference implements InterfaceC0998c, Serializable {
    public static final Object NO_RECEIVER = NoReceiver.INSTANCE;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC0998c reflected;
    private final String signature;

    public static class NoReceiver implements Serializable {
        private static final NoReceiver INSTANCE = new NoReceiver();

        private NoReceiver() {
        }

        private Object readResolve() throws ObjectStreamException {
            return INSTANCE;
        }
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    @Override // ba.InterfaceC0998c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // ba.InterfaceC0998c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC0998c compute() {
        InterfaceC0998c interfaceC0998c = this.reflected;
        if (interfaceC0998c != null) {
            return interfaceC0998c;
        }
        InterfaceC0998c interfaceC0998cComputeReflected = computeReflected();
        this.reflected = interfaceC0998cComputeReflected;
        return interfaceC0998cComputeReflected;
    }

    public abstract InterfaceC0998c computeReflected();

    @Override // ba.InterfaceC0997b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // ba.InterfaceC0998c
    public String getName() {
        return this.name;
    }

    public InterfaceC1001f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? Reflection.getOrCreateKotlinPackage(cls) : Reflection.getOrCreateKotlinClass(cls);
    }

    @Override // ba.InterfaceC0998c
    public List<InterfaceC1012q> getParameters() {
        return getReflected().getParameters();
    }

    public InterfaceC0998c getReflected() {
        InterfaceC0998c interfaceC0998cCompute = compute();
        if (interfaceC0998cCompute != this) {
            return interfaceC0998cCompute;
        }
        throw new a();
    }

    @Override // ba.InterfaceC0998c
    public InterfaceC0984A getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // ba.InterfaceC0998c
    public List<InterfaceC0985B> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // ba.InterfaceC0998c
    public EnumC0989F getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // ba.InterfaceC0998c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // ba.InterfaceC0998c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // ba.InterfaceC0998c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // ba.InterfaceC0998c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public CallableReference(Object obj) {
        this(obj, null, null, null, false);
    }

    public CallableReference(Object obj, Class cls, String str, String str2, boolean z3) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z3;
    }
}
