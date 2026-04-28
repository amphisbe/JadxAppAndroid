package p0;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q extends SpannableStringBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f35809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f35810b;

    public q(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f35810b = new ArrayList();
        L.f.d(cls, "watcherClass cannot be null");
        this.f35809a = cls;
    }

    public final void a() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f35810b;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((p) arrayList.get(i7)).f35808b.incrementAndGet();
            i7++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final void b() {
        e();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f35810b;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((p) arrayList.get(i7)).onTextChanged(this, 0, length(), length());
            i7++;
        }
    }

    public final p c(Object obj) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f35810b;
            if (i7 >= arrayList.size()) {
                return null;
            }
            p pVar = (p) arrayList.get(i7);
            if (pVar.f35807a == obj) {
                return pVar;
            }
            i7++;
        }
    }

    public final boolean d(Object obj) {
        if (obj != null) {
            if (this.f35809a == obj.getClass()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i7, int i9) {
        super.delete(i7, i9);
        return this;
    }

    public final void e() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f35810b;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((p) arrayList.get(i7)).f35808b.decrementAndGet();
            i7++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        p pVarC;
        if (d(obj) && (pVarC = c(obj)) != null) {
            obj = pVarC;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        p pVarC;
        if (d(obj) && (pVarC = c(obj)) != null) {
            obj = pVarC;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        p pVarC;
        if (d(obj) && (pVarC = c(obj)) != null) {
            obj = pVarC;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i7, int i9, Class cls) {
        if (this.f35809a != cls) {
            return super.getSpans(i7, i9, cls);
        }
        p[] pVarArr = (p[]) super.getSpans(i7, i9, p.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, pVarArr.length);
        for (int i10 = 0; i10 < pVarArr.length; i10++) {
            objArr[i10] = pVarArr[i10].f35807a;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i7, CharSequence charSequence) {
        super.insert(i7, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i7, int i9, Class cls) {
        if (cls == null || this.f35809a == cls) {
            cls = p.class;
        }
        return super.nextSpanTransition(i7, i9, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        p pVarC;
        if (d(obj)) {
            pVarC = c(obj);
            if (pVarC != null) {
                obj = pVarC;
            }
        } else {
            pVarC = null;
        }
        super.removeSpan(obj);
        if (pVarC != null) {
            this.f35810b.remove(pVarC);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i7, int i9, CharSequence charSequence) {
        replace(i7, i9, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i7, int i9, int i10) {
        if (d(obj)) {
            p pVar = new p(obj);
            this.f35810b.add(pVar);
            obj = pVar;
        }
        super.setSpan(obj, i7, i9, i10);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i7, int i9) {
        return new q(this.f35809a, this, i7, i9);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i7, int i9) {
        super.delete(i7, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i7, CharSequence charSequence) {
        super.insert(i7, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i7, int i9, CharSequence charSequence, int i10, int i11) {
        replace(i7, i9, charSequence, i10, i11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i7, CharSequence charSequence, int i9, int i10) {
        super.insert(i7, charSequence, i9, i10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i7, int i9, CharSequence charSequence) {
        a();
        super.replace(i7, i9, charSequence);
        e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c5) {
        super.append(c5);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i7, CharSequence charSequence, int i9, int i10) {
        super.insert(i7, charSequence, i9, i10);
        return this;
    }

    public q(Class cls, q qVar, int i7, int i9) {
        super(qVar, i7, i9);
        this.f35810b = new ArrayList();
        L.f.d(cls, "watcherClass cannot be null");
        this.f35809a = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c5) {
        super.append(c5);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c5) {
        super.append(c5);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i7, int i9, CharSequence charSequence, int i10, int i11) {
        a();
        super.replace(i7, i9, charSequence, i10, i11);
        e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i7, int i9) {
        super.append(charSequence, i7, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i7, int i9) {
        super.append(charSequence, i7, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i7, int i9) {
        super.append(charSequence, i7, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i7) {
        super.append(charSequence, obj, i7);
        return this;
    }
}
