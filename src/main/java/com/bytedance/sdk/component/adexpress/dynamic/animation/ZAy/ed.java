package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.SEt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ed implements SEt {
    List<pc> ZAy = new ArrayList();

    public ed(View view, List<com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy> list) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy> it = list.iterator();
        while (it.hasNext()) {
            pc pcVarZAy = JXf.ZAy().ZAy(view, it.next());
            if (pcVarZAy != null) {
                this.ZAy.add(pcVarZAy);
            }
        }
    }

    public void ZAy() {
        Iterator<pc> it = this.ZAy.iterator();
        while (it.hasNext()) {
            try {
                it.next().JXf();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.SEt
    public void ed() {
        Iterator<pc> it = this.ZAy.iterator();
        while (it.hasNext()) {
            try {
                it.next().ed();
            } catch (Exception unused) {
            }
        }
    }
}
