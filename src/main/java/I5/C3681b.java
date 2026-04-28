package i5;

import android.view.View;
import com.google.android.gms.ads.nativead.MediaView;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.MBNativeHandler;
import g5.AbstractC3514c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: i5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3681b extends AbstractC3514c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MBNativeHandler f33233e;

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public final void trackViews(View view, Map map, Map map2) {
        HashMap map3 = new HashMap(map);
        map3.remove("3011");
        map3.remove("3012");
        ArrayList arrayList = new ArrayList(map3.values());
        int i7 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= arrayList.size()) {
                break;
            }
            View view2 = (View) arrayList.get(i9);
            if (view2 instanceof MediaView) {
                MediaView mediaView = (MediaView) view2;
                while (true) {
                    if (i7 >= mediaView.getChildCount()) {
                        break;
                    }
                    View childAt = mediaView.getChildAt(i7);
                    if (childAt instanceof MBMediaView) {
                        ((MBMediaView) childAt).setOnMediaViewListener(this);
                        break;
                    }
                    i7++;
                }
            } else {
                i9++;
            }
        }
        MBNativeHandler mBNativeHandler = this.f33233e;
        if (mBNativeHandler != null) {
            mBNativeHandler.registerView(view, arrayList, this.f32320a);
        }
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public final void untrackView(View view) {
        MBNativeHandler mBNativeHandler = this.f33233e;
        if (mBNativeHandler != null) {
            mBNativeHandler.unregisterView(view, AbstractC3514c.a(view), this.f32320a);
        }
    }
}
