package P3;

import androidx.view.MutableLiveData;
import androidx.view.ViewModel;

/* JADX INFO: loaded from: classes2.dex */
public class e extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f6311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData f6312b;

    public e() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f6311a = mutableLiveData;
        this.f6312b = mutableLiveData;
    }

    public static void b(e eVar) {
        eVar.f6311a.setValue(new g(f.f6315c, null));
    }

    public static void c(e eVar) {
        eVar.f6311a.setValue(new g(f.f6313a, null));
    }

    public final void a() {
        this.f6311a.setValue(new g(f.f6316d, null));
    }
}
