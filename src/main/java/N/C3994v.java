package n;

import M.AbstractC0561e0;
import M.C0558d;
import M.C0562f;
import M.InterfaceC0556c;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import r0.C4307i;

/* JADX INFO: renamed from: n.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3994v extends EditText implements M.B {
    private final C3996w mAppCompatEmojiEditTextHelper;
    private final C3978n mBackgroundTintHelper;
    private final S.q mDefaultOnReceiveContentListener;
    private C3992u mSuperCaller;
    private final V mTextClassifierHelper;
    private final C3955b0 mTextHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3994v(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        e1.a(context);
        d1.a(this, getContext());
        C3978n c3978n = new C3978n(this);
        this.mBackgroundTintHelper = c3978n;
        c3978n.d(attributeSet, i7);
        C3955b0 c3955b0 = new C3955b0(this);
        this.mTextHelper = c3955b0;
        c3955b0.f(attributeSet, i7);
        c3955b0.b();
        V v10 = new V();
        v10.f34655a = this;
        this.mTextClassifierHelper = v10;
        this.mDefaultOnReceiveContentListener = new S.q();
        C3996w c3996w = new C3996w(this);
        this.mAppCompatEmojiEditTextHelper = c3996w;
        c3996w.b(attributeSet, i7);
        initEmojiKeyListener(c3996w);
    }

    private C3992u getSuperCaller() {
        if (this.mSuperCaller == null) {
            this.mSuperCaller = new C3992u(this);
        }
        return this.mSuperCaller;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.a();
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof S.p ? ((S.p) customSelectionActionModeCallback).f7157a : customSelectionActionModeCallback;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            return c3978n.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            return c3978n.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        V v10;
        if (Build.VERSION.SDK_INT >= 28 || (v10 = this.mTextClassifierHelper) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = v10.f34656b;
        return textClassifier == null ? U.a(v10.f34655a) : textClassifier;
    }

    public void initEmojiKeyListener(C3996w c3996w) {
        KeyListener keyListener = getKeyListener();
        c3996w.getClass();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerA = c3996w.a(keyListener);
        if (keyListenerA == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerA);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    public boolean isEmojiCompatEnabled() {
        return ((C4307i) ((Za.J) this.mAppCompatEmojiEditTextHelper.f34826b.f31009b).f8937c).f36596c;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrG;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.getClass();
        C3955b0.h(editorInfo, inputConnectionOnCreateInputConnection, this);
        C8.a.p(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (strArrG = AbstractC0561e0.g(this)) != null) {
            editorInfo.contentMimeTypes = strArrG;
            inputConnectionOnCreateInputConnection = new R.b(inputConnectionOnCreateInputConnection, new F0.r(this, 9));
        }
        return this.mAppCompatEmojiEditTextHelper.c(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zA = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && AbstractC0561e0.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zA = AbstractC3938F.a(dragEvent, this, activity);
            }
        }
        if (zA) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // M.B
    public C0562f onReceiveContent(C0562f c0562f) {
        return this.mDefaultOnReceiveContentListener.a(this, c0562f);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i7) {
        InterfaceC0556c iVar;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 31 || AbstractC0561e0.g(this) == null || !(i7 == 16908322 || i7 == 16908337)) {
            return super.onTextContextMenuItem(i7);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i9 >= 31) {
                iVar = new A4.i(primaryClip, 1);
            } else {
                C0558d c0558d = new C0558d();
                c0558d.f5505b = primaryClip;
                c0558d.f5506c = 1;
                iVar = c0558d;
            }
            iVar.b(i7 == 16908322 ? 0 : 1);
            AbstractC0561e0.k(this, iVar.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.f(i7);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(P4.f.O(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        this.mAppCompatEmojiEditTextHelper.d(z3);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.mAppCompatEmojiEditTextHelper.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.l(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.g(context, i7);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        V v10;
        if (Build.VERSION.SDK_INT >= 28 || (v10 = this.mTextClassifierHelper) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            v10.f34656b = textClassifier;
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
