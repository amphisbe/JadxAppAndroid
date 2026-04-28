package com.bytedance.sdk.openadsdk.core.QgL.pc;

import com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy;
import com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends pc {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final ZAy f18499pc;
    private final List<ed> ZAy = Collections.synchronizedList(new ArrayList());
    private int ed = 1;
    private int JXf = 1;

    public interface ed extends ZAy.InterfaceC0044ZAy {
        void ZAy(int i7, int i9);
    }

    public JXf() {
        ZAy zAy = new ZAy();
        this.f18499pc = zAy;
        super.ZAy(zAy);
        ZAy(500);
    }

    public static /* synthetic */ int ZAy(JXf jXf) {
        int i7 = jXf.JXf;
        jXf.JXf = i7 + 1;
        return i7;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc
    public long NJ() {
        return super.NJ() * ((long) this.ed);
    }

    public int VN() {
        return this.JXf;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc
    public long uLe() {
        long jULe = super.uLe();
        return this.ed == 1 ? jULe : (((long) (this.JXf - 1)) * super.NJ()) + jULe;
    }

    public class ZAy implements ZAy.InterfaceC0044ZAy {
        private ZAy() {
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void JXf(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).JXf(zAy);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            JXf.ZAy(JXf.this);
            if (JXf.this.JXf > JXf.this.ed) {
                Iterator it = JXf.this.ZAy.iterator();
                while (it.hasNext()) {
                    ((ed) it.next()).ZAy(zAy);
                }
            } else {
                Iterator it2 = JXf.this.ZAy.iterator();
                while (it2.hasNext()) {
                    ((ed) it2.next()).ZAy(JXf.this.JXf, JXf.this.ed);
                }
                JXf.this.JEb();
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ed(zAy);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void pc(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).pc(zAy);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ys(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ys(zAy);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ed(zAy, i7);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, long j) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ZAy(zAy, j);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy zAy2) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ZAy(zAy, zAy2);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, boolean z3) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ZAy(zAy, z3);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7, int i9) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ZAy(zAy, i7, i9);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7, int i9, int i10) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ZAy(zAy, i7, i9, i10);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, int i7) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ZAy(zAy, i7);
            }
        }

        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.InterfaceC0044ZAy
        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy zAy, long j, long j9) {
            Iterator it = JXf.this.ZAy.iterator();
            while (it.hasNext()) {
                ((ed) it.next()).ZAy(zAy, j, j9);
            }
        }
    }

    public void JXf(int i7) {
        this.ed = Math.max(1, i7);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.pc
    public void ZAy(ZAy.InterfaceC0044ZAy interfaceC0044ZAy) {
        if (!(interfaceC0044ZAy instanceof ed)) {
            super.ZAy(interfaceC0044ZAy);
        } else {
            if (this.ZAy.contains(interfaceC0044ZAy)) {
                return;
            }
            this.ZAy.add((ed) interfaceC0044ZAy);
        }
    }
}
