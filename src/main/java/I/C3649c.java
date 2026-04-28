package i;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: i.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3649c implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3652f f33002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3650d f33003b;

    public C3649c(C3650d c3650d, C3652f c3652f) {
        this.f33003b = c3650d;
        this.f33002a = c3652f;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        C3650d c3650d = this.f33003b;
        DialogInterface.OnClickListener onClickListener = c3650d.f33016o;
        C3652f c3652f = this.f33002a;
        onClickListener.onClick(c3652f.f33027b, i7);
        if (c3650d.f33018q) {
            return;
        }
        c3652f.f33027b.dismiss();
    }
}
