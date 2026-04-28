package com.kwai.network.a;

import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes3.dex */
public class f7 {
    public static View a(Activity activity, int i7, int i9) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, C3139f.e(activity)));
        view.setBackgroundColor(Color.argb(i9, Color.red(i7), Color.green(i7), Color.blue(i7)));
        view.setId(R.id.kwai_network_status_bar_translucent_view);
        return view;
    }

    public static void a(Activity activity, int i7) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(android.R.id.content);
        View viewFindViewById = viewGroup.findViewById(R.id.kwai_network_status_bar_translucent_view);
        if (viewFindViewById == null) {
            viewGroup.addView(a(activity, -16777216, i7));
            return;
        }
        if (viewFindViewById.getVisibility() == 8) {
            viewFindViewById.setVisibility(0);
        }
        viewFindViewById.setBackgroundColor(Color.argb(i7, 0, 0, 0));
    }
}
