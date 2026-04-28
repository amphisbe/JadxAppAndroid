package C0;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class F extends AbstractC0351c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DatagramPacket f653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DatagramSocket f655i;
    public MulticastSocket j;
    public InetAddress k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f656l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f657m;

    public F() {
        super(true);
        this.f651e = 8000;
        byte[] bArr = new byte[2000];
        this.f652f = bArr;
        this.f653g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // C0.j
    public final long a(m mVar) throws u {
        Uri uri = mVar.f687a;
        this.f654h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f654h.getPort();
        e();
        try {
            this.k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.k, port);
            if (this.k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.j = multicastSocket;
                multicastSocket.joinGroup(this.k);
                this.f655i = this.j;
            } else {
                this.f655i = new DatagramSocket(inetSocketAddress);
            }
            this.f655i.setSoTimeout(this.f651e);
            this.f656l = true;
            f(mVar);
            return -1L;
        } catch (IOException e2) {
            throw new u(e2, 2001);
        } catch (SecurityException e10) {
            throw new u(e10, 2006);
        }
    }

    @Override // C0.j
    public final void close() {
        this.f654h = null;
        MulticastSocket multicastSocket = this.j;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.k;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.j = null;
        }
        DatagramSocket datagramSocket = this.f655i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f655i = null;
        }
        this.k = null;
        this.f657m = 0;
        if (this.f656l) {
            this.f656l = false;
            d();
        }
    }

    @Override // C0.j
    public final Uri getUri() {
        return this.f654h;
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) throws u {
        if (i9 == 0) {
            return 0;
        }
        int i10 = this.f657m;
        DatagramPacket datagramPacket = this.f653g;
        if (i10 == 0) {
            try {
                DatagramSocket datagramSocket = this.f655i;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f657m = length;
                c(length);
            } catch (SocketTimeoutException e2) {
                throw new u(e2, 2002);
            } catch (IOException e10) {
                throw new u(e10, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i11 = this.f657m;
        int iMin = Math.min(i11, i9);
        System.arraycopy(this.f652f, length2 - i11, bArr, i7, iMin);
        this.f657m -= iMin;
        return iMin;
    }
}
