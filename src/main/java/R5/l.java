package R5;

import M.AbstractC0561e0;
import M.S;
import a5.AbstractC0702b;
import android.view.View;
import com.example.shortsky.model.RightFloatItemModel;
import java.util.Comparator;
import java.util.WeakHashMap;
import t.C4429g;
import u1.C4482a;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7047a;

    public /* synthetic */ l(int i7) {
        this.f7047a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f7047a) {
            case 0:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 1:
                return ((androidx.viewpager.widget.d) obj).f10329b - ((androidx.viewpager.widget.d) obj2).f10329b;
            case 2:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 3:
                return AbstractC0702b.i(((ec.i) obj).f31659a, ((ec.i) obj2).f31659a);
            case 4:
                return ((j7.e) obj).f33440d - ((j7.e) obj2).f33440d;
            case 5:
                return ((C4429g) obj).f37394b - ((C4429g) obj2).f37394b;
            case 6:
                return AbstractC0702b.i(Integer.valueOf(((RightFloatItemModel) obj).getSort()), Integer.valueOf(((RightFloatItemModel) obj2).getSort()));
            case 7:
                return ((C4482a) obj2).b() - ((C4482a) obj).b();
            default:
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                float fM = S.m((View) obj);
                float fM2 = S.m((View) obj2);
                if (fM > fM2) {
                    return -1;
                }
                return fM < fM2 ? 1 : 0;
        }
    }
}
