package P9;

import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends h implements FunctionBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6389a;

    public i(int i7, N9.d dVar) {
        super(dVar);
        this.f6389a = i7;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
        return this.f6389a;
    }

    @Override // P9.a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strRenderLambdaToString = Reflection.renderLambdaToString(this);
        Intrinsics.checkNotNullExpressionValue(strRenderLambdaToString, "renderLambdaToString(...)");
        return strRenderLambdaToString;
    }
}
