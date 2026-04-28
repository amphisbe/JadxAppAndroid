package fa;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f31969e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Member member, Type type, Class cls, Type[] typeArr, int i7) {
        super(member, type, cls, typeArr);
        this.f31969e = i7;
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) {
        switch (this.f31969e) {
            case 0:
                Intrinsics.checkNotNullParameter(args, "args");
                fc.a.e(this, args);
                Constructor constructor = (Constructor) this.f31980a;
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.addSpread(args);
                spreadBuilder.add(null);
                return constructor.newInstance(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
            default:
                Intrinsics.checkNotNullParameter(args, "args");
                fc.a.e(this, args);
                return ((Constructor) this.f31980a).newInstance(Arrays.copyOf(args, args.length));
        }
    }
}
