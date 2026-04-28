package k4;

import J9.A;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.GiftCardModel;
import com.example.shortsky.modules.giftcard.GiftCardActivity;
import com.example.shortsky.modules.giftcard.GiftCardDetailActivity;
import com.formal.shortsky.R;
import i4.C3674e;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ob.AbstractC4133C;

/* JADX INFO: renamed from: k4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3760a implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GiftCardActivity f33796b;

    public /* synthetic */ C3760a(GiftCardActivity giftCardActivity, int i7) {
        this.f33795a = i7;
        this.f33796b = giftCardActivity;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        int i7 = 2;
        A a3 = A.f4453a;
        GiftCardActivity this$0 = this.f33796b;
        switch (this.f33795a) {
            case 0:
                StateLayout onRefresh = (StateLayout) obj;
                int i9 = GiftCardActivity.f19290e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new C3762c(this$0, null), 3);
                break;
            case 1:
                r3.d dVar = (r3.d) obj;
                int i10 = GiftCardActivity.f19290e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", GiftCardModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(GiftCardModel.class), new C3674e(2, 4));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(GiftCardModel.class), new C3674e(2, 5));
                }
                dVar.o(new int[]{R.id.sfl}, new C3760a(this$0, i7));
                break;
            default:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                int i11 = GiftCardActivity.f19290e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                N6.e eVar = GiftCardDetailActivity.f19292g;
                int id = ((GiftCardModel) onClick.r()).getId();
                eVar.getClass();
                Intrinsics.checkNotNullParameter(this$0, "context");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("gcId", Integer.valueOf(id))}, 1);
                Intent intent = new Intent(this$0, (Class<?>) GiftCardDetailActivity.class);
                if (jVarArr.length != 0) {
                    com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                }
                if (this$0 == null) {
                    com.bumptech.glide.d.f0(intent);
                }
                this$0.startActivity(intent);
                break;
        }
        return a3;
    }
}
