package n;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f34683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f34684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f34685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f34686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f34687e;

    public b1(View view) {
        this.f34683a = (TextView) view.findViewById(R.id.text1);
        this.f34684b = (TextView) view.findViewById(R.id.text2);
        this.f34685c = (ImageView) view.findViewById(R.id.icon1);
        this.f34686d = (ImageView) view.findViewById(R.id.icon2);
        this.f34687e = (ImageView) view.findViewById(com.formal.shortsky.R.id.edit_query);
    }
}
