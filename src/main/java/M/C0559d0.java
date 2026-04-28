package M;

import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.formal.shortsky.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: M.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0559d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f5510d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f5511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray f5512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f5513c;

    public static boolean b(View view, KeyEvent keyEvent) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null) {
            return false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            t8.f fVar = (t8.f) ((InterfaceC0557c0) arrayList.get(size));
            fVar.getClass();
            if (fVar.p(keyEvent.getKeyCode(), keyEvent)) {
                return true;
            }
        }
        return false;
    }

    public final View a(View view, KeyEvent keyEvent) {
        WeakHashMap weakHashMap = this.f5511a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                    if (viewA != null) {
                        return viewA;
                    }
                }
            }
            if (b(view, keyEvent)) {
                return view;
            }
        }
        return null;
    }
}
