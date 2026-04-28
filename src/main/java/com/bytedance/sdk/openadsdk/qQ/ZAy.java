package com.bytedance.sdk.openadsdk.qQ;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.ed.ZAy.HFI;
import com.bytedance.sdk.component.ed.ZAy.JEb;
import com.bytedance.sdk.component.ed.ZAy.JXf;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.TH;
import com.bytedance.sdk.component.ed.ZAy.bzE;
import com.bytedance.sdk.component.ed.ZAy.par;
import com.bytedance.sdk.component.ed.ZAy.ys;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy implements INetWork {
    protected par ZAy;
    protected par ed;

    public ZAy() {
        par.ZAy zAy = new par.ZAy();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.ZAy = zAy.ZAy(10L, timeUnit).ed(10L, timeUnit).JXf(10L, timeUnit).ZAy();
        this.ed = new par.ZAy().ZAy(10L, timeUnit).ed(30L, timeUnit).JXf(30L, timeUnit).ZAy();
    }

    private Map<String, String> ZAy(HFI hfi) {
        if (hfi == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i7 = 0; i7 < hfi.ZAy(); i7++) {
            map.put(hfi.ZAy(i7), hfi.ed(i7));
        }
        return map;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        bzE bzeEd = this.ZAy.ZAy(new QgL.ZAy().ZAy().ed(str).ZAy("gecko").ed()).ed();
        return new Response(ZAy(bzeEd.qQ()), bzeEd.JXf() == 200 ? bzeEd.HFI().ed() : null, bzeEd.JXf(), bzeEd.ys());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        ys.ZAy zAy = new ys.ZAy();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                zAy.ZAy((String) pair.first, (String) pair.second);
            }
        }
        bzE bzeEd = this.ZAy.ZAy(new QgL.ZAy().ed(str).ZAy((TH) zAy.ZAy()).ZAy("gecko").ed()).ed();
        return new Response(ZAy(bzeEd.qQ()), bzeEd.JXf() == 200 ? bzeEd.HFI().ed() : null, bzeEd.JXf(), bzeEd.ys());
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0044: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:12:0x0044 */
    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Exception {
        Exception e2;
        Closeable closeable;
        Closeable closeable2 = null;
        int i7 = 0;
        try {
            try {
                try {
                    bzE bzeEd = this.ed.ZAy(new QgL.ZAy().ZAy().ZAy("gecko").ed(str).ed()).ed();
                    int iJXf = bzeEd.JXf();
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(bzeEd.HFI().JXf());
                        try {
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i9 = bufferedInputStream.read(bArr, 0, 2048);
                                if (i9 == -1) {
                                    CloseableUtils.close(bufferedInputStream);
                                    return;
                                }
                                bufferOutputStream.write(bArr, 0, i9);
                            }
                        } catch (Exception e10) {
                            e2 = e10;
                            i7 = iJXf;
                            throw new RuntimeException("downloadFile failed, code: " + i7 + ", url:" + str + ", caused by:" + e2.getMessage(), e2);
                        }
                    } catch (Exception e11) {
                        e2 = e11;
                    }
                } catch (Throwable th) {
                    th = th;
                    CloseableUtils.close(closeable2);
                    throw th;
                }
            } catch (Exception e12) {
                e2 = e12;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable2 = closeable;
            CloseableUtils.close(closeable2);
            throw th;
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void syncDoGet(final String str) {
        this.ZAy.ZAy(new QgL.ZAy().ZAy().ed(str).ZAy("gecko").ed()).ZAy(new JXf() { // from class: com.bytedance.sdk.openadsdk.qQ.ZAy.1
            @Override // com.bytedance.sdk.component.ed.ZAy.JXf
            public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar, bzE bze) throws IOException {
            }

            @Override // com.bytedance.sdk.component.ed.ZAy.JXf
            public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar, IOException iOException) {
            }
        });
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        bzE bzeEd = this.ZAy.ZAy(new QgL.ZAy().ed(str).ZAy(TH.ZAy(JEb.ZAy("application/json; charset=utf-8"), str2)).ZAy("gecko").ed()).ed();
        return new Response(ZAy(bzeEd.qQ()), bzeEd.JXf() == 200 ? bzeEd.HFI().ed() : null, bzeEd.JXf(), bzeEd.ys());
    }
}
