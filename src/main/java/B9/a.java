package B9;

import M5.e;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f580b;

    public /* synthetic */ a(int i7, View view) {
        this.f579a = i7;
        this.f580b = view;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f579a) {
            case 0:
                CircleImageView circleImageView = (CircleImageView) this.f580b;
                if (!circleImageView.f31285t) {
                    Rect rect = new Rect();
                    circleImageView.f31269b.roundOut(rect);
                    outline.setRoundRect(rect, rect.width() / 2.0f);
                } else {
                    ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                }
                break;
            default:
                e eVar = ((Chip) this.f580b).f20178a;
                if (eVar == null) {
                    outline.setAlpha(0.0f);
                } else {
                    eVar.getOutline(outline);
                }
                break;
        }
    }
}
