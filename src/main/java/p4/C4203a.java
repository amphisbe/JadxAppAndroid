package p4;

import android.content.res.Resources;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.view.LifecycleOwner;
import b4.Q0;
import com.example.shortsky.model.CommonBannerModel;
import com.example.shortsky.model.HomeBannerModel;
import com.formal.shortsky.R;
import f2.C3427a;
import h0.AbstractC3565d;
import kotlin.jvm.internal.Intrinsics;
import t2.C4434a;

/* JADX INFO: renamed from: p4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4203a extends s9.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f35976l;

    public /* synthetic */ C4203a(int i7) {
        this.f35976l = i7;
    }

    @Override // s9.c
    public final void a(s9.d holder, Object obj) {
        switch (this.f35976l) {
            case 0:
                HomeBannerModel data = (HomeBannerModel) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                if (holder instanceof C4204b) {
                    ((C4204b) holder).f35977u.B(data);
                }
                break;
            default:
                CommonBannerModel data2 = (CommonBannerModel) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data2, "data");
                SparseArray sparseArray = holder.f37284t;
                View viewFindViewById = (View) sparseArray.get(R.id.img);
                if (viewFindViewById == null) {
                    viewFindViewById = holder.itemView.findViewById(R.id.img);
                    sparseArray.put(R.id.img, viewFindViewById);
                }
                ImageView imageView = (ImageView) viewFindViewById;
                Intrinsics.checkNotNull(imageView);
                String image = data2.getImage();
                f2.k kVarA = C3427a.a(imageView.getContext());
                p2.g gVar = new p2.g(imageView.getContext());
                gVar.f35850c = image;
                gVar.f35851d = new r2.a(imageView);
                gVar.f35862q = null;
                gVar.f35863r = null;
                gVar.f35864s = 0;
                LifecycleOwner lifecycleOwner = androidx.view.View.get(imageView);
                gVar.f35861p = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
                gVar.f35859n = Integer.valueOf(R.drawable.task_banner_map);
                gVar.f35860o = Integer.valueOf(R.drawable.task_banner_map);
                gVar.f35854g = new C4434a(100);
                float fApplyDimension = TypedValue.applyDimension(1, 6, Resources.getSystem().getDisplayMetrics());
                Intrinsics.checkNotNullParameter(imageView, "<this>");
                imageView.setClipToOutline(true);
                imageView.setOutlineProvider(new T3.C(fApplyDimension, 0));
                kVarA.b(gVar.a());
                break;
        }
    }

    @Override // s9.c
    public s9.d b(ViewGroup parent, View itemView) {
        switch (this.f35976l) {
            case 0:
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Q0 q02 = (Q0) AbstractC3565d.a(itemView);
                if (q02 != null) {
                    return new C4204b(q02);
                }
                throw new NullPointerException("binding is Null");
            default:
                return super.b(parent, itemView);
        }
    }

    @Override // s9.c
    public final int c() {
        switch (this.f35976l) {
            case 0:
                return R.layout.home_banner_item;
            default:
                return R.layout.reward_banner_item;
        }
    }
}
