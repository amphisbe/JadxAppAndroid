package T3;

import android.graphics.Color;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t {
    public static final void a(MagicIndicator magicIndicator, ViewPager2 vp) {
        Intrinsics.checkNotNullParameter(magicIndicator, "<this>");
        Intrinsics.checkNotNullParameter(vp, "vp");
        vp.registerOnPageChangeCallback(new o(magicIndicator));
    }

    public static void b(MagicIndicator magicIndicator, ArrayList titles, ViewPager2 vp) {
        int color = Color.parseColor("#CCFFFFFF");
        int color2 = Color.parseColor("#FFFFFF");
        Intrinsics.checkNotNullParameter(magicIndicator, "<this>");
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(vp, "vp");
        Lb.b bVar = new Lb.b(magicIndicator.getContext());
        bVar.setAdapter(new s(titles, vp, magicIndicator, 22, 18, color2, color));
        magicIndicator.setNavigator(bVar);
        a(magicIndicator, vp);
    }
}
