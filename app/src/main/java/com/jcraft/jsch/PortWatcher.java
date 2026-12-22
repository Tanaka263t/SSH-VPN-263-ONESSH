package com.jcraft.jsch;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
class PortWatcher {
    private static InetAddress anyLocalAddress;
    private static Vector<PortWatcher> pool = new Vector<>();
    InetAddress boundaddress;
    int connectTimeout = 0;
    String host;
    int lport;
    int rport;
    Session session;
    private String socketPath;
    ServerSocket ss;
    Runnable thread;

    static {
        anyLocalAddress = null;
        try {
            anyLocalAddress = InetAddress.getByName("0.0.0.0");
        } catch (UnknownHostException unused) {
        }
    }

    public PortWatcher(Session session, String str, int i, String str2, int i2, ServerSocketFactory serverSocketFactory) throws JSchException {
        this.session = session;
        this.lport = i;
        this.host = str2;
        this.rport = i2;
        bindLocalPort(str, i, serverSocketFactory);
    }

    public static PortWatcher addPort(Session session, String str, int i, String str2, int i2, ServerSocketFactory serverSocketFactory) {
        String strNormalize = normalize(str);
        if (getPort(session, strNormalize, i) == null) {
            PortWatcher portWatcher = new PortWatcher(session, strNormalize, i, str2, i2, serverSocketFactory);
            pool.addElement(portWatcher);
            return portWatcher;
        }
        throw new JSchException("PortForwardingL: local port " + strNormalize + ":" + i + " is already registered.");
    }

    public static PortWatcher addSocket(Session session, String str, int i, String str2, ServerSocketFactory serverSocketFactory) {
        String strNormalize = normalize(str);
        if (getPort(session, strNormalize, i) == null) {
            PortWatcher portWatcher = new PortWatcher(session, strNormalize, i, str2, serverSocketFactory);
            pool.addElement(portWatcher);
            return portWatcher;
        }
        throw new JSchException("PortForwardingL: local port " + strNormalize + ":" + i + " is already registered.");
    }

    private void bindLocalPort(String str, int i, ServerSocketFactory serverSocketFactory) throws JSchException {
        int localPort;
        try {
            InetAddress byName = InetAddress.getByName(str);
            this.boundaddress = byName;
            ServerSocket serverSocket = serverSocketFactory == null ? new ServerSocket(i, 0, this.boundaddress) : serverSocketFactory.createServerSocket(i, 0, byName);
            this.ss = serverSocket;
            if (i != 0 || (localPort = serverSocket.getLocalPort()) == -1) {
                return;
            }
            this.lport = localPort;
        } catch (Exception e) {
            throw new JSchException("PortForwardingL: local port " + str + ":" + i + " cannot be bound.", e);
        }
    }

