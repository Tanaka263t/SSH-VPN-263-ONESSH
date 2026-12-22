package com.jcraft.jsch;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.BaseTSD;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.platform.win32.WinUser;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class PageantConnector implements AgentConnector {
    private static final long AGENT_COPYDATA_ID = 2152616122L;
    private static final int AGENT_MAX_MSGLEN = 262144;
    private final Kernel32 kernel32;
    private final User32 user32;

    public PageantConnector() throws AgentProxyException {
        if (!Util.getSystemProperty("os.name", "").startsWith("Windows")) {
            throw new AgentProxyException("PageantConnector only available on Windows.");
        }
        try {
            this.user32 = User32.INSTANCE;
            this.kernel32 = Kernel32.INSTANCE;
        } catch (NoClassDefFoundError | UnsatisfiedLinkError e) {
            throw new AgentProxyException(e.toString(), e);
        }
    }

    public static WinUser.COPYDATASTRUCT createCDS(String str) {
        Memory memory = new Memory(str.length() + 1);
        memory.setString(0L, str, "US-ASCII");
        WinUser.COPYDATASTRUCT copydatastruct = new WinUser.COPYDATASTRUCT();
        copydatastruct.dwData = new BaseTSD.ULONG_PTR(AGENT_COPYDATA_ID);
        copydatastruct.cbData = (int) memory.size();
        copydatastruct.lpData = memory;
        copydatastruct.write();
        return copydatastruct;
    }

    @Override // com.jcraft.jsch.AgentConnector
    public String getName() {
        return "pageant";
    }

    @Override // com.jcraft.jsch.AgentConnector
    public boolean isAvailable() {
        return this.user32.FindWindow("Pageant", "Pageant") != null;
    }

    @Override // com.jcraft.jsch.AgentConnector
    public void query(Buffer buffer) throws Throwable {
        Throwable th;
        WinNT.HANDLE handleCreateFileMapping;
        if (buffer.getLength() > AGENT_MAX_MSGLEN) {
            throw new AgentProxyException("Query too large.");
        }
        WinDef.HWND hwndFindWindow = this.user32.FindWindow("Pageant", "Pageant");
        if (hwndFindWindow == null) {
            throw new AgentProxyException("Pageant is not runnning.");
        }
        String str = String.format(Locale.ROOT, "PageantRequest%08x", Integer.valueOf(this.kernel32.GetCurrentThreadId()));
        try {
            handleCreateFileMapping = this.kernel32.CreateFileMapping(WinBase.INVALID_HANDLE_VALUE, (WinBase.SECURITY_ATTRIBUTES) null, 4, 0, AGENT_MAX_MSGLEN, str);
            try {
                if (handleCreateFileMapping == null || handleCreateFileMapping == WinBase.INVALID_HANDLE_VALUE) {
                    throw new AgentProxyException("Unable to create shared file mapping.");
                }
                Pointer pointerMapViewOfFile = this.kernel32.MapViewOfFile(handleCreateFileMapping, 2, 0, 0, 0);
                if (pointerMapViewOfFile == null) {
                    throw new AgentProxyException("Unable to create shared file mapping.");
                }
                pointerMapViewOfFile.write(0L, buffer.buffer, 0, buffer.getLength());
                WinUser.COPYDATASTRUCT copydatastructCreateCDS = createCDS(str);
                long jSendMessage = sendMessage(hwndFindWindow, copydatastructCreateCDS);
                long jLongValue = copydatastructCreateCDS.dwData.longValue();
                buffer.rewind();
                if (jSendMessage == 0) {
                    throw new AgentProxyException("User32.SendMessage() returned 0 with cds.dwData: " + Long.toHexString(jLongValue));
                }
                pointerMapViewOfFile.read(0L, buffer.buffer, 0, 4);
                int i = buffer.getInt();
                if (i <= 0 || i > 262140) {
                    throw new AgentProxyException("Illegal length: " + i);
                }
                buffer.rewind();
                buffer.checkFreeSize(i);
                pointerMapViewOfFile.read(4L, buffer.buffer, 0, i);
                this.kernel32.UnmapViewOfFile(pointerMapViewOfFile);
                this.kernel32.CloseHandle(handleCreateFileMapping);
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    this.kernel32.UnmapViewOfFile((Pointer) null);
                }
                if (handleCreateFileMapping != null) {
                    this.kernel32.CloseHandle(handleCreateFileMapping);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            handleCreateFileMapping = null;
        }
    }

    public long sendMessage(WinDef.HWND hwnd, WinUser.COPYDATASTRUCT copydatastruct) {
        return this.user32.SendMessage(hwnd, 74, (WinDef.WPARAM) null, new WinDef.LPARAM(Pointer.nativeValue(copydatastruct.getPointer()))).longValue();
    }
}
