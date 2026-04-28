package com.kwai.network.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n.C3961e0;

/* JADX INFO: loaded from: classes3.dex */
public class ql extends C3961e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public Spannable f23134a;

    public ql(@NonNull Context context) {
        super(context, null);
        getPaint().setAntiAlias(true);
    }

    public static /* synthetic */ kj a(ql qlVar, List list, Context context, String str, Map map, wi wiVar, nj njVar) {
        y2 y2Var;
        Bitmap drawingCache;
        qlVar.getClass();
        if (!u8.a((List<?>) list)) {
            return null;
        }
        Iterator it = list.iterator();
        kj kjVar = null;
        while (it.hasNext()) {
            kj kjVar2 = (kj) it.next();
            if (kjVar2 != null && !TextUtils.isEmpty(kjVar2.f22539c) && str.contains(kjVar2.f22539c) && (y2Var = kjVar2.f22538b) != null) {
                View viewA = new wh().a(context, new ik().a(context, wiVar, njVar, y2Var, new HashMap()));
                if (viewA != null) {
                    viewA.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    viewA.layout(0, 0, viewA.getMeasuredWidth(), viewA.getMeasuredHeight());
                    viewA.buildDrawingCache();
                    drawingCache = viewA.getDrawingCache();
                } else {
                    drawingCache = null;
                }
                map.put(kjVar2, drawingCache);
                if (kjVar2.f22539c.length() + str.indexOf(kjVar2.f22539c) >= str.length()) {
                    kjVar = kjVar2;
                }
            }
        }
        return kjVar;
    }

    @Nullable
    public Spannable getSpannable() {
        return this.f23134a;
    }
}
