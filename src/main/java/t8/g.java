package t8;

import Za.O;
import com.lxj.xpopup.widget.SmartDragLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements SmartDragLayout.OnCloseListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f37490a;

    public g(h hVar) {
        this.f37490a = hVar;
    }

    @Override // com.lxj.xpopup.widget.SmartDragLayout.OnCloseListener
    public final void onClose() {
        S3.b bVar;
        h hVar = this.f37490a;
        hVar.getClass();
        O o9 = hVar.f37475a;
        if (o9 != null && (bVar = (S3.b) o9.f8952g) != null) {
            bVar.g(hVar);
        }
        hVar.e();
    }

    @Override // com.lxj.xpopup.widget.SmartDragLayout.OnCloseListener
    public final void onDrag(int i7, float f5, boolean z3) {
        h hVar = this.f37490a;
        O o9 = hVar.f37475a;
        if (o9 == null) {
            return;
        }
        S3.b bVar = (S3.b) o9.f8952g;
        if (bVar != null) {
            bVar.getClass();
        }
        if (((Boolean) hVar.f37475a.f8951f).booleanValue()) {
            hVar.f37475a.getClass();
            s8.f fVar = hVar.f37477c;
            hVar.setBackgroundColor(((Integer) fVar.f37276e.evaluate(f5, 0, Integer.valueOf(fVar.f37277f))).intValue());
        }
    }

    @Override // com.lxj.xpopup.widget.SmartDragLayout.OnCloseListener
    public final void onOpen() {
    }
}
