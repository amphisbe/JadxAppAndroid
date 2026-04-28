package w8;

import a0.ResultReceiverC0691d;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f38593a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f38594b = 0;

    public static int a(Window window) throws Throwable {
        View decorView = window.getDecorView();
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        Log.d("KeyboardUtils", "getDecorViewInvisibleHeight: " + (decorView.getBottom() - rect.bottom));
        int iAbs = Math.abs(decorView.getBottom() - rect.bottom);
        int iE = a.e(window);
        Resources system = Resources.getSystem();
        if (iAbs > system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android")) + iE) {
            return iAbs - f38594b;
        }
        f38594b = iAbs;
        return 0;
    }

    public static void b(View view) {
        InputMethodManager inputMethodManager;
        if (view == null || (inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method")) == null) {
            return;
        }
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        Context context = view.getContext();
        ResultReceiverC0691d resultReceiverC0691d = new ResultReceiverC0691d(new Handler());
        resultReceiverC0691d.f9049b = context;
        inputMethodManager.showSoftInput(view, 0, resultReceiverC0691d);
        inputMethodManager.toggleSoftInput(2, 1);
    }
}
