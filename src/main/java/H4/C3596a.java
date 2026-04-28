package h4;

import J9.j;
import R0.G;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.view.LifecycleOwnerKt;
import androidx.view.Observer;
import androidx.viewpager2.widget.ViewPager2;
import b4.AbstractC0962x1;
import c3.C1033a;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.chuckerteam.chucker.internal.ui.transaction.TransactionActivity;
import com.example.shortsky.data.UserData;
import com.example.shortsky.modules.drama.custom.CustomOverlayView;
import com.example.shortsky.modules.main.MainActivity;
import com.example.shortsky.modules.point.PointTaskActivity;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;
import n4.C4019d;
import n7.C4041c;
import ob.AbstractC4133C;
import q3.p;
import q3.u;
import q3.y;
import w4.w;
import y4.n;
import y4.s;

/* JADX INFO: renamed from: h4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3596a implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32626b;

    public /* synthetic */ C3596a(Object obj, int i7) {
        this.f32625a = i7;
        this.f32626b = obj;
    }

    @Override // androidx.view.Observer
    public final void onChanged(Object obj) {
        G g10 = null;
        Object obj2 = this.f32626b;
        switch (this.f32625a) {
            case 0:
                CustomOverlayView.observer$lambda$0((CustomOverlayView) obj2, (UserData) obj);
                break;
            case 1:
                String str = (String) obj;
                G g11 = ((TransactionActivity) obj2).f19143b;
                if (g11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("transactionBinding");
                } else {
                    g10 = g11;
                }
                ((TextView) g10.f6803b).setText(str);
                break;
            case 2:
                int i7 = TransactionActivity.f19141c;
                ((MenuItem) obj2).setIcon(((Boolean) obj).booleanValue() ? R.drawable.chucker_ic_encoded_url_white : R.drawable.chucker_ic_decoded_url_white);
                break;
            case 3:
                ((Menu) obj2).findItem(R.id.encode_url).setVisible(((Boolean) obj).booleanValue());
                break;
            case 4:
                j jVar = (j) obj;
                HttpTransaction httpTransaction = (HttpTransaction) jVar.f4471a;
                boolean zBooleanValue = ((Boolean) jVar.f4472b).booleanValue();
                C1033a c1033a = ((p) obj2).f36230F;
                if (c1033a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overviewBinding");
                    c1033a = null;
                }
                c1033a.f11991q.setText(httpTransaction != null ? httpTransaction.getFormattedUrl(zBooleanValue) : null);
                c1033a.f11980d.setText(httpTransaction != null ? httpTransaction.getMethod() : null);
                c1033a.f11981e.setText(httpTransaction != null ? httpTransaction.getProtocol() : null);
                c1033a.f11987m.setText(String.valueOf(httpTransaction != null ? httpTransaction.getStatus() : null));
                c1033a.f11984h.setText(httpTransaction != null ? httpTransaction.getResponseSummaryText() : null);
                Boolean boolValueOf = httpTransaction != null ? Boolean.valueOf(httpTransaction.isSsl()) : null;
                Group group = c1033a.k;
                if (boolValueOf == null) {
                    group.setVisibility(8);
                } else {
                    boolean zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
                    TextView textView = c1033a.f11986l;
                    if (zAreEqual) {
                        group.setVisibility(0);
                        textView.setText(R.string.chucker_yes);
                    } else {
                        group.setVisibility(0);
                        textView.setText(R.string.chucker_no);
                    }
                }
                if ((httpTransaction != null ? httpTransaction.getResponseTlsVersion() : null) != null) {
                    c1033a.f11989o.setText(httpTransaction.getResponseTlsVersion());
                    c1033a.f11988n.setVisibility(0);
                }
                if ((httpTransaction != null ? httpTransaction.getResponseCipherSuite() : null) != null) {
                    c1033a.f11978b.setText(httpTransaction.getResponseCipherSuite());
                    c1033a.f11977a.setVisibility(0);
                }
                c1033a.f11983g.setText(httpTransaction != null ? httpTransaction.getRequestDateString() : null);
                c1033a.j.setText(httpTransaction != null ? httpTransaction.getResponseDateString() : null);
                c1033a.f11979c.setText(httpTransaction != null ? httpTransaction.getDurationString() : null);
                c1033a.f11982f.setText(httpTransaction != null ? httpTransaction.getRequestSizeString() : null);
                c1033a.f11985i.setText(httpTransaction != null ? httpTransaction.getResponseSizeString() : null);
                c1033a.f11990p.setText(httpTransaction != null ? httpTransaction.getTotalSizeString() : null);
                break;
            case 5:
                j jVar2 = (j) obj;
                HttpTransaction httpTransaction2 = (HttpTransaction) jVar2.f4471a;
                boolean zBooleanValue2 = ((Boolean) jVar2.f4472b).booleanValue();
                if (httpTransaction2 != null) {
                    y yVar = (y) obj2;
                    AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(yVar), null, null, new u(yVar, httpTransaction2, zBooleanValue2, null), 3);
                    break;
                }
                break;
            case 6:
                Integer num = (Integer) obj;
                C4041c c4041c = MainActivity.f19344f;
                MainActivity this$0 = (MainActivity) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                MainActivity.f19346h = num.intValue();
                ViewPager2 viewPager2 = ((AbstractC0962x1) this$0.j()).f11677u;
                Intrinsics.checkNotNull(num);
                viewPager2.setCurrentItem(num.intValue(), false);
                break;
            case 7:
                C4019d c4019d = PointTaskActivity.f19362g;
                PointTaskActivity this$02 = (PointTaskActivity) obj2;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$02), null, null, new w(this$02, null), 3);
                break;
            case 8:
                y3.e tmp0 = (y3.e) obj2;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke(obj);
                break;
            default:
                s this$03 = (s) obj2;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$03), null, null, new n(this$03, null), 3);
                break;
        }
    }
}
