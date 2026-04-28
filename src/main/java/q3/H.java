package q3;

import androidx.view.LiveData;
import androidx.view.MediatorLiveData;
import androidx.view.MutableLiveData;
import androidx.view.Transformations;
import androidx.view.ViewModel;
import o4.C4113f;
import ob.X;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f36186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData f36187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MediatorLiveData f36188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LiveData f36189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LiveData f36190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MediatorLiveData f36191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MediatorLiveData f36192g;

    public H(long j) {
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.f36186a = mutableLiveData;
        this.f36187b = mutableLiveData;
        R0.G g10 = com.facebook.appevents.i.f19518c;
        if (g10 == null) {
            throw new IllegalStateException("You can't access the transaction repository if you don't initialize it!");
        }
        this.f36188c = o3.n.a(g10.i(j), mutableLiveData, new C4113f(5));
        R0.G g11 = com.facebook.appevents.i.f19518c;
        if (g11 == null) {
            throw new IllegalStateException("You can't access the transaction repository if you don't initialize it!");
        }
        this.f36189d = Transformations.map(g11.i(j), new X(5));
        R0.G g12 = com.facebook.appevents.i.f19518c;
        if (g12 == null) {
            throw new IllegalStateException("You can't access the transaction repository if you don't initialize it!");
        }
        LiveData map = Transformations.map(g12.i(j), new X(6));
        this.f36190e = map;
        R0.G g13 = com.facebook.appevents.i.f19518c;
        if (g13 == null) {
            throw new IllegalStateException("You can't access the transaction repository if you don't initialize it!");
        }
        this.f36191f = g13.i(j);
        this.f36192g = o3.n.a(map, mutableLiveData, new C4113f(6));
    }
}
