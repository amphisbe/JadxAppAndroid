package b6;

import F0.C0470q;
import android.view.View;
import com.zhpan.bannerview.BannerViewPager;
import q3.k;
import q3.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11787c;

    public /* synthetic */ g(int i7, Object obj, Object obj2) {
        this.f11785a = i7;
        this.f11786b = obj;
        this.f11787c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f11787c;
        Object obj2 = this.f11786b;
        switch (this.f11785a) {
            case 0:
                int[] iArr = h.f11788C;
                h hVar = (h) obj2;
                hVar.getClass();
                ((View.OnClickListener) obj).onClick(view);
                hVar.a(1);
                break;
            case 1:
                Long l9 = ((k) obj2).f36217u;
                if (l9 != null) {
                    ((l) obj).f36219i.invoke(Long.valueOf(l9.longValue()));
                }
                break;
            default:
                s9.c cVar = (s9.c) obj2;
                cVar.getClass();
                int adapterPosition = ((s9.d) obj).getAdapterPosition();
                if (cVar.k != null && adapterPosition != -1) {
                    int iS = com.bumptech.glide.e.s(adapterPosition, cVar.f37283i.size());
                    C0470q c0470q = cVar.k;
                    c0470q.getClass();
                    int i7 = BannerViewPager.f30879p;
                    ((BannerViewPager) c0470q.f2836b).getClass();
                    ((s9.b) c0470q.f2837c).d(iS);
                    break;
                }
                break;
        }
    }
}
