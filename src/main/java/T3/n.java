package T3;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import b4.AbstractC0948u;
import com.example.shortsky.model.BottomTabModel;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import h0.AbstractC3574m;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends Mb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f7545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f7546c;

    public n(List list, ViewPager2 viewPager2) {
        this.f7545b = list;
        this.f7546c = viewPager2;
    }

    @Override // Mb.a
    public final int a() {
        return this.f7545b.size();
    }

    @Override // Mb.a
    public final /* bridge */ /* synthetic */ Mb.c b(Context context) {
        return null;
    }

    @Override // Mb.a
    public final Mb.b c(Context context, int i7) {
        BottomTabModel bottomTabModel = (BottomTabModel) this.f7545b.get(i7);
        Ob.c cVar = new Ob.c(context);
        AbstractC3574m abstractC3574mC = AbstractC3565d.c(LayoutInflater.from(context), R.layout.bottom_tab_item, null, false);
        Intrinsics.checkNotNullExpressionValue(abstractC3574mC, "inflate(...)");
        AbstractC0948u abstractC0948u = (AbstractC0948u) abstractC3574mC;
        abstractC0948u.B(bottomTabModel);
        abstractC0948u.f11577r.setImageResource(bottomTabModel.getIconNormal());
        String title = bottomTabModel.getTitle();
        TextView textView = abstractC0948u.f11579t;
        textView.setText(title);
        textView.setTextColor(bottomTabModel.getTextColorNormal());
        cVar.setContentView(abstractC0948u.f32523d);
        cVar.setOnPagerTitleChangeListener(new C4015c(25, abstractC0948u, bottomTabModel, false));
        cVar.setOnClickListener(new m(this.f7546c, i7, 0));
        return cVar;
    }
}
