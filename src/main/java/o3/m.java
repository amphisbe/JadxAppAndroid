package o3;

import J9.A;
import androidx.view.MediatorLiveData;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f35399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediatorLiveData f35401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W9.p f35402e;

    public /* synthetic */ m(Executor executor, Ref.ObjectRef objectRef, W9.p pVar, MediatorLiveData mediatorLiveData) {
        this.f35398a = 2;
        this.f35400c = executor;
        this.f35399b = objectRef;
        this.f35402e = pVar;
        this.f35401d = mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f35398a) {
            case 0:
                this.f35399b.element = obj;
                Object obj2 = ((Ref.ObjectRef) this.f35400c).element;
                MediatorLiveData mediatorLiveData = this.f35401d;
                if (obj == 0 && mediatorLiveData.getValue() != 0) {
                    mediatorLiveData.setValue(null);
                } else if (obj != 0 && obj2 != null) {
                    mediatorLiveData.setValue(this.f35402e.invoke(obj, obj2));
                }
                break;
            case 1:
                this.f35399b.element = obj;
                Object obj3 = ((Ref.ObjectRef) this.f35400c).element;
                MediatorLiveData mediatorLiveData2 = this.f35401d;
                if (obj == 0 && mediatorLiveData2.getValue() != 0) {
                    mediatorLiveData2.setValue(null);
                } else if (obj3 != null && obj != 0) {
                    mediatorLiveData2.setValue(this.f35402e.invoke(obj3, obj));
                }
                break;
            default:
                ((Executor) this.f35400c).execute(new S4.f(19, this.f35399b, this.f35402e, obj, this.f35401d));
                break;
        }
        return A.f4453a;
    }

    public /* synthetic */ m(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, MediatorLiveData mediatorLiveData, W9.p pVar, int i7) {
        this.f35398a = i7;
        this.f35399b = objectRef;
        this.f35400c = objectRef2;
        this.f35401d = mediatorLiveData;
        this.f35402e = pVar;
    }
}
