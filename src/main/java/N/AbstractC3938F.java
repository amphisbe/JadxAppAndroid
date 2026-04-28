package n;

import M.AbstractC0561e0;
import M.C0558d;
import M.InterfaceC0556c;
import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: renamed from: n.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3938F {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC0556c iVar;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                iVar = new A4.i(clipData, 3);
            } else {
                C0558d c0558d = new C0558d();
                c0558d.f5505b = clipData;
                c0558d.f5506c = 3;
                iVar = c0558d;
            }
            AbstractC0561e0.k(textView, iVar.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC0556c iVar;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            iVar = new A4.i(clipData, 3);
        } else {
            C0558d c0558d = new C0558d();
            c0558d.f5505b = clipData;
            c0558d.f5506c = 3;
            iVar = c0558d;
        }
        AbstractC0561e0.k(view, iVar.build());
        return true;
    }
}
