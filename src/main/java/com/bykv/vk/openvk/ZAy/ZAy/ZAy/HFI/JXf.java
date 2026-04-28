package com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ys implements SurfaceHolder.Callback, ed {
    private static final ArrayList<HFI> JXf = new ArrayList<>();
    private WeakReference<ZAy> ZAy;
    private HFI ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ed.ZAy f16637pc;

    public JXf(Context context) {
        super(context);
        ZAy();
    }

    private void ZAy() {
        HFI hfi = new HFI(this);
        this.ed = hfi;
        JXf.add(hfi);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed
    public View getView() {
        return this;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
    }

    public void setWindowVisibilityChangedListener(ed.ZAy zAy) {
        this.f16637pc = zAy;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i9, int i10) {
        WeakReference<ZAy> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().ZAy(surfaceHolder, i7, i9, i10);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<ZAy> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().ZAy(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference<ZAy> weakReference = this.ZAy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ZAy.get().ed(surfaceHolder);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed
    public void ZAy(ZAy zAy) {
        this.ZAy = new WeakReference<>(zAy);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator<HFI> it = JXf.iterator();
        while (it.hasNext()) {
            HFI next = it.next();
            if (next != null && next.ZAy() == null) {
                holder.removeCallback(next);
                it.remove();
            }
        }
        holder.addCallback(this.ed);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed
    public void ZAy(int i7, int i9) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i9;
        layoutParams.width = i7;
        setLayoutParams(layoutParams);
    }
}
