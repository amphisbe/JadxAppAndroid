package i;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.formal.shortsky.R;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: i.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3652f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f33020A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f33021B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f33022C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f33023D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final J0.d f33024E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DialogInterfaceC3653g f33027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f33028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f33029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f33030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AlertController$RecycleListView f33031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EditText f33032g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f33034i;
    public CharSequence j;
    public Message k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Button f33035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f33036m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Message f33037n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f33038o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f33039p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f33040q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public NestedScrollView f33041r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f33042s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f33043t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f33044u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TextView f33045v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f33046w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ListAdapter f33047x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f33049z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33033h = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f33048y = -1;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final I5.h f33025F = new I5.h(this, 2);

    public C3652f(Context context, DialogInterfaceC3653g dialogInterfaceC3653g, Window window) {
        this.f33026a = context;
        this.f33027b = dialogInterfaceC3653g;
        this.f33028c = window;
        J0.d dVar = new J0.d();
        dVar.f4196b = new WeakReference(dialogInterfaceC3653g);
        this.f33024E = dVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, h.a.f32481e, R.attr.alertDialogStyle, 0);
        this.f33049z = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f33020A = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f33021B = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f33022C = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f33023D = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogInterfaceC3653g.d().h(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void c(int i7, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.f33024E.obtainMessage(i7, onClickListener) : null;
        if (i7 == -3) {
            this.f33039p = charSequence;
            this.f33040q = messageObtainMessage;
        } else if (i7 == -2) {
            this.f33036m = charSequence;
            this.f33037n = messageObtainMessage;
        } else {
            if (i7 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.j = charSequence;
            this.k = messageObtainMessage;
        }
    }
}
