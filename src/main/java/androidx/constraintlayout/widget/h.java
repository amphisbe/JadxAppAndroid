package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f9527f;

    public h(Context context, XmlResourceParser xmlResourceParser) {
        this.f9522a = Float.NaN;
        this.f9523b = Float.NaN;
        this.f9524c = Float.NaN;
        this.f9525d = Float.NaN;
        this.f9526e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), s.j);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f9526e);
                this.f9526e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                    p pVar = new p();
                    this.f9527f = pVar;
                    pVar.b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f9525d = typedArrayObtainStyledAttributes.getDimension(index, this.f9525d);
            } else if (index == 2) {
                this.f9523b = typedArrayObtainStyledAttributes.getDimension(index, this.f9523b);
            } else if (index == 3) {
                this.f9524c = typedArrayObtainStyledAttributes.getDimension(index, this.f9524c);
            } else if (index == 4) {
                this.f9522a = typedArrayObtainStyledAttributes.getDimension(index, this.f9522a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(float f5, float f10) {
        float f11 = this.f9522a;
        if (!Float.isNaN(f11) && f5 < f11) {
            return false;
        }
        float f12 = this.f9523b;
        if (!Float.isNaN(f12) && f10 < f12) {
            return false;
        }
        float f13 = this.f9524c;
        if (!Float.isNaN(f13) && f5 > f13) {
            return false;
        }
        float f14 = this.f9525d;
        return Float.isNaN(f14) || f10 <= f14;
    }
}
