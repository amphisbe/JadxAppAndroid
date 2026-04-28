package t8;

import Za.O;
import android.app.Activity;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.N;
import androidx.view.Lifecycle;
import com.facebook.login.j;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.Iterator;
import pa.C4227c;
import u0.C4480a;

/* JADX INFO: renamed from: t8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC4445a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f37470b;

    public /* synthetic */ RunnableC4445a(f fVar, int i7) {
        this.f37469a = i7;
        this.f37470b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditText editText;
        f fVar = this.f37470b;
        switch (this.f37469a) {
            case 0:
                O o9 = fVar.f37475a;
                if (o9 == null) {
                    throw new IllegalArgumentException("如果弹窗对象是复用的，则不要设置isDestroyOnDismiss(true)");
                }
                Lifecycle lifecycle = (Lifecycle) o9.f8953h;
                if (lifecycle != null) {
                    lifecycle.addObserver(fVar);
                } else if (fVar.getContext() instanceof N) {
                    ((N) fVar.getContext()).getLifecycle().addObserver(fVar);
                }
                fVar.g();
                if (fVar.f37475a.f8948c) {
                    ViewGroup viewGroup = (ViewGroup) fVar.getActivity().getWindow().getDecorView();
                    if (fVar.getParent() != null) {
                        ((ViewGroup) fVar.getParent()).removeView(fVar);
                    }
                    viewGroup.addView(fVar, fVar.getLayoutParams());
                } else {
                    if (fVar.f37484l == null) {
                        j jVar = new j(fVar.getContext(), R.style._XPopup_TransparentDialog);
                        if (fVar.getParent() != null) {
                            ((ViewGroup) fVar.getParent()).removeView(fVar);
                        }
                        jVar.f19846b = fVar;
                        fVar.f37484l = jVar;
                    }
                    Activity activity = fVar.getActivity();
                    if (activity != null && !activity.isFinishing() && !fVar.f37484l.isShowing()) {
                        fVar.f37484l.show();
                    }
                }
                Window hostWindow = fVar.getHostWindow();
                C4227c c4227c = new C4227c(fVar, 5);
                SparseArray sparseArray = w8.c.f38593a;
                if ((hostWindow.getAttributes().flags & 512) != 0) {
                    hostWindow.clearFlags(512);
                }
                FrameLayout frameLayout = (FrameLayout) hostWindow.findViewById(android.R.id.content);
                w8.b bVar = new w8.b(hostWindow, new int[]{w8.c.a(hostWindow)}, c4227c);
                frameLayout.getViewTreeObserver().removeOnGlobalLayoutListener(bVar);
                frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(bVar);
                w8.c.f38593a.append(fVar.getId(), bVar);
                return;
            case 1:
                fVar.g();
                return;
            case 2:
                fVar.g();
                return;
            default:
                int iMax = w8.a.f38589w;
                if (fVar.f37475a != null) {
                    ArrayList arrayList = new ArrayList();
                    w8.a.b(arrayList, fVar);
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            editText = (EditText) it.next();
                            if (editText.isFocused()) {
                            }
                        } else {
                            editText = null;
                        }
                    }
                    int height = fVar.getPopupContentView().getHeight();
                    int width = fVar.getPopupContentView().getWidth();
                    if (fVar.getPopupImplView() != null) {
                        height = Math.min(height, fVar.getPopupImplView().getMeasuredHeight());
                        Math.min(width, fVar.getPopupImplView().getMeasuredWidth());
                    }
                    int measuredHeight = fVar.getMeasuredHeight();
                    if (editText != null) {
                        editText.getLocationInWindow(new int[2]);
                        editText.getMeasuredHeight();
                    }
                    if (fVar instanceof i) {
                        iMax = Math.max(0, (((height + measuredHeight) / 2) + iMax) - measuredHeight);
                    } else if (!(fVar instanceof h)) {
                        iMax = 0;
                    }
                    fVar.getPopupContentView().animate().translationY(-iMax).setDuration(180).setInterpolator(new C4480a(2)).start();
                    return;
                }
                return;
        }
    }
}
