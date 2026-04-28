package B4;

import E4.N;
import E4.b0;
import android.content.Intent;
import android.net.Uri;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.view.MutableLiveData;
import b4.AbstractC0897h;
import b4.R0;
import com.aliyun.player.AliPlayer;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.example.shortsky.Config;
import com.example.shortsky.model.SignModel;
import com.example.shortsky.model.WithdrawTypeModel;
import com.example.shortsky.modules.drama.custom.CustomCollectView;
import com.example.shortsky.modules.drama.custom.CustomPSErrorView;
import com.example.shortsky.modules.test.TestActivity;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import com.facebook.internal.T;
import com.hjq.toast.Toaster;
import com.ss.ttm.player.C;
import d6.C3319d;
import d6.u;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import q3.F;
import y4.s;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f492b;

    public /* synthetic */ e(Object obj, int i7) {
        this.f491a = i7;
        this.f492b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String name;
        Object obj = this.f492b;
        switch (this.f491a) {
            case 0:
                int i7 = TestActivity.f19376e;
                TestActivity this$0 = (TestActivity) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Config config = Config.INSTANCE;
                config.setSsDebug(true ^ config.getSsDebug());
                this$0.x();
                return;
            case 1:
                int i9 = WithdrawActivity.f19380f;
                WithdrawActivity this$02 = (WithdrawActivity) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                WithdrawTypeModel withdrawTypeModel = (WithdrawTypeModel) this$02.s().f1460e.getValue();
                if (withdrawTypeModel == null || (name = withdrawTypeModel.getName()) == null) {
                    name = "";
                }
                if (name.length() == 0) {
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("toast_type"));
                    return;
                }
                MutableLiveData mutableLiveData = this$02.s().f1461f;
                T value = mutableLiveData.getValue();
                Intrinsics.checkNotNull(value);
                mutableLiveData.setValue(Boolean.valueOf(true ^ ((Boolean) value).booleanValue()));
                return;
            case 2:
                ((MaxNativeAd) obj).performClick();
                return;
            case 3:
                T this$03 = (T) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.cancel();
                return;
            case 4:
                com.facebook.login.k this$04 = (com.facebook.login.k) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                this$04.l();
                return;
            case 5:
                ((com.google.android.material.datepicker.m) obj).l();
                throw null;
            case 6:
                C3319d c3319d = (C3319d) obj;
                EditText editText = c3319d.f31054i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                c3319d.q();
                return;
            case 7:
                ((d6.i) obj).u();
                return;
            case 8:
                u uVar = (u) obj;
                EditText editText2 = uVar.f31146f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = uVar.f31146f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    uVar.f31146f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    uVar.f31146f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    uVar.f31146f.setSelection(selectionEnd);
                }
                uVar.q();
                return;
            case 9:
                g4.c cVar = g4.l.f32274T;
                g4.l this$05 = (g4.l) obj;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                AliPlayer aliPlayer = this$05.f32282N;
                if (aliPlayer != null && aliPlayer.getPlayerStatus() == 4) {
                    AliPlayer aliPlayer2 = this$05.f32282N;
                    if (aliPlayer2 != null) {
                        aliPlayer2.start();
                        return;
                    }
                    return;
                }
                AliPlayer aliPlayer3 = this$05.f32282N;
                if (aliPlayer3 != null) {
                    aliPlayer3.pause();
                }
                ImageView playIc = ((AbstractC0897h) this$05.m()).f11262u;
                Intrinsics.checkNotNullExpressionValue(playIc, "playIc");
                playIc.setVisibility(((Boolean) this$05.f32278J.b(this$05, g4.l.f32275U[2])).booleanValue() ? 0 : 8);
                return;
            case 10:
                CustomCollectView._init_$lambda$1((CustomCollectView) obj, view);
                return;
            case 11:
                CustomPSErrorView.init$lambda$0((CustomPSErrorView) obj, view);
                return;
            case 12:
                CustomPSErrorView.init$lambda$2$lambda$1((TextView) obj, view);
                return;
            case 13:
                int i10 = MainActivity.f19134g;
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.addFlags(C.ENCODING_PCM_MU_LAW);
                MainActivity mainActivity = (MainActivity) obj;
                intent.setData(Uri.fromParts("package", mainActivity.getPackageName(), null));
                mainActivity.startActivity(intent);
                return;
            case 14:
                p4.m this$06 = (p4.m) obj;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                ((R0) this$06.m()).f10941B.smoothScrollToPosition(0);
                ((R0) this$06.m()).f10945r.f(true, true, true);
                return;
            case 15:
                ((F) obj).f36185u.invoke();
                return;
            default:
                s this$07 = (s) obj;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                SignModel signModel = this$07.o().f39335o;
                if (signModel != null && !signModel.isSign()) {
                    Intrinsics.checkNotNullParameter("sign", "taskKey");
                    AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new N("sign", null), 3);
                }
                b0.p(new y4.c(this$07, i));
                return;
        }
    }
}
