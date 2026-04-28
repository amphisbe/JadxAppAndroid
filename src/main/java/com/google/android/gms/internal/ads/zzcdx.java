package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.Objects;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
final class zzcdx extends SSLSocketFactory {
    final SSLSocketFactory zza;
    final /* synthetic */ zzcdy zzb;

    public zzcdx(zzcdy zzcdyVar) {
        Objects.requireNonNull(zzcdyVar);
        this.zzb = zzcdyVar;
        this.zza = (SSLSocketFactory) SSLSocketFactory.getDefault();
    }

    private final Socket zza(Socket socket) throws SocketException {
        zzcdy zzcdyVar = this.zzb;
        if (zzcdyVar.zzq > 0) {
            socket.setReceiveBufferSize(zzcdyVar.zzq);
        }
        zzcdyVar.zzr.add(socket);
        return socket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i7) throws IOException {
        Socket socketCreateSocket = this.zza.createSocket(str, i7);
        zza(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.zza.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.zza.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i7, InetAddress inetAddress, int i9) throws IOException {
        Socket socketCreateSocket = this.zza.createSocket(str, i7, inetAddress, i9);
        zza(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i7) throws IOException {
        Socket socketCreateSocket = this.zza.createSocket(inetAddress, i7);
        zza(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i7, InetAddress inetAddress2, int i9) throws IOException {
        Socket socketCreateSocket = this.zza.createSocket(inetAddress, i7, inetAddress2, i9);
        zza(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i7, boolean z3) throws IOException {
        Socket socketCreateSocket = this.zza.createSocket(socket, str, i7, z3);
        zza(socketCreateSocket);
        return socketCreateSocket;
    }
}
