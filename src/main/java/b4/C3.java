package b4;

import androidx.view.MutableLiveData;
import com.example.shortsky.model.WithdrawModel;
import h0.InterfaceC3566e;

/* JADX INFO: loaded from: classes2.dex */
public final class C3 implements InterfaceC3566e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E3 f10623b;

    public /* synthetic */ C3(E3 e32, int i7) {
        this.f10622a = i7;
        this.f10623b = e32;
    }

    @Override // h0.InterfaceC3566e
    public final void a() {
        MutableLiveData<String> nameData;
        MutableLiveData<String> phoneData;
        switch (this.f10622a) {
            case 0:
                E3 e32 = this.f10623b;
                String strK = com.facebook.appevents.i.k(e32.f10678z);
                WithdrawModel withdrawModel = e32.f10610w;
                if (withdrawModel != null && (nameData = withdrawModel.getNameData()) != null) {
                    nameData.setValue(strK);
                    break;
                }
                break;
            default:
                E3 e33 = this.f10623b;
                String strK2 = com.facebook.appevents.i.k(e33.f10667L);
                WithdrawModel withdrawModel2 = e33.f10610w;
                if (withdrawModel2 != null && (phoneData = withdrawModel2.getPhoneData()) != null) {
                    phoneData.setValue(strK2);
                    break;
                }
                break;
        }
    }
}
