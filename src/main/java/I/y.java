package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class y implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f33144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f33146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f33147d;

    public y(View view, String str) {
        this.f33144a = view;
        this.f33145b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f33146c == null) {
            View view2 = this.f33144a;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f33145b;
                if (context == null) {
                    int id = view2.getId();
                    if (id == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    sbK.append(view2.getClass());
                    sbK.append(str);
                    throw new IllegalStateException(sbK.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f33146c = method;
                        this.f33147d = context;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            this.f33146c.invoke(this.f33147d, view);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e2);
        } catch (InvocationTargetException e10) {
            throw new IllegalStateException("Could not execute method for android:onClick", e10);
        }
    }
}
