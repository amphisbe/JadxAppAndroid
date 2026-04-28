package X3;

import K8.h;
import android.graphics.drawable.Animatable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends G8.a {
    @Override // P8.a, L8.a
    public final void d(h hVar, M8.b bVar, M8.b bVar2) {
        ImageView imageView = this.f3013e;
        if (this.f3319x) {
            return;
        }
        int iOrdinal = bVar2.ordinal();
        if (iOrdinal == 0) {
            imageView.setVisibility(0);
        } else if (iOrdinal != 2) {
            if (iOrdinal == 6) {
                this.f3012d.setText(this.f3313r);
                imageView.animate().rotation(0.0f);
                return;
            }
            switch (iOrdinal) {
                case 10:
                case 12:
                    ImageView imageView2 = this.f3014f;
                    if (imageView2.getVisibility() != 0) {
                        imageView2.setVisibility(0);
                        Object drawable = this.f3014f.getDrawable();
                        if (drawable instanceof Animatable) {
                            ((Animatable) drawable).start();
                        } else {
                            imageView2.animate().rotation(36000.0f).setDuration(100000L);
                        }
                    }
                    imageView.setVisibility(8);
                    this.f3012d.setText(this.f3314s);
                    break;
                case 11:
                    this.f3012d.setText(this.f3315t);
                    imageView.setVisibility(8);
                    break;
            }
        }
        this.f3012d.setText(this.f3312q);
        imageView.animate().rotation(180.0f);
    }
}
