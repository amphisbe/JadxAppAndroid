package T3;

import F0.F;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import b4.l3;
import com.example.shortsky.model.TopTabModel;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import h0.AbstractC3574m;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends Mb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f7564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicIndicator f7565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f7568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f7569h;

    public s(ArrayList arrayList, ViewPager2 viewPager2, MagicIndicator magicIndicator, int i7, int i9, int i10, int i11) {
        this.f7563b = arrayList;
        this.f7564c = viewPager2;
        this.f7565d = magicIndicator;
        this.f7566e = i7;
        this.f7567f = i9;
        this.f7568g = i10;
        this.f7569h = i11;
    }

    @Override // Mb.a
    public final int a() {
        return this.f7563b.size();
    }

    @Override // Mb.a
    public final Mb.c b(Context context) {
        Z3.a aVar = new Z3.a(context);
        aVar.setMode(2);
        aVar.setGradientColors(Integer.valueOf(Color.parseColor("#FFFFFF")), Integer.valueOf(Color.parseColor("#FFFFFF")));
        aVar.setLineWidth(AbstractC4667b.p(16));
        float f5 = 2;
        aVar.setLineHeight(AbstractC4667b.p(f5));
        aVar.setRoundRadius(AbstractC4667b.p(f5));
        return aVar;
    }

    @Override // Mb.a
    public final Mb.b c(Context context, int i7) {
        TopTabModel topTabModel = (TopTabModel) this.f7563b.get(i7);
        Ob.c cVar = new Ob.c(context);
        int iP = AbstractC4667b.p(10);
        AbstractC3574m abstractC3574mC = AbstractC3565d.c(LayoutInflater.from(context), R.layout.top_tab_item, null, false);
        l3 l3Var = (l3) abstractC3574mC;
        l3Var.B(topTabModel);
        m mVar = new m(this.f7564c, i7, 2);
        View view = l3Var.f32523d;
        view.setOnClickListener(mVar);
        TextView title = l3Var.f11402t;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        ViewGroup.LayoutParams layoutParams = title.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(iP);
        marginLayoutParams.setMarginEnd(iP);
        marginLayoutParams.bottomMargin = AbstractC4667b.p(6);
        title.setLayoutParams(marginLayoutParams);
        if (topTabModel.isShowTag()) {
            view.post(new F(4, this.f7565d, l3Var, topTabModel));
        }
        Intrinsics.checkNotNullExpressionValue(abstractC3574mC, "apply(...)");
        cVar.setContentView(view);
        cVar.setOnPagerTitleChangeListener(new r(l3Var, this.f7566e, topTabModel, iP, this.f7567f, this.f7568g, this.f7569h));
        return cVar;
    }
}
