package l4;

import A4.h;
import W9.l;
import W9.p;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import b4.B3;
import com.example.shortsky.model.WithdrawModel;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import i4.C3670a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends S3.d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f34128A = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final WithdrawModel f34129y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final h f34130z;

    public c(WithdrawModel model, h confirmFun) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(confirmFun, "confirmFun");
        this.f34129y = model;
        this.f34130z = confirmFun;
    }

    public final p getConfirmFun() {
        return this.f34130z;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.withdraw_dialog;
    }

    public final WithdrawModel getModel() {
        return this.f34129y;
    }

    @Override // S3.d
    public final void t() {
        B3 b32 = (B3) getBinding();
        WithdrawModel withdrawModel = this.f34129y;
        b32.B(withdrawModel);
        ImageView close = ((B3) getBinding()).f10605r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new l(this) { // from class: l4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f34125b;

            {
                this.f34125b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x02a7  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x02ee  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x0335  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x0370  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0397  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x03ad  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01af  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0208  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x0260  */
            @Override // W9.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r17) {
                /*
                    Method dump skipped, instruction units count: 1022
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: l4.C3842a.invoke(java.lang.Object):java.lang.Object");
            }
        });
        RecyclerView rv = ((B3) getBinding()).f10608u;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 15);
        fc.a.m(rv, new C3670a(12));
        r3.d dVarC = fc.a.C(rv, new C3843b(this, 0));
        Map<String, String> typeMap = withdrawModel.getTypeMap();
        ArrayList arrayList = new ArrayList(typeMap.size());
        Iterator<Map.Entry<String, String>> it = typeMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        dVarC.q(arrayList);
        LinearLayout type = ((B3) getBinding()).f10609v;
        Intrinsics.checkNotNullExpressionValue(type, "type");
        final int i9 = 1;
        fc.a.A(type, new l(this) { // from class: l4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f34125b;

            {
                this.f34125b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x02a7  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x02ee  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x0335  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x0370  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0397  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x03ad  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01af  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0208  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x0260  */
            @Override // W9.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r17) {
                /*
                    Method dump skipped, instruction units count: 1022
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: l4.C3842a.invoke(java.lang.Object):java.lang.Object");
            }
        });
        ShapeTextView confirmBtn = ((B3) getBinding()).f10606s;
        Intrinsics.checkNotNullExpressionValue(confirmBtn, "confirmBtn");
        final int i10 = 2;
        fc.a.A(confirmBtn, new l(this) { // from class: l4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f34125b;

            {
                this.f34125b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x02a7  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x02ee  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x0335  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x0370  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0397  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x03ad  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01af  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0208  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x0260  */
            @Override // W9.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r17) {
                /*
                    Method dump skipped, instruction units count: 1022
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: l4.C3842a.invoke(java.lang.Object):java.lang.Object");
            }
        });
    }

    public final boolean v() {
        String value = this.f34129y.getNameData().getValue();
        if (value == null) {
            value = "";
        }
        int length = value.length();
        return 3 <= length && length < 101;
    }
}
