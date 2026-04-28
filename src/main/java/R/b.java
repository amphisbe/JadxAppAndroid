package R;

import A4.i;
import F0.r;
import M.AbstractC0561e0;
import M.C0558d;
import M.InterfaceC0556c;
import R1.q;
import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import n.C3994v;

/* JADX INFO: loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f6785a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InputConnection inputConnection, r rVar) {
        super(inputConnection, false);
        this.f6785a = rVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i7, Bundle bundle) {
        Bundle bundle2;
        InterfaceC0556c iVar;
        q qVar = inputContentInfo == null ? null : new q(new i(inputContentInfo, 22), 29);
        r rVar = this.f6785a;
        if ((i7 & 1) != 0) {
            try {
                ((InputContentInfo) ((i) qVar.f6940b).f153b).requestPermission();
                InputContentInfo inputContentInfo2 = (InputContentInfo) ((i) qVar.f6940b).f153b;
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo2);
            } catch (Exception e2) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e2);
            }
        } else {
            bundle2 = bundle;
        }
        ClipDescription description = ((InputContentInfo) ((i) qVar.f6940b).f153b).getDescription();
        i iVar2 = (i) qVar.f6940b;
        ClipData clipData = new ClipData(description, new ClipData.Item(((InputContentInfo) iVar2.f153b).getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            iVar = new i(clipData, 2);
        } else {
            C0558d c0558d = new C0558d();
            c0558d.f5505b = clipData;
            c0558d.f5506c = 2;
            iVar = c0558d;
        }
        iVar.a(((InputContentInfo) iVar2.f153b).getLinkUri());
        iVar.setExtras(bundle2);
        if (AbstractC0561e0.k((C3994v) rVar.f2839b, iVar.build()) == null) {
            return true;
        }
        return super.commitContent(inputContentInfo, i7, bundle);
    }
}
