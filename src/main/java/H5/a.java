package H5;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.formal.shortsky.R;
import com.google.android.material.bottomappbar.BottomAppBar$Behavior;
import n.r1;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3843b;

    public /* synthetic */ a(Object obj, int i7) {
        this.f3842a = i7;
        this.f3843b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        switch (this.f3842a) {
            case 0:
                ((BottomAppBar$Behavior) this.f3843b).getClass();
                throw null;
            default:
                SearchView searchView = (SearchView) this.f3843b;
                View view2 = searchView.f9362x;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.f9356r.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean zA = r1.a(searchView);
                    int dimensionPixelSize = searchView.f9336N ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                    SearchView.SearchAutoComplete searchAutoComplete = searchView.f9354p;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    searchAutoComplete.setDropDownHorizontalOffset(zA ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    return;
                }
                return;
        }
    }
}
