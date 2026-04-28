package q3;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import c3.C1035c;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;
import n.C3952a;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends G {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f36182t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f36183u;

    /* JADX WARN: Illegal instructions before constructor call */
    public E(C1035c bodyBinding) {
        Intrinsics.checkNotNullParameter(bodyBinding, "bodyBinding");
        TextView textView = bodyBinding.f12001a;
        Intrinsics.checkNotNullExpressionValue(textView, "getRoot(...)");
        super(textView);
        this.f36183u = bodyBinding;
    }

    @Override // q3.G
    public final void a(D item) {
        C3952a c3952a;
        C3952a c3952a2;
        Object obj = this.f36183u;
        int i7 = this.f36182t;
        Intrinsics.checkNotNullParameter(item, "item");
        switch (i7) {
            case 0:
                if (item instanceof z) {
                    ((C1035c) obj).f12002b.setText(((z) item).f36266a);
                }
                break;
            case 1:
                if (item instanceof C4253B) {
                    ((C1035c) obj).f12002b.setText(((C4253B) item).f36179a);
                }
                break;
            default:
                if (item instanceof C4254C) {
                    androidx.viewpager.widget.b bVar = (androidx.viewpager.widget.b) obj;
                    C4254C c4254c = (C4254C) item;
                    ((ImageView) bVar.f10327c).setImageBitmap(c4254c.f36180a);
                    Double d9 = c4254c.f36181b;
                    if (d9 == null) {
                        c3952a2 = null;
                    } else {
                        if (d9.doubleValue() < 0.25d) {
                            int i9 = C3952a.f34661c;
                            Context context = this.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            Intrinsics.checkNotNullParameter(context, "context");
                            c3952a = new C3952a(C.h.getColor(context, R.color.chucker_chessboard_even_square_light), C.h.getColor(context, R.color.chucker_chessboard_odd_square_light), context.getResources().getDimensionPixelSize(R.dimen.chucker_half_grid));
                        } else {
                            int i10 = C3952a.f34661c;
                            Context context2 = this.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            Intrinsics.checkNotNullParameter(context2, "context");
                            c3952a = new C3952a(C.h.getColor(context2, R.color.chucker_chessboard_even_square_dark), C.h.getColor(context2, R.color.chucker_chessboard_odd_square_dark), context2.getResources().getDimensionPixelSize(R.dimen.chucker_half_grid));
                        }
                        c3952a2 = c3952a;
                    }
                    ((FrameLayout) bVar.f10326b).setBackground(c3952a2);
                }
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public E(C1035c headerBinding, byte b8) {
        Intrinsics.checkNotNullParameter(headerBinding, "headerBinding");
        TextView textView = headerBinding.f12001a;
        Intrinsics.checkNotNullExpressionValue(textView, "getRoot(...)");
        super(textView);
        this.f36183u = headerBinding;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public E(androidx.viewpager.widget.b imageBinding) {
        Intrinsics.checkNotNullParameter(imageBinding, "imageBinding");
        FrameLayout frameLayout = (FrameLayout) imageBinding.f10326b;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "getRoot(...)");
        super(frameLayout);
        this.f36183u = imageBinding;
    }
}
