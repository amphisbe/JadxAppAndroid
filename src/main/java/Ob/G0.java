package ob;

/* JADX INFO: loaded from: classes4.dex */
public final class G0 extends AbstractC4167w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G0 f35577a = new G0();

    @Override // ob.AbstractC4167w
    public final void dispatch(N9.i iVar, Runnable runnable) {
        K0 k02 = (K0) iVar.get(K0.f35584b);
        if (k02 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        k02.f35585a = true;
    }

    @Override // ob.AbstractC4167w
    public final AbstractC4167w limitedParallelism(int i7, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // ob.AbstractC4167w
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
