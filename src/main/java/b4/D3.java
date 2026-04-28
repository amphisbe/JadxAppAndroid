package b4;

import androidx.view.MutableLiveData;
import com.example.shortsky.model.WithdrawModel;
import h0.InterfaceC3566e;

/* JADX INFO: loaded from: classes2.dex */
public final class D3 implements InterfaceC3566e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E3 f10636b;

    public /* synthetic */ D3(E3 e32, int i7) {
        this.f10635a = i7;
        this.f10636b = e32;
    }

    @Override // h0.InterfaceC3566e
    public final void a() {
        MutableLiveData<String> cpfData;
        MutableLiveData<String> emailData;
        switch (this.f10635a) {
            case 0:
                E3 e32 = this.f10636b;
                String strK = com.facebook.appevents.i.k(e32.f10658B);
                WithdrawModel withdrawModel = e32.f10610w;
                if (withdrawModel != null && (cpfData = withdrawModel.getCpfData()) != null) {
                    cpfData.setValue(strK);
                    break;
                }
                break;
            default:
                E3 e33 = this.f10636b;
                String strK2 = com.facebook.appevents.i.k(e33.f10669N);
                WithdrawModel withdrawModel2 = e33.f10610w;
                if (withdrawModel2 != null && (emailData = withdrawModel2.getEmailData()) != null) {
                    emailData.setValue(strK2);
                    break;
                }
                break;
        }
    }
}
