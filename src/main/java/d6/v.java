package d6;

import M.AbstractC0561e0;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import n.C3961e0;
import w2.AbstractC4550a;
import y6.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f31148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3961e0 f31149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f31150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f31151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f31152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f31153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView.ScaleType f31155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View.OnLongClickListener f31156i;
    public boolean j;

    public v(TextInputLayout textInputLayout, a2.f fVar) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f31148a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f31151d = checkableImageButton;
        C3961e0 c3961e0 = new C3961e0(getContext(), null);
        this.f31149b = c3961e0;
        if (AbstractC4550a.w(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f31156i;
        checkableImageButton.setOnClickListener(null);
        u0.G(checkableImageButton, onLongClickListener);
        this.f31156i = null;
        checkableImageButton.setOnLongClickListener(null);
        u0.G(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) fVar.f9077c;
        if (typedArray.hasValue(69)) {
            this.f31152e = AbstractC4550a.k(getContext(), fVar, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f31153f = R5.k.h(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            b(fVar.s(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f31154g) {
            this.f31154g = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType scaleTypeF = u0.f(typedArray.getInt(68, -1));
            this.f31155h = scaleTypeF;
            checkableImageButton.setScaleType(scaleTypeF);
        }
        c3961e0.setVisibility(8);
        c3961e0.setId(R.id.textinput_prefix_text);
        c3961e0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        c3961e0.setAccessibilityLiveRegion(1);
        c3961e0.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            c3961e0.setTextColor(fVar.r(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.f31150c = TextUtils.isEmpty(text2) ? null : text2;
        c3961e0.setText(text2);
        e();
        addView(checkableImageButton);
        addView(c3961e0);
    }

    public final int a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.f31151d;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        return this.f31149b.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f31151d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f31152e;
            PorterDuff.Mode mode = this.f31153f;
            TextInputLayout textInputLayout = this.f31148a;
            u0.c(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            u0.E(textInputLayout, checkableImageButton, this.f31152e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f31156i;
        checkableImageButton.setOnClickListener(null);
        u0.G(checkableImageButton, onLongClickListener);
        this.f31156i = null;
        checkableImageButton.setOnLongClickListener(null);
        u0.G(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z3) {
        CheckableImageButton checkableImageButton = this.f31151d;
        if ((checkableImageButton.getVisibility() == 0) != z3) {
            checkableImageButton.setVisibility(z3 ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int paddingStart;
        EditText editText = this.f31148a.f20400d;
        if (editText == null) {
            return;
        }
        if (this.f31151d.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
        this.f31149b.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i7 = (this.f31150c == null || this.j) ? 8 : 0;
        setVisibility((this.f31151d.getVisibility() == 0 || i7 == 0) ? 0 : 8);
        this.f31149b.setVisibility(i7);
        this.f31148a.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        d();
    }
}
