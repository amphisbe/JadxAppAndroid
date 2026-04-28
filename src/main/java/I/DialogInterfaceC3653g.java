package i;

import M.AbstractC0561e0;
import M.T;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.formal.shortsky.R;
import java.util.WeakHashMap;
import n.A0;

/* JADX INFO: renamed from: i.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceC3653g extends x implements DialogInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3652f f33050f;

    public DialogInterfaceC3653g(ContextThemeWrapper contextThemeWrapper, int i7) {
        super(contextThemeWrapper, f(contextThemeWrapper, i7));
        this.f33050f = new C3652f(getContext(), this, getWindow());
    }

    public static int f(Context context, int i7) {
        if (((i7 >>> 24) & 255) >= 1) {
            return i7;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // i.x, d.q, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i7;
        int i9;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        C3652f c3652f = this.f33050f;
        c3652f.f33027b.setContentView(c3652f.f33049z);
        Window window = c3652f.f33028c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        EditText editText = c3652f.f33032g;
        if (editText == null) {
            editText = null;
        }
        boolean z3 = editText != null;
        if (!z3 || !C3652f.a(editText)) {
            window.setFlags(131072, 131072);
        }
        if (z3) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(editText, new ViewGroup.LayoutParams(-1, -1));
            if (c3652f.f33033h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c3652f.f33031f != null) {
                ((LinearLayout.LayoutParams) ((A0) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupB = C3652f.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = C3652f.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = C3652f.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c3652f.f33041r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c3652f.f33041r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(android.R.id.message);
        c3652f.f33045v = textView;
        if (textView != null) {
            CharSequence charSequence = c3652f.f33030e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                c3652f.f33041r.removeView(c3652f.f33045v);
                if (c3652f.f33031f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) c3652f.f33041r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(c3652f.f33041r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(c3652f.f33031f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(android.R.id.button1);
        c3652f.f33034i = button;
        I5.h hVar = c3652f.f33025F;
        button.setOnClickListener(hVar);
        if (TextUtils.isEmpty(c3652f.j)) {
            c3652f.f33034i.setVisibility(8);
            i7 = 0;
        } else {
            c3652f.f33034i.setText(c3652f.j);
            c3652f.f33034i.setVisibility(0);
            i7 = 1;
        }
        Button button2 = (Button) viewGroupB3.findViewById(android.R.id.button2);
        c3652f.f33035l = button2;
        button2.setOnClickListener(hVar);
        if (TextUtils.isEmpty(c3652f.f33036m)) {
            c3652f.f33035l.setVisibility(8);
        } else {
            c3652f.f33035l.setText(c3652f.f33036m);
            c3652f.f33035l.setVisibility(0);
            i7 |= 2;
        }
        Button button3 = (Button) viewGroupB3.findViewById(android.R.id.button3);
        c3652f.f33038o = button3;
        button3.setOnClickListener(hVar);
        if (TextUtils.isEmpty(c3652f.f33039p)) {
            c3652f.f33038o.setVisibility(8);
        } else {
            c3652f.f33038o.setText(c3652f.f33039p);
            c3652f.f33038o.setVisibility(0);
            i7 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        c3652f.f33026a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data == 0) {
            i9 = 2;
        } else if (i7 == 1) {
            Button button4 = c3652f.f33034i;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParams.weight = 0.5f;
            button4.setLayoutParams(layoutParams);
            i9 = 2;
        } else {
            i9 = 2;
            if (i7 == 2) {
                Button button5 = c3652f.f33035l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i7 == 4) {
                Button button6 = c3652f.f33038o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i7 == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (c3652f.f33046w != null) {
            viewGroupB.addView(c3652f.f33046w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            c3652f.f33043t = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(c3652f.f33029d) || !c3652f.f33023D) {
                window.findViewById(R.id.title_template).setVisibility(8);
                c3652f.f33043t.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                c3652f.f33044u = textView2;
                textView2.setText(c3652f.f33029d);
                Drawable drawable = c3652f.f33042s;
                if (drawable != null) {
                    c3652f.f33043t.setImageDrawable(drawable);
                } else {
                    c3652f.f33044u.setPadding(c3652f.f33043t.getPaddingLeft(), c3652f.f33043t.getPaddingTop(), c3652f.f33043t.getPaddingRight(), c3652f.f33043t.getPaddingBottom());
                    c3652f.f33043t.setVisibility(8);
                }
            }
        }
        boolean z7 = viewGroup.getVisibility() != 8;
        int i10 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z10 = viewGroupB3.getVisibility() != 8;
        if (!z10 && (viewFindViewById = viewGroupB2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i10 != 0) {
            NestedScrollView nestedScrollView2 = c3652f.f33041r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (c3652f.f33030e == null && c3652f.f33031f == null) ? null : viewGroupB.findViewById(R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c3652f.f33031f;
        if (alertController$RecycleListView != null) {
            alertController$RecycleListView.getClass();
            if (!z10 || i10 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i10 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f9205a, alertController$RecycleListView.getPaddingRight(), z10 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f9206b);
            }
        }
        if (!z7) {
            View view = c3652f.f33031f;
            if (view == null) {
                view = c3652f.f33041r;
            }
            if (view != null) {
                int i11 = z10 ? i9 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                T.d(view, i10 | i11, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c3652f.f33031f;
        if (alertController$RecycleListView2 == null || (listAdapter = c3652f.f33047x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i12 = c3652f.f33048y;
        if (i12 > -1) {
            alertController$RecycleListView2.setItemChecked(i12, true);
            alertController$RecycleListView2.setSelection(i12);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f33050f.f33041r;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyDown(i7, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i7, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f33050f.f33041r;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyUp(i7, keyEvent);
        }
        return true;
    }

    @Override // i.x, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C3652f c3652f = this.f33050f;
        c3652f.f33029d = charSequence;
        TextView textView = c3652f.f33044u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