    public static void delPort(Session session) {
        synchronized (pool) {
            try {
                PortWatcher[] portWatcherArr = new PortWatcher[pool.size()];
                int i = 0;
                for (int i2 = 0; i2 < pool.size(); i2++) {
                    PortWatcher portWatcherElementAt = pool.elementAt(i2);
                    if (portWatcherElementAt.session == session) {
                        portWatcherElementAt.delete();
                        portWatcherArr[i] = portWatcherElementAt;
                        i++;
                    }
                }
                for (int i3 = 0; i3 < i; i3++) {
                    pool.removeElement(portWatcherArr[i3]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static PortWatcher getPort(Session session, String str, int i) throws JSchException {
        try {
            InetAddress byName = InetAddress.getByName(str);
            synchronized (pool) {
                for (int i2 = 0; i2 < pool.size(); i2++) {
                    try {
                        PortWatcher portWatcherElementAt = pool.elementAt(i2);
                        if (portWatcherElementAt.session == session && portWatcherElementAt.lport == i) {
                            InetAddress inetAddress = anyLocalAddress;
                            if (inetAddress == null || !portWatcherElementAt.boundaddress.equals(inetAddress)) {
                                if (portWatcherElementAt.boundaddress.equals(byName)) {
                                }
                            }
                            return portWatcherElementAt;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            }
        } catch (UnknownHostException e) {
            throw new JSchException("PortForwardingL: invalid address " + str + " specified.", e);
        }
    }

    public static String[] getPortForwarding(Session session) {
        int i;
        Vector vector = new Vector();
        synchronized (pool) {
            for (int i2 = 0; i2 < pool.size(); i2++) {
                try {
                    PortWatcher portWatcherElementAt = pool.elementAt(i2);
                    if (portWatcherElementAt.session == session) {
                        vector.addElement(portWatcherElementAt.lport + ":" + portWatcherElementAt.host + ":" + portWatcherElementAt.rport);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String[] strArr = new String[vector.size()];
        for (i = 0; i < vector.size(); i++) {
            strArr[i] = (String) vector.elementAt(i);
        }
        return strArr;
    }

    private static String normalize(String str) {
        if (str == null) {
            return str;
        }
        if (str.length() == 0 || str.equals("*")) {
            return "0.0.0.0";
        }
        return str.equals("localhost") ? "127.0.0.1" : str;
    }

    public void delete() {
        this.thread = null;
        try {
            ServerSocket serverSocket = this.ss;
            if (serverSocket != null) {
                serverSocket.close();
            }
            this.ss = null;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.jcraft.jsch.Session] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.jcraft.jsch.Session] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.jcraft.jsch.Channel, com.jcraft.jsch.ChannelDirectTCPIP] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.jcraft.jsch.ChannelDirectTCPIP] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.jcraft.jsch.Channel, com.jcraft.jsch.ChannelDirectStreamLocal, com.jcraft.jsch.ChannelDirectTCPIP] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class tmw3g7.w888ba$agw53h
	at tmw3g7.w888ba.v3uzmn(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:17)
	at k46qp3.vk34n7.mye8t4(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:3)
	at jp2pm4.mye8t4.ur5k65(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:14)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:102)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:74)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:21)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:1)
	at bnppd2.aq9rv5.apply(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:44)
	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-20b36cc53e56ac6c05e92693c494911c7bdce3bf1de5318e82ea312317f45adb:32)
     */
    public void run() {
        ?? channelDirectTCPIP;
        this.thread = new a(this, 3);
        while (this.thread != null) {
            try {
                Socket socketAccept = this.ss.accept();
                socketAccept.setTcpNoDelay(true);
                InputStream inputStream = socketAccept.getInputStream();
                OutputStream outputStream = socketAccept.getOutputStream();
                String str = this.socketPath;
                if (str == null || str.length() <= 0) {
                    channelDirectTCPIP = new ChannelDirectTCPIP();
                    channelDirectTCPIP.setSession(this.session);
                    channelDirectTCPIP.init();
                    channelDirectTCPIP.setInputStream(inputStream);
                    channelDirectTCPIP.setOutputStream(outputStream);
                    this.session.addChannel(channelDirectTCPIP);
                    channelDirectTCPIP.setHost(this.host);
                    channelDirectTCPIP.setPort(this.rport);
                    channelDirectTCPIP.setOrgIPAddress(socketAccept.getInetAddress().getHostAddress());
                    channelDirectTCPIP.setOrgPort(socketAccept.getPort());
                } else {
                    channelDirectTCPIP = new ChannelDirectStreamLocal();
                    channelDirectTCPIP.setSession(this.session);
                    channelDirectTCPIP.init();
                    channelDirectTCPIP.setInputStream(inputStream);
                    channelDirectTCPIP.setOutputStream(outputStream);
                    this.session.addChannel(channelDirectTCPIP);
                    channelDirectTCPIP.setSocketPath(this.socketPath);
                    channelDirectTCPIP.setOrgIPAddress(socketAccept.getInetAddress().getHostAddress());
                    channelDirectTCPIP.setOrgPort(socketAccept.getPort());
                }
                channelDirectTCPIP.connect(this.connectTimeout);
            } catch (Exception unused) {
            }
        }
        delete();
    }

    public void setConnectTimeout(int i) {
        this.connectTimeout = i;
    }

    public PortWatcher(Session session, String str, int i, String str2, ServerSocketFactory serverSocketFactory) throws JSchException {
        this.session = session;
        this.lport = i;
        this.socketPath = str2;
        bindLocalPort(str, i, serverSocketFactory);
    }

    public static void delPort(Session session, String str, int i) {
        String strNormalize = normalize(str);
        PortWatcher port = getPort(session, strNormalize, i);
        if (port != null) {
            port.delete();
            pool.removeElement(port);
            return;
        }
        throw new JSchException("PortForwardingL: local port " + strNormalize + ":" + i + " is not registered.");
    }
}
