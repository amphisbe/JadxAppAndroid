package c4;

import android.widget.ImageView;
import androidx.view.MutableLiveData;
import b4.AbstractC0938r1;
import com.example.shortsky.model.KolNumModel;
import com.example.shortsky.model.NumProcessModel;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1037B extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f12010A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f12011B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f12012C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f12013D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f12014E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public MutableLiveData f12015F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public MutableLiveData f12016G;
    public MutableLiveData H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public MutableLiveData f12017I;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f12018y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f12019z;

    public C1037B(int i7, int i9, String coins, String coinsValue, int i10, int i11) {
        Intrinsics.checkNotNullParameter(coins, "coins");
        Intrinsics.checkNotNullParameter(coinsValue, "coinsValue");
        this.f12018y = i7;
        this.f12019z = coins;
        this.f12010A = coinsValue;
        this.f12011B = i9;
        this.f12012C = i10;
        this.f12013D = i11;
        this.f12014E = com.example.shortsky.common.language.e.b("kol_only_number", String.valueOf(i11 - i9));
        this.f12015F = new MutableLiveData(0);
        this.f12016G = new MutableLiveData("");
        this.H = new MutableLiveData(new KolNumModel(null, null, false, 7, null));
        this.f12017I = new MutableLiveData(new KolNumModel(null, null, false, 7, null));
    }

    public final String getCoins() {
        return this.f12019z;
    }

    public final String getCoinsValue() {
        return this.f12010A;
    }

    public final int getEndNum() {
        return this.f12013D;
    }

    public final int getIndex() {
        return this.f12018y;
    }

    public final MutableLiveData<Integer> getInviteProgress() {
        return this.f12015F;
    }

    public final MutableLiveData<KolNumModel> getKolNum1() {
        return this.H;
    }

    public final MutableLiveData<KolNumModel> getKolNum2() {
        return this.f12017I;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.kol_subsidies_no_active_dialog;
    }

    public final int getNum() {
        return this.f12011B;
    }

    public final MutableLiveData<String> getProcessStr() {
        return this.f12016G;
    }

    public final int getStartNum() {
        return this.f12012C;
    }

    public final String getTips() {
        return this.f12014E;
    }

    public final void setInviteProgress(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f12015F = mutableLiveData;
    }

    public final void setKolNum1(MutableLiveData<KolNumModel> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.H = mutableLiveData;
    }

    public final void setKolNum2(MutableLiveData<KolNumModel> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f12017I = mutableLiveData;
    }

    public final void setProcessStr(MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f12016G = mutableLiveData;
    }

    @Override // S3.d
    public final void t() {
        ((AbstractC0938r1) getBinding()).B(this);
        ImageView close = ((AbstractC0938r1) getBinding()).f11516r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        fc.a.A(close, new A4.a(this, 6));
        ShapeTextView inviteBtn = ((AbstractC0938r1) getBinding()).f11517s;
        Intrinsics.checkNotNullExpressionValue(inviteBtn, "inviteBtn");
        fc.a.A(inviteBtn, new W3.a(8));
        ((AbstractC0938r1) getBinding()).f11518t.setText(com.example.shortsky.common.language.e.b("kol_additional_subsidy", String.valueOf(this.f12018y)));
        NumProcessModel numProcessModel = new NumProcessModel(30, 300);
        int i7 = this.f12012C;
        KolNumModel kolNumModel = new KolNumModel(String.valueOf(i7), null, false, 6, null);
        int i9 = this.f12013D;
        KolNumModel kolNumModel2 = new KolNumModel(String.valueOf(i9), null, false, 6, null);
        MutableLiveData mutableLiveData = this.f12016G;
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f12011B;
        sb2.append(i10);
        sb2.append("/");
        sb2.append(i9);
        mutableLiveData.setValue(sb2.toString());
        kolNumModel.setSelected(i10 >= i7);
        kolNumModel2.setSelected(i10 >= i9);
        this.H.setValue(kolNumModel);
        this.f12017I.setValue(kolNumModel2);
        this.f12015F.setValue(Integer.valueOf(numProcessModel.getProgress(i10 - i7, i9 - i7)));
    }
}
