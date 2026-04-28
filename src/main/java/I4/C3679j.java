package i4;

import K9.p;
import K9.q;
import W9.l;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import b4.H1;
import com.example.shortsky.Config;
import com.example.shortsky.model.PlayOptionsModel;
import com.formal.shortsky.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i4.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3679j extends S3.c {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ int f33227D = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ArrayList f33228A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final l f33229B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f33230C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f33231y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f33232z;

    public C3679j(String title, int i7, ArrayList optionsList, l onSelectedIndex, int i9) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(optionsList, "optionsList");
        Intrinsics.checkNotNullParameter(onSelectedIndex, "onSelectedIndex");
        this.f33231y = title;
        this.f33232z = i7;
        this.f33228A = optionsList;
        this.f33229B = onSelectedIndex;
        this.f33230C = i9;
        r(new C3670a(4));
    }

    @Override // S3.c
    public int getLayoutId() {
        return R.layout.play_setting_dialog;
    }

    @Override // S3.c
    public final void s() {
        ((H1) getBinding()).f10771t.setText(this.f33231y);
        ImageView close = ((H1) getBinding()).f10769r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        fc.a.A(close, new A4.a(this, 15));
        RecyclerView rv = ((H1) getBinding()).f10770s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.s(rv, 4, 14);
        fc.a.m(rv, new C3670a(5));
        r3.d dVarC = fc.a.C(rv, new A4.f(this, 7));
        ArrayList arrayList = this.f33228A;
        ArrayList arrayList2 = new ArrayList(q.k0(arrayList, 10));
        int i7 = 0;
        for (Object obj : arrayList) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                p.j0();
                throw null;
            }
            boolean z3 = true;
            PlayOptionsModel playOptionsModel = new PlayOptionsModel((String) obj, i7 == this.f33230C && Config.INSTANCE.isOpenVip());
            if (i7 != this.f33232z) {
                z3 = false;
            }
            playOptionsModel.setChecked(z3);
            arrayList2.add(playOptionsModel);
            i7 = i9;
        }
        dVarC.q(arrayList2);
    }
}
