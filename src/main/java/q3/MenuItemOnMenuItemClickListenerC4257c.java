package q3;

import android.view.MenuItem;
import android.widget.Toast;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MenuItemOnMenuItemClickListenerC4257c implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36198b;

    public /* synthetic */ MenuItemOnMenuItemClickListenerC4257c(Object obj, int i7) {
        this.f36197a = i7;
        this.f36198b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        EnumC4255a enumC4255aL;
        Object obj = this.f36198b;
        switch (this.f36197a) {
            case 0:
                int i7 = TransactionActivity.f19141c;
                Intrinsics.checkNotNullParameter(it, "it");
                H hI = ((TransactionActivity) obj).i();
                Intrinsics.checkNotNull(hI.f36187b.getValue());
                hI.f36186a.setValue(Boolean.valueOf(!((Boolean) r1).booleanValue()));
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                y yVar = (y) obj;
                HttpTransaction httpTransaction = (HttpTransaction) yVar.m().f36191f.getValue();
                if (httpTransaction != null && (((enumC4255aL = yVar.l()) == EnumC4255a.f36194a && httpTransaction.getRequestBody() == null) || (enumC4255aL == EnumC4255a.f36195b && httpTransaction.getResponseBody() == null))) {
                    Toast.makeText(yVar.getActivity(), R.string.chucker_file_not_saved_body_is_empty, 0).show();
                } else {
                    yVar.f36258G.a(Z1.a.f(System.currentTimeMillis(), "chucker-export-"));
                }
                break;
        }
        return true;
    }
}
