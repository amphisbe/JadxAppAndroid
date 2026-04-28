package T3;

import android.content.Context;
import android.graphics.Color;
import androidx.viewpager2.widget.ViewPager2;
import com.example.shortsky.model.TopTabModel;
import java.util.ArrayList;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends Mb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f7555g;

    public q(ArrayList arrayList, int i7, int i9, int i10, int i11, ViewPager2 viewPager2) {
        this.f7550b = arrayList;
        this.f7551c = i7;
        this.f7552d = i9;
        this.f7553e = i10;
        this.f7554f = i11;
        this.f7555g = viewPager2;
    }

    @Override // Mb.a
    public final int a() {
        return this.f7550b.size();
    }

    @Override // Mb.a
    public final Mb.c b(Context context) {
        Z3.a aVar = new Z3.a(context);
        aVar.setMode(2);
        aVar.setGradientColors(Integer.valueOf(Color.parseColor("#E6664A")), Integer.valueOf(Color.parseColor("#E61448")));
        aVar.setLineWidth(AbstractC4667b.p(25));
        aVar.setLineHeight(AbstractC4667b.p(4));
        aVar.setRoundRadius(AbstractC4667b.p(2));
        return aVar;
    }

    @Override // Mb.a
    public final Mb.b c(Context context, int i7) {
        p pVar = new p(context, this.f7551c, this.f7552d);
        float f5 = (float) 17.5d;
        pVar.setPadding(AbstractC4667b.p(f5), 0, AbstractC4667b.p(f5), AbstractC4667b.p(2));
        pVar.setText(((TopTabModel) this.f7550b.get(i7)).getName());
        pVar.setNormalColor(this.f7553e);
        pVar.setSelectedColor(this.f7554f);
        pVar.setOnClickListener(new m(this.f7555g, i7, 1));
        return pVar;
    }
}
