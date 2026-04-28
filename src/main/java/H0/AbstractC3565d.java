package h0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.formal.shortsky.R;

/* JADX INFO: renamed from: h0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3565d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DataBinderMapperImpl f32501a = new DataBinderMapperImpl();

    public static AbstractC3574m a(View view) {
        int i7 = AbstractC3574m.f32514l;
        AbstractC3574m abstractC3574m = view != null ? (AbstractC3574m) view.getTag(R.id.dataBinding) : null;
        if (abstractC3574m != null) {
            return abstractC3574m;
        }
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            throw new IllegalArgumentException("View is not a binding layout");
        }
        DataBinderMapperImpl dataBinderMapperImpl = f32501a;
        int iD = dataBinderMapperImpl.d((String) tag);
        if (iD != 0) {
            return dataBinderMapperImpl.b(iD, view);
        }
        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "View is not a binding layout. Tag: "));
    }

    public static AbstractC3574m b(ViewGroup viewGroup, int i7, int i9) {
        int childCount = viewGroup.getChildCount();
        int i10 = childCount - i7;
        DataBinderMapperImpl dataBinderMapperImpl = f32501a;
        if (i10 == 1) {
            return dataBinderMapperImpl.b(i9, viewGroup.getChildAt(childCount - 1));
        }
        View[] viewArr = new View[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            viewArr[i11] = viewGroup.getChildAt(i11 + i7);
        }
        return dataBinderMapperImpl.c(viewArr, i9);
    }

    public static AbstractC3574m c(LayoutInflater layoutInflater, int i7, ViewGroup viewGroup, boolean z3) {
        boolean z7 = viewGroup != null && z3;
        return z7 ? b(viewGroup, z7 ? viewGroup.getChildCount() : 0, i7) : f32501a.b(i7, layoutInflater.inflate(i7, viewGroup, z3));
    }
}
