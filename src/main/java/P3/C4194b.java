package p3;

import J9.A;
import android.content.Intent;
import androidx.constraintlayout.widget.Group;
import com.applovin.sdk.AppLovinEventParameters;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4194b implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f35930b;

    public /* synthetic */ C4194b(MainActivity mainActivity, int i7) {
        this.f35929a = i7;
        this.f35930b = mainActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        A a3 = A.f4453a;
        MainActivity context = this.f35930b;
        switch (this.f35929a) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                int i7 = MainActivity.f19134g;
                Intrinsics.checkNotNullParameter(context, "context");
                Intent intent = new Intent(context, (Class<?>) TransactionActivity.class);
                intent.putExtra(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, jLongValue);
                context.startActivity(intent);
                break;
            default:
                List list = (List) obj;
                q3.l lVar = context.f19137c;
                A5.e eVar = null;
                if (lVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("transactionsAdapter");
                    lVar = null;
                }
                lVar.submitList(list);
                A5.e eVar2 = context.f19136b;
                if (eVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainBinding");
                } else {
                    eVar = eVar2;
                }
                Group tutorialGroup = (Group) eVar.f193e;
                Intrinsics.checkNotNullExpressionValue(tutorialGroup, "tutorialGroup");
                tutorialGroup.setVisibility(list.isEmpty() ? 0 : 8);
                break;
        }
        return a3;
    }
}
