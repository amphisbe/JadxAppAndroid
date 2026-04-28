package l;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import m.MenuC3872C;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC3833b f34057b;

    public g(Context context, AbstractC3833b abstractC3833b) {
        this.f34056a = context;
        this.f34057b = abstractC3833b;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f34057b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f34057b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuC3872C(this.f34056a, this.f34057b.c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f34057b.d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f34057b.f();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f34057b.f34042a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f34057b.g();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f34057b.f34043b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f34057b.h();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f34057b.i();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f34057b.j(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f34057b.l(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f34057b.f34042a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f34057b.n(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z3) {
        this.f34057b.o(z3);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i7) {
        this.f34057b.k(i7);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i7) {
        this.f34057b.m(i7);
    }
}
