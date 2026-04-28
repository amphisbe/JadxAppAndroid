package androidx.appcompat.view.menu;

import M.AbstractC0561e0;
import a2.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.formal.shortsky.R;
import h.a;
import java.util.WeakHashMap;
import m.C3890o;
import m.InterfaceC3870A;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC3870A, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3890o f9218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f9219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f9220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f9221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f9222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f9223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f9224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f9225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f9226i;
    public final Drawable j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f9227l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9228m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f9229n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f9230o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f9231p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9232q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f fVarZ = f.z(getContext(), attributeSet, a.f32492r, R.attr.listMenuViewStyle);
        this.j = fVarZ.s(5);
        TypedArray typedArray = (TypedArray) fVarZ.f9077c;
        this.k = typedArray.getResourceId(1, -1);
        this.f9228m = typedArray.getBoolean(7, false);
        this.f9227l = context;
        this.f9229n = fVarZ.s(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f9230o = typedArrayObtainStyledAttributes.hasValue(0);
        fVarZ.B();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f9231p == null) {
            this.f9231p = LayoutInflater.from(getContext());
        }
        return this.f9231p;
    }

    private void setSubMenuArrowVisible(boolean z3) {
        ImageView imageView = this.f9224g;
        if (imageView != null) {
            imageView.setVisibility(z3 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f9225h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f9225h.getLayoutParams();
        rect.top = this.f9225h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    @Override // m.InterfaceC3870A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(m.C3890o r11) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.c(m.o):void");
    }

    @Override // m.InterfaceC3870A
    public C3890o getItemData() {
        return this.f9218a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        setBackground(this.j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f9221d = textView;
        int i7 = this.k;
        if (i7 != -1) {
            textView.setTextAppearance(this.f9227l, i7);
        }
        this.f9223f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f9224g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f9229n);
        }
        this.f9225h = (ImageView) findViewById(R.id.group_divider);
        this.f9226i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        if (this.f9219b != null && this.f9228m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f9219b.getLayoutParams();
            int i10 = layoutParams.height;
            if (i10 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i10;
            }
        }
        super.onMeasure(i7, i9);
    }

    public void setCheckable(boolean z3) {
        CompoundButton compoundButton;
        View view;
        if (!z3 && this.f9220c == null && this.f9222e == null) {
            return;
        }
        if ((this.f9218a.f34416x & 4) != 0) {
            if (this.f9220c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f9220c = radioButton;
                LinearLayout linearLayout = this.f9226i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f9220c;
            view = this.f9222e;
        } else {
            if (this.f9222e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f9222e = checkBox;
                LinearLayout linearLayout2 = this.f9226i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f9222e;
            view = this.f9220c;
        }
        if (z3) {
            compoundButton.setChecked(this.f9218a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f9222e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f9220c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z3) {
        CompoundButton compoundButton;
        if ((this.f9218a.f34416x & 4) != 0) {
            if (this.f9220c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f9220c = radioButton;
                LinearLayout linearLayout = this.f9226i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f9220c;
        } else {
            if (this.f9222e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f9222e = checkBox;
                LinearLayout linearLayout2 = this.f9226i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f9222e;
        }
        compoundButton.setChecked(z3);
    }

    public void setForceShowIcon(boolean z3) {
        this.f9232q = z3;
        this.f9228m = z3;
    }

    public void setGroupDividerEnabled(boolean z3) {
        ImageView imageView = this.f9225h;
        if (imageView != null) {
            imageView.setVisibility((this.f9230o || !z3) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f9218a.f34406n.getClass();
        boolean z3 = this.f9232q;
        if (z3 || this.f9228m) {
            ImageView imageView = this.f9219b;
            if (imageView == null && drawable == null && !this.f9228m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f9219b = imageView2;
                LinearLayout linearLayout = this.f9226i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f9228m) {
                this.f9219b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f9219b;
            if (!z3) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f9219b.getVisibility() != 0) {
                this.f9219b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f9221d.getVisibility() != 8) {
                this.f9221d.setVisibility(8);
            }
        } else {
            this.f9221d.setText(charSequence);
            if (this.f9221d.getVisibility() != 0) {
                this.f9221d.setVisibility(0);
            }
        }
    }
}
