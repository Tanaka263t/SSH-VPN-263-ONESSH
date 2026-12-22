package com.jcraft.jsch;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class ChannelSftp extends ChannelSession {
    public static final int APPEND = 2;
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 32768;
    private static final int LOCAL_WINDOW_SIZE_MAX = 2097152;
    private static final int MAX_MSG_LENGTH = 262144;
    public static final int OVERWRITE = 0;
    public static final int RESUME = 1;
    private static final int SSH_FILEXFER_ATTR_ACMODTIME = 8;
    private static final int SSH_FILEXFER_ATTR_EXTENDED = Integer.MIN_VALUE;
    private static final int SSH_FILEXFER_ATTR_PERMISSIONS = 4;
    private static final int SSH_FILEXFER_ATTR_SIZE = 1;
    private static final int SSH_FILEXFER_ATTR_UIDGID = 2;
    private static final int SSH_FXF_APPEND = 4;
    private static final int SSH_FXF_CREAT = 8;
    private static final int SSH_FXF_EXCL = 32;
    private static final int SSH_FXF_READ = 1;
    private static final int SSH_FXF_TRUNC = 16;
    private static final int SSH_FXF_WRITE = 2;
    private static final byte SSH_FXP_ATTRS = 105;
    private static final byte SSH_FXP_CLOSE = 4;
    private static final byte SSH_FXP_DATA = 103;
    private static final byte SSH_FXP_EXTENDED = -56;
    private static final byte SSH_FXP_EXTENDED_REPLY = -55;
    private static final byte SSH_FXP_FSETSTAT = 10;
    private static final byte SSH_FXP_FSTAT = 8;
    private static final byte SSH_FXP_HANDLE = 102;
    private static final byte SSH_FXP_INIT = 1;
    private static final byte SSH_FXP_LSTAT = 7;
    private static final byte SSH_FXP_MKDIR = 14;
    private static final byte SSH_FXP_NAME = 104;
    private static final byte SSH_FXP_OPEN = 3;
    private static final byte SSH_FXP_OPENDIR = 11;
    private static final byte SSH_FXP_READ = 5;
    private static final byte SSH_FXP_READDIR = 12;
    private static final byte SSH_FXP_READLINK = 19;
    private static final byte SSH_FXP_REALPATH = 16;
    private static final byte SSH_FXP_REMOVE = 13;
    private static final byte SSH_FXP_RENAME = 18;
    private static final byte SSH_FXP_RMDIR = 15;
    private static final byte SSH_FXP_SETSTAT = 9;
    private static final byte SSH_FXP_STAT = 17;
    private static final byte SSH_FXP_STATUS = 101;
    private static final byte SSH_FXP_SYMLINK = 20;
    private static final byte SSH_FXP_VERSION = 2;
    private static final byte SSH_FXP_WRITE = 6;
    public static final int SSH_FX_BAD_MESSAGE = 5;
    public static final int SSH_FX_CONNECTION_LOST = 7;
    public static final int SSH_FX_EOF = 1;
    public static final int SSH_FX_FAILURE = 4;
    public static final int SSH_FX_NO_CONNECTION = 6;
    public static final int SSH_FX_NO_SUCH_FILE = 2;
    public static final int SSH_FX_OK = 0;
    public static final int SSH_FX_OP_UNSUPPORTED = 8;
    public static final int SSH_FX_PERMISSION_DENIED = 3;
    private static final String file_separator = File.separator;
    private static final char file_separatorc;
    private static boolean fs_is_bs;
    private Buffer buf;
    private String cwd;
    private String home;
    private String lcwd;
    private Buffer obuf;
    private Packet opacket;
    private Packet packet;
    private boolean interactive = false;
    private int seq = 1;
    private int[] ackid = new int[1];
    private int client_version = 3;
    private int server_version = 3;
    private String version = String.valueOf(3);
    private Hashtable<String, String> extensions = null;
    private InputStream io_in = null;
    private boolean extension_posix_rename = false;
    private boolean extension_statvfs = false;
    private boolean extension_hardlink = false;
    private Charset fEncoding = StandardCharsets.UTF_8;
    private boolean fEncoding_is_utf8 = true;
    private boolean useWriteFlushWorkaround = true;
    private RequestQueue rq = new RequestQueue(16);

    public static class Header {
        int length;
        int rid;
        int type;
    }

    public static class LsEntry implements Comparable<LsEntry> {
        private SftpATTRS attrs;
        private String filename;
        private String longname;

        public LsEntry(String str, String str2, SftpATTRS sftpATTRS) {
            setFilename(str);
            setLongname(str2);
            setAttrs(sftpATTRS);
        }

        @Override // java.lang.Comparable
        public int compareTo(LsEntry lsEntry) {
            return this.filename.compareTo(lsEntry.getFilename());
        }

        public SftpATTRS getAttrs() {
            return this.attrs;
        }

        public String getFilename() {
            return this.filename;
        }

        public String getLongname() {
            return this.longname;
        }

        public void setAttrs(SftpATTRS sftpATTRS) {
            this.attrs = sftpATTRS;
        }

        public void setFilename(String str) {
            this.filename = str;
        }

        public void setLongname(String str) {
            this.longname = str;
        }

        public String toString() {
            return this.longname;
        }
    }

    public interface LsEntrySelector {
        public static final int BREAK = 1;
        public static final int CONTINUE = 0;

        int select(LsEntry lsEntry);
    }

    public class RequestQueue {
        int count;
        int head;
        Request[] rrq;

        public class OutOfOrderException extends Exception {
            private static final long serialVersionUID = -1;
            long offset;

            public OutOfOrderException(long j) {
                this.offset = j;
            }
        }

        public class Request {
            int id;
            long length;
            long offset;

            public Request() {
            }
        }

        public RequestQueue(int i) {
            this.rrq = null;
            this.rrq = new Request[i];
            int i2 = 0;
            while (true) {
                Request[] requestArr = this.rrq;
                if (i2 >= requestArr.length) {
                    init();
                    return;
                } else {
                    requestArr[i2] = new Request();
                    i2++;
                }
            }
        }

        public void add(int i, long j, int i2) {
            int i3 = this.count;
            if (i3 == 0) {
                this.head = 0;
            }
            int length = this.head + i3;
            Request[] requestArr = this.rrq;
            if (length >= requestArr.length) {
                length -= requestArr.length;
            }
            Request request = requestArr[length];
            request.id = i;
            request.offset = j;
            request.length = i2;
            this.count = i3 + 1;
        }

        public void cancel(Header header, Buffer buffer) throws IOException {
            int i = this.count;
            for (int i2 = 0; i2 < i; i2++) {
                header = ChannelSftp.this.header(buffer, header);
                int i3 = header.length;
                int i4 = 0;
                while (true) {
                    Request[] requestArr = this.rrq;
                    if (i4 >= requestArr.length) {
                        break;
                    }
                    Request request = requestArr[i4];
                    if (request.id == header.rid) {
                        request.id = 0;
                        break;
                    }
                    i4++;
                }
                ChannelSftp.this.skip(i3);
            }
            init();
        }

        public int count() {
            return this.count;
        }

        public Request get(int i) throws OutOfOrderException, SftpException {
            this.count--;
            int i2 = this.head;
            int i3 = i2 + 1;
            this.head = i3;
            Request[] requestArr = this.rrq;
            if (i3 == requestArr.length) {
                this.head = 0;
            }
            Request request = requestArr[i2];
            if (request.id == i) {
                request.id = 0;
                return request;
            }
            long offset = getOffset();
            int i4 = 0;
            while (true) {
                Request[] requestArr2 = this.rrq;
                if (i4 >= requestArr2.length) {
                    throw new SftpException(4, "RequestQueue: unknown request id " + i);
                }
                Request request2 = requestArr2[i4];
                if (request2.id == i) {
                    request2.id = 0;
                    throw new OutOfOrderException(offset);
                }
                i4++;
            }
        }

        public long getOffset() {
            long j = Long.MAX_VALUE;
            int i = 0;
            while (true) {
                Request[] requestArr = this.rrq;
                if (i >= requestArr.length) {
                    return j;
                }
                Request request = requestArr[i];
                if (request.id != 0) {
                    long j2 = request.offset;
                    if (j > j2) {
                        j = j2;
                    }
                }
                i++;
            }
        }

        public void init() {
            this.count = 0;
            this.head = 0;
        }

        public int size() {
            return this.rrq.length;
        }
    }

    static {
        char c = File.separatorChar;
        file_separatorc = c;
        fs_is_bs = ((byte) c) == 92;
    }

    public ChannelSftp() {
        this.lwsize_max = LOCAL_WINDOW_SIZE_MAX;
        this.lwsize = LOCAL_WINDOW_SIZE_MAX;
        this.lmpsize = LOCAL_MAXIMUM_PACKET_SIZE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:59:0x011c */
    /* JADX WARN: Code duplicated, block: B:62:0x0127 */
    /* JADX WARN: Code duplicated, block: B:63:0x014d */
    /* JADX WARN: Code duplicated, block: B:66:0x0158 */
    /* JADX WARN: Code duplicated, block: B:67:0x015b */
    /* JADX WARN: Code duplicated, block: B:85:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:86:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:91:0x0118 */
    private void _get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor, int i, long j) throws SftpException {
        int i2;
        int i3;
        int i4;
        long j2;
        byte[] bArr;
        int length;
        int i5;
        int i6 = 4;
        try {
            sendOPENR(Util.str2byte(str, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            int i9 = 101;
            if (i8 != 101 && i8 != 102) {
                throw new SftpException(4, "");
            }
            if (i8 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            int i10 = 1;
            long j3 = i == 1 ? j : 0L;
            this.rq.init();
            int length2 = this.buf.buffer.length - 13;
            if (this.server_version == 0) {
                length2 = 1024;
            }
            long j4 = j3;
            int i11 = length2;
            int i12 = 1;
            loop0: while (true) {
                if (this.rq.count() < i12) {
                    sendREAD(string, j4, i11, this.rq);
                    j4 += (long) i11;
                    i12 = i12;
                } else {
                    int i13 = i12;
                    header = header(this.buf, header);
                    int i14 = header.length;
                    int i15 = header.type;
                    try {
                        RequestQueue.Request request = this.rq.get(header.rid);
                        if (i15 != i9) {
                            if (i15 != 103) {
                                this.buf.rewind();
                                fill(this.buf.buffer, 0, i6);
                                i2 = this.buf.getInt();
                                i3 = (i14 - 4) - i2;
                                i4 = i2;
                                while (true) {
                                    if (i4 > 0) {
                                        bArr = this.buf.buffer;
                                        if (i4 > bArr.length) {
                                            length = bArr.length;
                                        } else {
                                            length = i4;
                                        }
                                        i5 = this.io_in.read(bArr, 0, length);
                                        if (i5 < 0) {
                                            outputStream.write(this.buf.buffer, 0, i5);
                                            long j5 = i5;
                                            i4 -= i5;
                                            if (sftpProgressMonitor == null) {
                                            }
                                        }
                                    } else {
                                        if (i3 > 0) {
                                            skip(i3);
                                        }
                                        j2 = i2;
                                        if (j2 < request.length) {
                                            this.rq.cancel(header, this.buf);
                                            sendREAD(string, request.offset + j2, (int) (request.length - j2), this.rq);
                                            j4 = request.offset + request.length;
                                        }
                                        if (i13 < this.rq.size()) {
                                            i12 = i13 + 1;
                                        } else {
                                            i12 = i13;
                                        }
                                        i6 = 4;
                                        i9 = 101;
                                        i10 = 1;
                                    }
                                }
                            }
                            break;
                            break;
                        }
                        fill(this.buf, i14);
                        int i16 = this.buf.getInt();
                        if (i16 != i10) {
                            throwStatusError(this.buf, i16);
                            if (i15 != 103) {
                                this.buf.rewind();
                                fill(this.buf.buffer, 0, i6);
                                i2 = this.buf.getInt();
                                i3 = (i14 - 4) - i2;
                                i4 = i2;
                                while (true) {
                                    if (i4 > 0) {
                                        bArr = this.buf.buffer;
                                        if (i4 > bArr.length) {
                                            length = bArr.length;
                                        } else {
                                            length = i4;
                                        }
                                        i5 = this.io_in.read(bArr, 0, length);
                                        if (i5 < 0) {
                                            outputStream.write(this.buf.buffer, 0, i5);
                                            long j6 = i5;
                                            i4 -= i5;
                                            if (sftpProgressMonitor == null && !sftpProgressMonitor.count(j6)) {
                                                skip(i4);
                                                if (i3 <= 0) {
                                                    break loop0;
                                                }
                                                skip(i3);
                                                break loop0;
                                            }
                                        }
                                    } else {
                                        if (i3 > 0) {
                                            skip(i3);
                                        }
                                        j2 = i2;
                                        if (j2 < request.length) {
                                            this.rq.cancel(header, this.buf);
                                            sendREAD(string, request.offset + j2, (int) (request.length - j2), this.rq);
                                            j4 = request.offset + request.length;
                                        }
                                        if (i13 < this.rq.size()) {
                                            i12 = i13 + 1;
                                        } else {
                                            i12 = i13;
                                        }
                                        i6 = 4;
                                        i9 = 101;
                                        i10 = 1;
                                    }
                                }
                            }
                        }
                        break;
                    } catch (RequestQueue.OutOfOrderException e) {
                        j4 = e.offset;
                        skip(header.length);
                        this.rq.cancel(header, this.buf);
                        i12 = i13;
                    }
                }
            }
            outputStream.flush();
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.end();
            }
            this.rq.cancel(header, this.buf);
            _sendCLOSE(string, header);
        } catch (Exception e2) {
            if (!(e2 instanceof SftpException)) {
                throw new SftpException(4, e2.toString(), e2);
            }
            throw ((SftpException) e2);
        }
    }

    private SftpATTRS _lstat(String str) throws SftpException {
        try {
            sendLSTAT(Util.str2byte(str, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 == 105) {
                return SftpATTRS.getATTR(this.buf);
            }
            if (i2 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    private byte[] _realpath(String str) throws SftpException, IOException, JSchException {
        sendREALPATH(Util.str2byte(str, this.fEncoding));
        Header header = header(this.buf, new Header());
        int i = header.length;
        int i2 = header.type;
        fill(this.buf, i);
        if (i2 != 101 && i2 != 104) {
            throw new SftpException(4, "");
        }
        if (i2 == 101) {
            throwStatusError(this.buf, this.buf.getInt());
        }
        int i3 = this.buf.getInt();
        byte[] string = null;
        while (true) {
            int i4 = i3 - 1;
            if (i3 <= 0) {
                return string;
            }
            string = this.buf.getString();
            if (this.server_version <= 3) {
                this.buf.getString();
            }
            SftpATTRS.getATTR(this.buf);
            i3 = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean _sendCLOSE(byte[] bArr, Header header) throws IOException, JSchException {
        sendCLOSE(bArr);
        return checkStatus(null, header);
    }

    private void _setStat(String str, SftpATTRS sftpATTRS) throws SftpException {
        try {
            sendSETSTAT(Util.str2byte(str, this.fEncoding), sftpATTRS);
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 != 101) {
                throw new SftpException(4, "");
            }
            int i3 = this.buf.getInt();
            if (i3 != 0) {
                throwStatusError(this.buf, i3);
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    private SftpATTRS _stat(String str) {
        return _stat(Util.str2byte(str, this.fEncoding));
    }

    private SftpStatVFS _statVFS(String str) {
        return _statVFS(Util.str2byte(str, this.fEncoding));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkStatus(int[] iArr, Header header) throws SftpException, IOException {
        Header header2 = header(this.buf, header);
        int i = header2.length;
        int i2 = header2.type;
        if (iArr != null) {
            iArr[0] = header2.rid;
        }
        fill(this.buf, i);
        if (i2 != 101) {
            throw new SftpException(4, "");
        }
        int i3 = this.buf.getInt();
        if (i3 == 0) {
            return true;
        }
        throwStatusError(this.buf, i3);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int fill(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i;
        while (i2 > 0) {
            int i4 = this.io_in.read(bArr, i3, i2);
            if (i4 <= 0) {
                throw new IOException("inputstream is closed");
            }
            i3 += i4;
            i2 -= i4;
        }
        return i3 - i;
    }

    private String getCwd() {
        if (this.cwd == null) {
            this.cwd = getHome();
        }
        return this.cwd;
    }

    private Vector<String> glob_local(String str) {
        byte[] bArr;
        Vector<String> vector = new Vector<>();
        byte[] bArrStr2byte = Util.str2byte(str, StandardCharsets.UTF_8);
        int length = bArrStr2byte.length - 1;
        while (length >= 0) {
            byte b = bArrStr2byte[length];
            if (b == 42 || b == 63) {
                if (fs_is_bs || length <= 0 || bArrStr2byte[length - 1] != 92) {
                    break;
                }
                int i = length - 1;
                if (i <= 0 || bArrStr2byte[length - 2] != 92) {
                    length = i;
                    break;
                }
                length -= 3;
            } else {
                length--;
            }
        }
        if (length < 0) {
            if (!fs_is_bs) {
                str = Util.unquote(str);
            }
            vector.addElement(str);
            return vector;
        }
        while (length >= 0) {
            byte b2 = bArrStr2byte[length];
            if (b2 == file_separatorc || (fs_is_bs && b2 == 47)) {
                break;
            }
            length--;
        }
        if (length < 0) {
            if (!fs_is_bs) {
                str = Util.unquote(str);
            }
            vector.addElement(str);
            return vector;
        }
        if (length == 0) {
            bArr = new byte[]{(byte) file_separatorc};
        } else {
            bArr = new byte[length];
            System.arraycopy(bArrStr2byte, 0, bArr, 0, length);
        }
        int length2 = (bArrStr2byte.length - length) - 1;
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArrStr2byte, length + 1, bArr2, 0, length2);
        try {
            String[] list = new File(Util.byte2str(bArr, StandardCharsets.UTF_8)).list();
            String str2 = Util.byte2str(bArr) + file_separator;
            for (int i2 = 0; i2 < list.length; i2++) {
                if (Util.glob(bArr2, Util.str2byte(list[i2], StandardCharsets.UTF_8))) {
                    vector.addElement(str2 + list[i2]);
                }
            }
        } catch (Exception unused) {
        }
        return vector;
    }

    private Vector<String> glob_remote(String str) throws SftpException, IOException, JSchException {
        byte[] bArrStr2byte;
        String strByte2str;
        String strUnquote;
        Vector<String> vector = new Vector<>();
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf < 0) {
            strUnquote = Util.unquote(str);
        } else {
            int i = 0;
            String strSubstring = str.substring(0, iLastIndexOf == 0 ? 1 : iLastIndexOf);
            String strSubstring2 = str.substring(iLastIndexOf + 1);
            String strUnquote2 = Util.unquote(strSubstring);
            byte[][] bArr = new byte[1][];
            if (isPattern(strSubstring2, bArr)) {
                byte[] bArr2 = bArr[0];
                sendOPENDIR(Util.str2byte(strUnquote2, this.fEncoding));
                Header header = header(this.buf, new Header());
                int i2 = header.length;
                int i3 = header.type;
                fill(this.buf, i2);
                int i4 = 4;
                int i5 = 101;
                if (i3 != 101 && i3 != 102) {
                    throw new SftpException(4, "");
                }
                if (i3 == 101) {
                    throwStatusError(this.buf, this.buf.getInt());
                }
                byte[] string = this.buf.getString();
                String strConcat = null;
                while (true) {
                    sendREADDIR(string);
                    header = header(this.buf, header);
                    int i6 = header.length;
                    int i7 = header.type;
                    if (i7 != i5 && i7 != 104) {
                        throw new SftpException(i4, "");
                    }
                    if (i7 == i5) {
                        fill(this.buf, i6);
                        if (_sendCLOSE(string, header)) {
                            return vector;
                        }
                        return null;
                    }
                    this.buf.rewind();
                    fill(this.buf.buffer, i, i4);
                    int i8 = i6 - 4;
                    this.buf.reset();
                    for (int i9 = this.buf.getInt(); i9 > 0; i9--) {
                        if (i8 > 0) {
                            this.buf.shift();
                            Buffer buffer = this.buf;
                            byte[] bArr3 = buffer.buffer;
                            int length = bArr3.length;
                            int i10 = buffer.index;
                            int i11 = this.io_in.read(bArr3, i10, length > i10 + i8 ? i8 : bArr3.length - i10);
                            if (i11 <= 0) {
                                break;
                            }
                            this.buf.index += i11;
                            i8 -= i11;
                        }
                        byte[] string2 = this.buf.getString();
                        if (this.server_version <= 3) {
                            this.buf.getString();
                        }
                        SftpATTRS.getATTR(this.buf);
                        if (this.fEncoding_is_utf8) {
                            bArrStr2byte = string2;
                            strByte2str = null;
                        } else {
                            strByte2str = Util.byte2str(string2, this.fEncoding);
                            bArrStr2byte = Util.str2byte(strByte2str, StandardCharsets.UTF_8);
                        }
                        if (Util.glob(bArr2, bArrStr2byte)) {
                            if (strByte2str == null) {
                                strByte2str = Util.byte2str(string2, this.fEncoding);
                            }
                            if (strConcat == null) {
                                strConcat = !strUnquote2.endsWith("/") ? strUnquote2.concat("/") : strUnquote2;
                            }
                            vector.addElement(strConcat + strByte2str);
                        }
                    }
                    i = 0;
                    i4 = 4;
                    i5 = 101;
                }
            } else {
                if (!strUnquote2.equals("/")) {
                    strUnquote2 = strUnquote2.concat("/");
                }
                strUnquote = strUnquote2 + Util.unquote(strSubstring2);
            }
        }
        vector.addElement(strUnquote);
        return vector;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Header header(Buffer buffer, Header header) throws IOException {
        buffer.rewind();
        fill(buffer.buffer, 0, 9);
        header.length = buffer.getInt() - 5;
        header.type = buffer.getByte() & 255;
        header.rid = buffer.getInt();
        return header;
    }

    private static boolean isLocalAbsolutePath(String str) {
        return new File(str).isAbsolute();
    }

    private boolean isPattern(String str) {
        return isPattern(str, null);
    }

    private boolean isRemoteDir(String str) {
        try {
            sendSTAT(Util.str2byte(str, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 != 105) {
                return false;
            }
            return SftpATTRS.getATTR(this.buf).isDir();
        } catch (Exception unused) {
            return false;
        }
    }

    private String isUnique(String str) throws SftpException, IOException, JSchException {
        Vector<String> vectorGlob_remote = glob_remote(str);
        if (vectorGlob_remote.size() == 1) {
            return vectorGlob_remote.elementAt(0);
        }
        throw new SftpException(4, str + " is not unique: " + vectorGlob_remote.toString());
    }

    private String localAbsolutePath(String str) {
        StringBuilder sb;
        if (isLocalAbsolutePath(str)) {
            return str;
        }
        String str2 = this.lcwd;
        String str3 = file_separator;
        if (str2.endsWith(str3)) {
            sb = new StringBuilder();
            str3 = this.lcwd;
        } else {
            sb = new StringBuilder();
            sb.append(this.lcwd);
        }
        sb.append(str3);
        sb.append(str);
        return sb.toString();
    }

    private void putHEAD(byte b, int i) {
        putHEAD(this.buf, b, i);
    }

    private void read(byte[] bArr, int i, int i2) throws SftpException, IOException {
        while (i2 > 0) {
            int i3 = this.io_in.read(bArr, i, i2);
            if (i3 <= 0) {
                throw new SftpException(4, "");
            }
            i += i3;
            i2 -= i3;
        }
    }

    private String remoteAbsolutePath(String str) {
        if (str.charAt(0) == '/') {
            return str;
        }
        String cwd = getCwd();
        if (cwd.endsWith("/")) {
            return cwd.concat(str);
        }
        return cwd + "/" + str;
    }

    private void sendCLOSE(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_CLOSE, bArr);
    }

    private void sendFSTAT(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_FSTAT, bArr);
    }

    private void sendHARDLINK(byte[] bArr, byte[] bArr2) throws IOException, JSchException {
        sendPacketPath((byte) 0, bArr, bArr2, "hardlink@openssh.com");
    }

    private void sendINIT() throws IOException, JSchException {
        this.packet.reset();
        putHEAD(SSH_FXP_INIT, 5);
        this.buf.putInt(3);
        getSession().write(this.packet, this, 9);
    }

    private void sendLSTAT(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_LSTAT, bArr);
    }

    private void sendMKDIR(byte[] bArr, SftpATTRS sftpATTRS) throws IOException, JSchException {
        this.packet.reset();
        putHEAD(SSH_FXP_MKDIR, bArr.length + 9 + (sftpATTRS != null ? sftpATTRS.length() : 4));
        Buffer buffer = this.buf;
        int i = this.seq;
        this.seq = i + 1;
        buffer.putInt(i);
        this.buf.putString(bArr);
        Buffer buffer2 = this.buf;
        if (sftpATTRS != null) {
            sftpATTRS.dump(buffer2);
        } else {
            buffer2.putInt(0);
        }
        getSession().write(this.packet, this, bArr.length + 9 + (sftpATTRS != null ? sftpATTRS.length() : 4) + 4);
    }

    private void sendOPEN(byte[] bArr, int i) throws IOException, JSchException {
        this.packet.reset();
        putHEAD(SSH_FXP_OPEN, bArr.length + 17);
        Buffer buffer = this.buf;
        int i2 = this.seq;
        this.seq = i2 + 1;
        buffer.putInt(i2);
        this.buf.putString(bArr);
        this.buf.putInt(i);
        this.buf.putInt(0);
        getSession().write(this.packet, this, bArr.length + 21);
    }

    private void sendOPENA(byte[] bArr) throws IOException, JSchException {
        sendOPEN(bArr, 10);
    }

    private void sendOPENDIR(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_OPENDIR, bArr);
    }

    private void sendOPENR(byte[] bArr) throws IOException, JSchException {
        sendOPEN(bArr, 1);
    }

    private void sendOPENW(byte[] bArr) throws IOException, JSchException {
        sendOPEN(bArr, 26);
    }

    private void sendPacketPath(byte b, byte[] bArr) throws IOException, JSchException {
        sendPacketPath(b, bArr, (String) null);
    }

    private void sendREAD(byte[] bArr, long j, int i) throws IOException, JSchException {
        sendREAD(bArr, j, i, null);
    }

    private void sendREADDIR(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_READDIR, bArr);
    }

    private void sendREADLINK(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_READLINK, bArr);
    }

    private void sendREALPATH(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_REALPATH, bArr);
    }

    private void sendREMOVE(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_REMOVE, bArr);
    }

    private void sendRENAME(byte[] bArr, byte[] bArr2) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_RENAME, bArr, bArr2, this.extension_posix_rename ? "posix-rename@openssh.com" : null);
    }

    private void sendRMDIR(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_RMDIR, bArr);
    }

    private void sendSETSTAT(byte[] bArr, SftpATTRS sftpATTRS) throws IOException, JSchException {
        this.packet.reset();
        putHEAD(SSH_FXP_SETSTAT, sftpATTRS.length() + bArr.length + 9);
        Buffer buffer = this.buf;
        int i = this.seq;
        this.seq = i + 1;
        buffer.putInt(i);
        this.buf.putString(bArr);
        sftpATTRS.dump(this.buf);
        getSession().write(this.packet, this, sftpATTRS.length() + bArr.length + 9 + 4);
    }

    private void sendSTAT(byte[] bArr) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_STAT, bArr);
    }

    private void sendSTATVFS(byte[] bArr) throws IOException, JSchException {
        sendPacketPath((byte) 0, bArr, "statvfs@openssh.com");
    }

    private void sendSYMLINK(byte[] bArr, byte[] bArr2) throws IOException, JSchException {
        sendPacketPath(SSH_FXP_SYMLINK, bArr, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int sendWRITE(byte[] bArr, long j, byte[] bArr2, int i, int i2) throws IOException, JSchException {
        this.opacket.reset();
        Session session = getSession();
        int bufferMargin = session.getBufferMargin();
        Buffer buffer = this.obuf;
        byte[] bArr3 = buffer.buffer;
        int length = bArr3.length;
        int i3 = buffer.index;
        if (length < i3 + 34 + bArr.length + i2 + bufferMargin) {
            i2 = bArr3.length - (((i3 + 34) + bArr.length) + bufferMargin);
        }
        putHEAD(buffer, SSH_FXP_WRITE, bArr.length + 21 + i2);
        Buffer buffer2 = this.obuf;
        int i4 = this.seq;
        this.seq = i4 + 1;
        buffer2.putInt(i4);
        this.obuf.putString(bArr);
        this.obuf.putLong(j);
        Buffer buffer3 = this.obuf;
        if (buffer3.buffer != bArr2) {
            buffer3.putString(bArr2, i, i2);
        } else {
            buffer3.putInt(i2);
            this.obuf.skip(i2);
        }
        session.write(this.opacket, this, bArr.length + 21 + i2 + 4);
        return i2;
    }

    private void setCwd(String str) {
        this.cwd = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void skip(long j) throws IOException {
        while (j > 0) {
            long jSkip = this.io_in.skip(j);
            if (jSkip <= 0) {
                return;
            } else {
                j -= jSkip;
            }
        }
    }

    private void throwStatusError(Buffer buffer, int i) throws SftpException {
        if (this.server_version >= 3 && buffer.getLength() >= 4) {
            throw new SftpException(i, Util.byte2str(buffer.getString(), StandardCharsets.UTF_8));
        }
        throw new SftpException(i, "Failure");
    }

    public void _put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor, int i) throws SftpException {
        long size;
        int i2;
        byte[] bArr;
        Header header;
        int i3;
        int i4;
        Header header2;
        InputStream inputStream2 = inputStream;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            byte[] bArrStr2byte = Util.str2byte(str, this.fEncoding);
            if (i == 1 || i == 2) {
                try {
                    size = _stat(bArrStr2byte).getSize();
                } catch (Exception unused) {
                    size = 0;
                }
            } else {
                size = 0;
            }
            if (i == 1 && size > 0 && inputStream2.skip(size) < size) {
                throw new SftpException(4, "failed to resume for " + str);
            }
            if (i == 0) {
                sendOPENW(bArrStr2byte);
            } else {
                sendOPENA(bArrStr2byte);
            }
            Header header3 = header(this.buf, new Header());
            int i5 = header3.length;
            int i6 = header3.type;
            fill(this.buf, i5);
            if (i6 != 101 && i6 != 102) {
                throw new SftpException(4, "invalid type=" + i6);
            }
            if (i6 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            int bufferMargin = this.session.getBufferMargin();
            long j = (i == 1 || i == 2) ? size : 0L;
            int i7 = this.seq;
            byte[] bArr2 = this.obuf.buffer;
            int length = string.length + 39;
            int length2 = (bArr2.length - length) - bufferMargin;
            int size2 = this.rq.size();
            int i8 = 0;
            while (true) {
                int i9 = length2;
                int i10 = length;
                int i11 = 0;
                while (true) {
                    int i12 = inputStream2.read(bArr2, i10, i9);
                    if (i12 > 0) {
                        i10 += i12;
                        i9 -= i12;
                        i11 += i12;
                    }
                    i2 = i11;
                    if (i9 <= 0 || i12 <= 0) {
                        break;
                        break;
                    }
                    i11 = i2;
                }
                if (i2 > 0) {
                    byte[] bArr3 = bArr2;
                    int length3 = length2;
                    int iSendWRITE = i2;
                    while (iSendWRITE > 0) {
                        int i13 = this.seq;
                        if (i13 - 1 == i7 || (i13 - i7) - i8 >= size2) {
                            while ((this.seq - i7) - i8 >= size2 && checkStatus(this.ackid, header3)) {
                                int i14 = this.ackid[0];
                                if (i7 > i14 || i14 > this.seq - 1) {
                                    i4 = size2;
                                    if (i14 != this.seq) {
                                        throw new SftpException(4, "ack error: startid=" + i7 + " seq=" + this.seq + " _ackid=" + i14);
                                    }
                                    header2 = header3;
                                    if (getSession().getLogger().isEnabled(3)) {
                                        getSession().getLogger().log(3, "ack error: startid=" + i7 + " seq=" + this.seq + " _ackid=" + i14);
                                    }
                                } else {
                                    i4 = size2;
                                    header2 = header3;
                                }
                                i8++;
                                size2 = i4;
                                header3 = header2;
                            }
                            i3 = size2;
                            header3 = header3;
                            i8 = i8;
                        } else {
                            i8 = i8;
                            i3 = size2;
                            header3 = header3;
                        }
                        byte[] bArr4 = string;
                        int i15 = i3;
                        iSendWRITE -= sendWRITE(string, j, bArr3, 0, iSendWRITE);
                        byte[] bArr5 = this.obuf.buffer;
                        if (bArr3 != bArr5) {
                            length3 = (bArr5.length - length) - bufferMargin;
                            bArr3 = bArr5;
                        }
                        size2 = i15;
                        string = bArr4;
                    }
                    bArr = string;
                    int i16 = size2;
                    header = header3;
                    long j2 = i2;
                    j += j2;
                    if (sftpProgressMonitor != null && !sftpProgressMonitor.count(j2)) {
                        break;
                    }
                    header3 = header;
                    string = bArr;
                    bArr2 = bArr3;
                    length2 = length3;
                    size2 = i16;
                    inputStream2 = inputStream;
                } else {
                    bArr = string;
                    header = header3;
                    break;
                }
            }
            int i17 = this.seq - i7;
            while (i17 > i8 && checkStatus(null, header)) {
                i8++;
            }
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.end();
            }
            _sendCLOSE(bArr, header);
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public void cd(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            byte[] bArr_realpath = _realpath(strIsUnique);
            SftpATTRS sftpATTRS_stat = _stat(bArr_realpath);
            if ((sftpATTRS_stat.getFlags() & 4) == 0) {
                throw new SftpException(4, "Can't change directory: " + strIsUnique);
            }
            if (sftpATTRS_stat.isDir()) {
                setCwd(Util.byte2str(bArr_realpath, this.fEncoding));
            } else {
                throw new SftpException(4, "Can't change directory: " + strIsUnique);
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public void chgrp(int i, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector<String> vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i2 = 0; i2 < size; i2++) {
                String strElementAt = vectorGlob_remote.elementAt(i2);
                SftpATTRS sftpATTRS_stat = _stat(strElementAt);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setUIDGID(sftpATTRS_stat.uid, i);
                _setStat(strElementAt, sftpATTRS_stat);
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public void chmod(int i, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector<String> vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i2 = 0; i2 < size; i2++) {
                String strElementAt = vectorGlob_remote.elementAt(i2);
                SftpATTRS sftpATTRS_stat = _stat(strElementAt);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setPERMISSIONS(i);
                _setStat(strElementAt, sftpATTRS_stat);
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public void chown(int i, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector<String> vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i2 = 0; i2 < size; i2++) {
                String strElementAt = vectorGlob_remote.elementAt(i2);
                SftpATTRS sftpATTRS_stat = _stat(strElementAt);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setUIDGID(i, sftpATTRS_stat.gid);
                _setStat(strElementAt, sftpATTRS_stat);
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    @Override // com.jcraft.jsch.Channel
    public void disconnect() {
        super.disconnect();
    }

    public void exit() {
        disconnect();
    }

    public InputStream get(String str) {
        return get(str, (SftpProgressMonitor) null, 0L);
    }

    public int getBulkRequests() {
        return this.rq.size();
    }

    public String getExtension(String str) {
        Hashtable<String, String> hashtable = this.extensions;
        if (hashtable == null) {
            return null;
        }
        return hashtable.get(str);
    }

    public String getHome() throws SftpException {
        if (this.home == null) {
            try {
                ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
                this.home = Util.byte2str(_realpath(""), this.fEncoding);
            } catch (Exception e) {
                if (e instanceof SftpException) {
                    throw ((SftpException) e);
                }
                throw new SftpException(4, e.toString(), e);
            }
        }
        return this.home;
    }

    public int getServerVersion() throws SftpException {
        if (isConnected()) {
            return this.server_version;
        }
        throw new SftpException(4, "The channel is not connected.");
    }

    public boolean getUseWriteFlushWorkaround() {
        return this.useWriteFlushWorkaround;
    }

    public void hardlink(String str, String str2) throws SftpException {
        if (!this.extension_hardlink) {
            throw new SftpException(8, "hardlink@openssh.com is not supported");
        }
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strRemoteAbsolutePath2 = remoteAbsolutePath(str2);
            String strIsUnique = isUnique(strRemoteAbsolutePath);
            if (str.charAt(0) != '/') {
                String cwd = getCwd();
                strIsUnique = strIsUnique.substring(cwd.length() + (!cwd.endsWith("/")));
            }
            if (isPattern(strRemoteAbsolutePath2)) {
                throw new SftpException(4, strRemoteAbsolutePath2);
            }
            sendHARDLINK(Util.str2byte(strIsUnique, this.fEncoding), Util.str2byte(Util.unquote(strRemoteAbsolutePath2), this.fEncoding));
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 != 101) {
                throw new SftpException(4, "");
            }
            int i3 = this.buf.getInt();
            if (i3 == 0) {
                return;
            }
            throwStatusError(this.buf, i3);
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    @Override // com.jcraft.jsch.Channel
    public void init() {
    }

    public void lcd(String str) throws SftpException {
        String strLocalAbsolutePath = localAbsolutePath(str);
        if (!new File(strLocalAbsolutePath).isDirectory()) {
            throw new SftpException(2, "No such directory");
        }
        try {
            strLocalAbsolutePath = new File(strLocalAbsolutePath).getCanonicalPath();
        } catch (Exception unused) {
        }
        this.lcwd = strLocalAbsolutePath;
    }

    public String lpwd() {
        return this.lcwd;
    }

    public Vector<LsEntry> ls(String str) throws SftpException {
        final Vector<LsEntry> vector = new Vector<>();
        ls(str, new LsEntrySelector() { // from class: com.jcraft.jsch.ChannelSftp.3
            @Override // com.jcraft.jsch.ChannelSftp.LsEntrySelector
            public int select(LsEntry lsEntry) {
                vector.addElement(lsEntry);
                return 0;
            }
        });
        return vector;
    }

    public SftpATTRS lstat(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _lstat(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    public void mkdir(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            sendMKDIR(Util.str2byte(remoteAbsolutePath(str), this.fEncoding), null);
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 != 101) {
                throw new SftpException(4, "");
            }
            int i3 = this.buf.getInt();
            if (i3 == 0) {
                return;
            }
            throwStatusError(this.buf, i3);
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public OutputStream put(String str) {
        return put(str, (SftpProgressMonitor) null, 0);
    }

    public String pwd() {
        return getCwd();
    }

    public void quit() {
        disconnect();
    }

    public String readlink(String str) throws SftpException {
        try {
            if (this.server_version < 3) {
                throw new SftpException(8, "The remote sshd is too old to support symlink operation.");
            }
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            sendREADLINK(Util.str2byte(isUnique(remoteAbsolutePath(str)), this.fEncoding));
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 != 101 && i2 != 104) {
                throw new SftpException(4, "");
            }
            byte[] string = null;
            if (i2 != 104) {
                throwStatusError(this.buf, this.buf.getInt());
                return null;
            }
            int i3 = this.buf.getInt();
            for (int i4 = 0; i4 < i3; i4++) {
                string = this.buf.getString();
                if (this.server_version <= 3) {
                    this.buf.getString();
                }
                SftpATTRS.getATTR(this.buf);
            }
            return Util.byte2str(string, this.fEncoding);
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    public String realpath(String str) throws SftpException {
        try {
            return Util.byte2str(_realpath(remoteAbsolutePath(str)), this.fEncoding);
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    public void rename(String str, String str2) throws SftpException {
        String strUnquote;
        if (this.server_version < 2) {
            throw new SftpException(8, "The remote sshd is too old to support rename operation.");
        }
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strRemoteAbsolutePath2 = remoteAbsolutePath(str2);
            String strIsUnique = isUnique(strRemoteAbsolutePath);
            Vector<String> vectorGlob_remote = glob_remote(strRemoteAbsolutePath2);
            int size = vectorGlob_remote.size();
            if (size >= 2) {
                throw new SftpException(4, vectorGlob_remote.toString());
            }
            if (size == 1) {
                strUnquote = vectorGlob_remote.elementAt(0);
            } else {
                if (isPattern(strRemoteAbsolutePath2)) {
                    throw new SftpException(4, strRemoteAbsolutePath2);
                }
                strUnquote = Util.unquote(strRemoteAbsolutePath2);
            }
            sendRENAME(Util.str2byte(strIsUnique, this.fEncoding), Util.str2byte(strUnquote, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 != 101) {
                throw new SftpException(4, "");
            }
            int i3 = this.buf.getInt();
            if (i3 == 0) {
                return;
            }
            throwStatusError(this.buf, i3);
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public void rm(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector<String> vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            Header header = new Header();
            for (int i = 0; i < size; i++) {
                sendREMOVE(Util.str2byte(vectorGlob_remote.elementAt(i), this.fEncoding));
                header = header(this.buf, header);
                int i2 = header.length;
                int i3 = header.type;
                fill(this.buf, i2);
                if (i3 != 101) {
                    throw new SftpException(4, "");
                }
                int i4 = this.buf.getInt();
                if (i4 != 0) {
                    throwStatusError(this.buf, i4);
                }
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public void rmdir(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector<String> vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            Header header = new Header();
            for (int i = 0; i < size; i++) {
                sendRMDIR(Util.str2byte(vectorGlob_remote.elementAt(i), this.fEncoding));
                header = header(this.buf, header);
                int i2 = header.length;
                int i3 = header.type;
                fill(this.buf, i2);
                if (i3 != 101) {
                    throw new SftpException(4, "");
                }
                int i4 = this.buf.getInt();
                if (i4 != 0) {
                    throwStatusError(this.buf, i4);
                }
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setAgentForwarding(boolean z) {
        super.setAgentForwarding(z);
    }

    public void setBulkRequests(int i) throws JSchException {
        if (i > 0) {
            this.rq = new RequestQueue(i);
            return;
        }
        throw new JSchException("setBulkRequests: " + i + " must be greater than 0.");
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setEnv(String str, String str2) {
        super.setEnv(str, str2);
    }

    @Deprecated
    public void setFilenameEncoding(String str) throws SftpException {
        try {
            setFilenameEncoding(Charset.forName(str));
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public void setMtime(String str, int i) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector<String> vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i2 = 0; i2 < size; i2++) {
                String strElementAt = vectorGlob_remote.elementAt(i2);
                SftpATTRS sftpATTRS_stat = _stat(strElementAt);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setACMODTIME(sftpATTRS_stat.getATime(), i);
                _setStat(strElementAt, sftpATTRS_stat);
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPty(boolean z) {
        super.setPty(z);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPtySize(int i, int i2, int i3, int i4) {
        super.setPtySize(i, i2, i3, i4);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPtyType(String str) {
        super.setPtyType(str);
    }

    public void setStat(String str, SftpATTRS sftpATTRS) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector<String> vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i = 0; i < size; i++) {
                _setStat(vectorGlob_remote.elementAt(i), sftpATTRS);
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setTerminalMode(byte[] bArr) {
        super.setTerminalMode(bArr);
    }

    public void setUseWriteFlushWorkaround(boolean z) {
        this.useWriteFlushWorkaround = z;
    }

    @Override // com.jcraft.jsch.ChannelSession, com.jcraft.jsch.Channel
    public /* bridge */ /* synthetic */ void setXForwarding(boolean z) {
        super.setXForwarding(z);
    }

    @Override // com.jcraft.jsch.Channel
    public void start() throws JSchException {
        try {
            PipedOutputStream pipedOutputStream = new PipedOutputStream();
            this.io.setOutputStream(pipedOutputStream);
            this.io.setInputStream(new Channel.MyPipedInputStream(pipedOutputStream, this.rq.size() * this.rmpsize));
            InputStream inputStream = this.io.in;
            this.io_in = inputStream;
            if (inputStream == null) {
                throw new JSchException("channel is down");
            }
            new RequestSftp().request(getSession(), this);
            Buffer buffer = new Buffer(this.lmpsize);
            this.buf = buffer;
            this.packet = new Packet(buffer);
            Buffer buffer2 = new Buffer(this.rmpsize);
            this.obuf = buffer2;
            this.opacket = new Packet(buffer2);
            sendINIT();
            Header header = header(this.buf, new Header());
            int length = header.length;
            if (length > MAX_MSG_LENGTH) {
                throw new SftpException(4, "Received message is too long: " + length);
            }
            this.server_version = header.rid;
            this.extensions = new Hashtable<>();
            if (length > 0) {
                fill(this.buf, length);
                while (length > 0) {
                    byte[] string = this.buf.getString();
                    int length2 = length - (string.length + 4);
                    byte[] string2 = this.buf.getString();
                    length = length2 - (string2.length + 4);
                    this.extensions.put(Util.byte2str(string), Util.byte2str(string2));
                }
            }
            if (this.extensions.get("posix-rename@openssh.com") != null && this.extensions.get("posix-rename@openssh.com").equals("1")) {
                this.extension_posix_rename = true;
            }
            if (this.extensions.get("statvfs@openssh.com") != null && this.extensions.get("statvfs@openssh.com").equals("2")) {
                this.extension_statvfs = true;
            }
            if (this.extensions.get("hardlink@openssh.com") != null && this.extensions.get("hardlink@openssh.com").equals("1")) {
                this.extension_hardlink = true;
            }
            this.lcwd = new File(".").getCanonicalPath();
        } catch (Exception e) {
            if (!(e instanceof JSchException)) {
                throw new JSchException(e.toString(), e);
            }
            throw ((JSchException) e);
        }
    }

    public SftpATTRS stat(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _stat(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    public SftpStatVFS statVFS(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _statVFS(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    public void symlink(String str, String str2) throws SftpException {
        if (this.server_version < 3) {
            throw new SftpException(8, "The remote sshd is too old to support symlink operation.");
        }
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strRemoteAbsolutePath2 = remoteAbsolutePath(str2);
            String strIsUnique = isUnique(strRemoteAbsolutePath);
            if (str.charAt(0) != '/') {
                String cwd = getCwd();
                strIsUnique = strIsUnique.substring(cwd.length() + (!cwd.endsWith("/")));
            }
            if (isPattern(strRemoteAbsolutePath2)) {
                throw new SftpException(4, strRemoteAbsolutePath2);
            }
            sendSYMLINK(Util.str2byte(strIsUnique, this.fEncoding), Util.str2byte(Util.unquote(strRemoteAbsolutePath2), this.fEncoding));
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 != 101) {
                throw new SftpException(4, "");
            }
            int i3 = this.buf.getInt();
            if (i3 == 0) {
                return;
            }
            throwStatusError(this.buf, i3);
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public String version() {
        return this.version;
    }

    private SftpATTRS _stat(byte[] bArr) throws SftpException {
        try {
            sendSTAT(bArr);
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 == 105) {
                return SftpATTRS.getATTR(this.buf);
            }
            if (i2 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    private SftpStatVFS _statVFS(byte[] bArr) throws SftpException {
        if (!this.extension_statvfs) {
            throw new SftpException(8, "statvfs@openssh.com is not supported");
        }
        try {
            sendSTATVFS(bArr);
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 == 201) {
                return SftpStatVFS.getStatVFS(this.buf);
            }
            if (i2 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fill(Buffer buffer, int i) throws IOException {
        buffer.reset();
        fill(buffer.buffer, 0, i);
        buffer.skip(i);
    }

    private boolean isPattern(String str, byte[][] bArr) {
        byte[] bArrStr2byte = Util.str2byte(str, StandardCharsets.UTF_8);
        if (bArr != null) {
            bArr[0] = bArrStr2byte;
        }
        return isPattern(bArrStr2byte);
    }

    private void putHEAD(Buffer buffer, byte b, int i) {
        buffer.putByte((byte) 94);
        buffer.putInt(this.recipient);
        buffer.putInt(i + 4);
        buffer.putInt(i);
        buffer.putByte(b);
    }

    private void sendPacketPath(byte b, byte[] bArr, String str) throws IOException, JSchException {
        this.packet.reset();
        int length = bArr.length + 9;
        if (str == null) {
            putHEAD(b, length);
            Buffer buffer = this.buf;
            int i = this.seq;
            this.seq = i + 1;
            buffer.putInt(i);
        } else {
            length += str.length() + 4;
            putHEAD(SSH_FXP_EXTENDED, length);
            Buffer buffer2 = this.buf;
            int i2 = this.seq;
            this.seq = i2 + 1;
            buffer2.putInt(i2);
            this.buf.putString(Util.str2byte(str));
        }
        this.buf.putString(bArr);
        getSession().write(this.packet, this, length + 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendREAD(byte[] bArr, long j, int i, RequestQueue requestQueue) throws IOException, JSchException {
        this.packet.reset();
        putHEAD(SSH_FXP_READ, bArr.length + 21);
        Buffer buffer = this.buf;
        int i2 = this.seq;
        this.seq = i2 + 1;
        buffer.putInt(i2);
        this.buf.putString(bArr);
        this.buf.putLong(j);
        this.buf.putInt(i);
        getSession().write(this.packet, this, bArr.length + 25);
        if (requestQueue != null) {
            requestQueue.add(this.seq - 1, j, i);
        }
    }

    @Deprecated
    public InputStream get(String str, int i) {
        return get(str, (SftpProgressMonitor) null, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    public void ls(String str, LsEntrySelector lsEntrySelector) throws SftpException {
        byte[] bArrUnquote;
        byte[] bArrStr2byte;
        String strByte2str;
        ?? Glob;
        String strByte2str2;
        String strByte2str3;
        ?? Array_equals;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            new Vector();
            int iLastIndexOf = strRemoteAbsolutePath.lastIndexOf(47);
            int i = 1;
            int i2 = 0;
            String strSubstring = strRemoteAbsolutePath.substring(0, iLastIndexOf == 0 ? 1 : iLastIndexOf);
            String strSubstring2 = strRemoteAbsolutePath.substring(iLastIndexOf + 1);
            String strUnquote = Util.unquote(strSubstring);
            byte[][] bArr = new byte[1][];
            boolean zIsPattern = isPattern(strSubstring2, bArr);
            if (zIsPattern) {
                bArrUnquote = bArr[0];
            } else {
                String strUnquote2 = Util.unquote(strRemoteAbsolutePath);
                if (_stat(strUnquote2).isDir()) {
                    strUnquote = strUnquote2;
                    bArrUnquote = null;
                } else {
                    bArrUnquote = this.fEncoding_is_utf8 ? Util.unquote(bArr[0]) : Util.str2byte(Util.unquote(strSubstring2), this.fEncoding);
                }
            }
            sendOPENDIR(Util.str2byte(strUnquote, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i3 = header.length;
            int i4 = header.type;
            fill(this.buf, i3);
            if (i4 != 101 && i4 != 102) {
                throw new SftpException(4, "");
            }
            if (i4 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            int iSelect = 0;
            while (iSelect == 0) {
                sendREADDIR(string);
                header = header(this.buf, header);
                int i5 = header.length;
                int i6 = header.type;
                if (i6 != 101 && i6 != 104) {
                    throw new SftpException(4, "");
                }
                if (i6 == 101) {
                    fill(this.buf, i5);
                    int i7 = this.buf.getInt();
                    if (i7 == i) {
                        break;
                    } else {
                        throwStatusError(this.buf, i7);
                    }
                }
                this.buf.rewind();
                fill(this.buf.buffer, i2, 4);
                int i8 = i5 - 4;
                int i9 = this.buf.getInt();
                this.buf.reset();
                while (i9 > 0) {
                    if (i8 > 0) {
                        this.buf.shift();
                        Buffer buffer = this.buf;
                        byte[] bArr2 = buffer.buffer;
                        int length = bArr2.length;
                        int i10 = buffer.index;
                        int iFill = fill(bArr2, i10, length > i10 + i8 ? i8 : bArr2.length - i10);
                        this.buf.index += iFill;
                        i8 -= iFill;
                    }
                    byte[] string2 = this.buf.getString();
                    byte[] string3 = this.server_version <= 3 ? this.buf.getString() : null;
                    SftpATTRS attr = SftpATTRS.getATTR(this.buf);
                    if (iSelect == i) {
                        i9--;
                    } else {
                        if (bArrUnquote == null) {
                            Array_equals = i;
                            strByte2str2 = null;
                            Glob = Array_equals;
                        } else if (zIsPattern) {
                            if (this.fEncoding_is_utf8) {
                                bArrStr2byte = string2;
                                strByte2str = null;
                            } else {
                                strByte2str = Util.byte2str(string2, this.fEncoding);
                                bArrStr2byte = Util.str2byte(strByte2str, StandardCharsets.UTF_8);
                            }
                            String str2 = strByte2str;
                            Glob = Util.glob(bArrUnquote, bArrStr2byte);
                            strByte2str2 = str2;
                        } else {
                            Array_equals = Util.array_equals(bArrUnquote, string2);
                            strByte2str2 = null;
                            Glob = Array_equals;
                        }
                        if (Glob != 0) {
                            if (strByte2str2 == null) {
                                strByte2str2 = Util.byte2str(string2, this.fEncoding);
                            }
                            if (string3 == null) {
                                strByte2str3 = attr.toString() + " " + strByte2str2;
                            } else {
                                strByte2str3 = Util.byte2str(string3, this.fEncoding);
                            }
                            iSelect = lsEntrySelector.select(new LsEntry(strByte2str2, strByte2str3, attr));
                        }
                        i9--;
                        i = 1;
                    }
                    i2 = 0;
                }
                i = 1;
            }
            _sendCLOSE(string, header);
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public OutputStream put(String str, int i) {
        return put(str, (SftpProgressMonitor) null, i);
    }

    @Override // com.jcraft.jsch.ChannelSession
    @Deprecated
    public /* bridge */ /* synthetic */ void setEnv(Hashtable hashtable) {
        super.setEnv(hashtable);
    }

    public void setFilenameEncoding(Charset charset) {
        this.fEncoding = charset;
        this.fEncoding_is_utf8 = charset.equals(StandardCharsets.UTF_8);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPtyType(String str, int i, int i2, int i3, int i4) {
        super.setPtyType(str, i, i2, i3, i4);
    }

    private boolean isPattern(byte[] bArr) {
        int i;
        int length = bArr.length;
        int i2 = 0;
        while (i2 < length) {
            byte b = bArr[i2];
            if (b == 42 || b == 63) {
                return true;
            }
            if (b == 92 && (i = i2 + 1) < length) {
                i2 = i;
            }
            i2++;
        }
        return false;
    }

    private void sendPacketPath(byte b, byte[] bArr, byte[] bArr2) throws IOException, JSchException {
        sendPacketPath(b, bArr, bArr2, null);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor) {
        return get(str, sftpProgressMonitor, 0L);
    }

    public OutputStream put(String str, SftpProgressMonitor sftpProgressMonitor, int i) {
        return put(str, sftpProgressMonitor, i, 0L);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setEnv(byte[] bArr, byte[] bArr2) {
        super.setEnv(bArr, bArr2);
    }

    private void sendPacketPath(byte b, byte[] bArr, byte[] bArr2, String str) throws IOException, JSchException {
        this.packet.reset();
        int length = bArr.length + 13 + bArr2.length;
        if (str == null) {
            putHEAD(b, length);
            Buffer buffer = this.buf;
            int i = this.seq;
            this.seq = i + 1;
            buffer.putInt(i);
        } else {
            length += str.length() + 4;
            putHEAD(SSH_FXP_EXTENDED, length);
            Buffer buffer2 = this.buf;
            int i2 = this.seq;
            this.seq = i2 + 1;
            buffer2.putInt(i2);
            this.buf.putString(Util.str2byte(str));
        }
        this.buf.putString(bArr);
        this.buf.putString(bArr2);
        getSession().write(this.packet, this, length + 4);
    }

    @Deprecated
    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor, int i) {
        return get(str, sftpProgressMonitor, 0L);
    }

    public OutputStream put(String str, final SftpProgressMonitor sftpProgressMonitor, int i, long j) throws SftpException {
        long size;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            if (isRemoteDir(strIsUnique)) {
                throw new SftpException(4, strIsUnique + " is a directory");
            }
            byte[] bArrStr2byte = Util.str2byte(strIsUnique, this.fEncoding);
            if (i == 1 || i == 2) {
                try {
                    size = _stat(bArrStr2byte).getSize();
                } catch (Exception unused) {
                    size = 0;
                }
            } else {
                size = 0;
            }
            long j2 = size;
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.init(0, "-", strIsUnique, -1L);
            }
            if (i == 0) {
                sendOPENW(bArrStr2byte);
            } else {
                sendOPENA(bArrStr2byte);
            }
            Header header = header(this.buf, new Header());
            int i2 = header.length;
            int i3 = header.type;
            fill(this.buf, i2);
            if (i3 != 101 && i3 != 102) {
                throw new SftpException(4, "");
            }
            if (i3 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            final byte[] string = this.buf.getString();
            final long[] jArr = {(i == 1 || i == 2) ? j + j2 : j};
            return new OutputStream() { // from class: com.jcraft.jsch.ChannelSftp.1
                private boolean init = true;
                private boolean isClosed = false;
                private int[] ackid = new int[1];
                private int startid = 0;
                private int _ackid = 0;
                private int ackcount = 0;
                private int writecount = 0;
                private Header header = new Header();
                byte[] _data = new byte[1];

                @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    if (this.isClosed) {
                        return;
                    }
                    flush();
                    SftpProgressMonitor sftpProgressMonitor2 = sftpProgressMonitor;
                    if (sftpProgressMonitor2 != null) {
                        sftpProgressMonitor2.end();
                    }
                    try {
                        ChannelSftp.this._sendCLOSE(string, this.header);
                        this.isClosed = true;
                    } catch (IOException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new IOException(e2.toString(), e2);
                    }
                }

                @Override // java.io.OutputStream, java.io.Flushable
                public void flush() throws IOException {
                    if (this.isClosed) {
                        throw new IOException("stream already closed");
                    }
                    if (this.init) {
                        return;
                    }
                    while (this.writecount > this.ackcount && ChannelSftp.this.checkStatus(null, this.header)) {
                        try {
                            this.ackcount++;
                        } catch (SftpException e) {
                            throw new IOException(e.toString(), e);
                        }
                    }
                }

                @Override // java.io.OutputStream
                public void write(int i4) throws IOException {
                    byte[] bArr = this._data;
                    bArr[0] = (byte) i4;
                    write(bArr, 0, 1);
                }

                @Override // java.io.OutputStream
                public void write(byte[] bArr) throws IOException {
                    write(bArr, 0, bArr.length);
                }

                @Override // java.io.OutputStream
                public void write(byte[] bArr, int i4, int i5) throws IOException {
                    if (this.init) {
                        this.startid = ChannelSftp.this.seq;
                        this._ackid = ChannelSftp.this.seq;
                        this.init = false;
                    }
                    if (this.isClosed) {
                        throw new IOException("stream already closed");
                    }
                    int i6 = i5;
                    while (i6 > 0) {
                        try {
                            if (ChannelSftp.this.useWriteFlushWorkaround && ChannelSftp.this.rwsize < string.length + 21 + i6 + 4) {
                                flush();
                            }
                            int iSendWRITE = ChannelSftp.this.sendWRITE(string, jArr[0], bArr, i4, i6);
                            this.writecount++;
                            long[] jArr2 = jArr;
                            jArr2[0] = jArr2[0] + ((long) iSendWRITE);
                            i4 += iSendWRITE;
                            i6 -= iSendWRITE;
                            if (ChannelSftp.this.seq - 1 == this.startid || ChannelSftp.this.io_in.available() >= 1024) {
                                while (ChannelSftp.this.io_in.available() > 0 && ChannelSftp.this.checkStatus(this.ackid, this.header)) {
                                    int i7 = this.ackid[0];
                                    this._ackid = i7;
                                    if (this.startid > i7 || i7 > ChannelSftp.this.seq - 1) {
                                        throw new SftpException(4, "");
                                    }
                                    this.ackcount++;
                                }
                            }
                        } catch (IOException e) {
                            throw e;
                        } catch (Exception e2) {
                            throw new IOException(e2.toString(), e2);
                        }
                    }
                    SftpProgressMonitor sftpProgressMonitor2 = sftpProgressMonitor;
                    if (sftpProgressMonitor2 != null && !sftpProgressMonitor2.count(i5)) {
                        close();
                        throw new IOException("canceled");
                    }
                }
            };
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor, long j) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            byte[] bArrStr2byte = Util.str2byte(strIsUnique, this.fEncoding);
            SftpATTRS sftpATTRS_stat = _stat(bArrStr2byte);
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.init(1, strIsUnique, "??", sftpATTRS_stat.getSize());
            }
            sendOPENR(bArrStr2byte);
            Header header = header(this.buf, new Header());
            int i = header.length;
            int i2 = header.type;
            fill(this.buf, i);
            if (i2 != 101 && i2 != 102) {
                throw new SftpException(4, "");
            }
            if (i2 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            this.rq.init();
            return new InputStream(j, sftpProgressMonitor, string) { // from class: com.jcraft.jsch.ChannelSftp.2
                long offset;
                long request_offset;
                final /* synthetic */ byte[] val$handle;
                final /* synthetic */ SftpProgressMonitor val$monitor;
                final /* synthetic */ long val$skip;
                boolean closed = false;
                int rest_length = 0;
                byte[] _data = new byte[1];
                byte[] rest_byte = new byte[1024];
                Header header = new Header();
                int request_max = 1;

                {
                    this.val$skip = j;
                    this.val$monitor = sftpProgressMonitor;
                    this.val$handle = string;
                    this.offset = j;
                    this.request_offset = this.offset;
                }

                @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    if (this.closed) {
                        return;
                    }
                    this.closed = true;
                    SftpProgressMonitor sftpProgressMonitor2 = this.val$monitor;
                    if (sftpProgressMonitor2 != null) {
                        sftpProgressMonitor2.end();
                    }
                    ChannelSftp.this.rq.cancel(this.header, ChannelSftp.this.buf);
                    try {
                        ChannelSftp.this._sendCLOSE(this.val$handle, this.header);
                    } catch (IOException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new IOException(e2.toString(), e2);
                    }
                }

                @Override // java.io.InputStream
                public int read() {
                    if (this.closed || read(this._data, 0, 1) == -1) {
                        return -1;
                    }
                    return this._data[0] & 255;
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr) {
                    if (this.closed) {
                        return -1;
                    }
                    return read(bArr, 0, bArr.length);
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr, int i3, int i4) throws IOException {
                    int length = i4;
                    if (this.closed) {
                        return -1;
                    }
                    bArr.getClass();
                    if (i3 < 0 || length < 0 || i3 + length > bArr.length) {
                        throw new IndexOutOfBoundsException();
                    }
                    int i5 = 0;
                    if (length == 0) {
                        return 0;
                    }
                    int i6 = this.rest_length;
                    if (i6 > 0) {
                        if (i6 <= length) {
                            length = i6;
                        }
                        System.arraycopy(this.rest_byte, 0, bArr, i3, length);
                        int i7 = this.rest_length;
                        if (length != i7) {
                            byte[] bArr2 = this.rest_byte;
                            System.arraycopy(bArr2, length, bArr2, 0, i7 - length);
                        }
                        SftpProgressMonitor sftpProgressMonitor2 = this.val$monitor;
                        if (sftpProgressMonitor2 == null || sftpProgressMonitor2.count(length)) {
                            this.rest_length -= length;
                            return length;
                        }
                        close();
                        return -1;
                    }
                    if (ChannelSftp.this.buf.buffer.length - 13 < length) {
                        length = ChannelSftp.this.buf.buffer.length - 13;
                    }
                    if (ChannelSftp.this.server_version == 0 && length > 1024) {
                        length = 1024;
                    }
                    ChannelSftp.this.rq.count();
                    int length2 = ChannelSftp.this.server_version != 0 ? ChannelSftp.this.buf.buffer.length - 13 : 1024;
                    while (ChannelSftp.this.rq.count() < this.request_max) {
                        try {
                            ChannelSftp channelSftp = ChannelSftp.this;
                            channelSftp.sendREAD(this.val$handle, this.request_offset, length2, channelSftp.rq);
                            this.request_offset += (long) length2;
                        } catch (Exception unused) {
                            throw new IOException("error");
                        }
                    }
                    ChannelSftp channelSftp2 = ChannelSftp.this;
                    Header header2 = channelSftp2.header(channelSftp2.buf, this.header);
                    this.header = header2;
                    this.rest_length = header2.length;
                    int i8 = header2.type;
                    int i9 = header2.rid;
                    try {
                        RequestQueue.Request request = ChannelSftp.this.rq.get(this.header.rid);
                        if (i8 != 101 && i8 != 103) {
                            throw new IOException("error");
                        }
                        if (i8 == 101) {
                            ChannelSftp channelSftp3 = ChannelSftp.this;
                            channelSftp3.fill(channelSftp3.buf, this.rest_length);
                            int i10 = ChannelSftp.this.buf.getInt();
                            this.rest_length = 0;
                            if (i10 != 1) {
                                throw new IOException("error");
                            }
                            close();
                            return -1;
                        }
                        ChannelSftp.this.buf.rewind();
                        ChannelSftp channelSftp4 = ChannelSftp.this;
                        channelSftp4.fill(channelSftp4.buf.buffer, 0, 4);
                        int i11 = ChannelSftp.this.buf.getInt();
                        int i12 = this.rest_length - 4;
                        this.rest_length = i12;
                        int i13 = i12 - i11;
                        long j2 = i11;
                        this.offset += j2;
                        if (i11 <= 0) {
                            return 0;
                        }
                        if (i11 <= length) {
                            length = i11;
                        }
                        int i14 = ChannelSftp.this.io_in.read(bArr, i3, length);
                        if (i14 < 0) {
                            return -1;
                        }
                        int i15 = i11 - i14;
                        this.rest_length = i15;
                        if (i15 > 0) {
                            if (this.rest_byte.length < i15) {
                                this.rest_byte = new byte[i15];
                            }
                            while (i15 > 0) {
                                int i16 = ChannelSftp.this.io_in.read(this.rest_byte, i5, i15);
                                if (i16 <= 0) {
                                    break;
                                }
                                i5 += i16;
                                i15 -= i16;
                            }
                        }
                        if (i13 > 0) {
                            ChannelSftp.this.io_in.skip(i13);
                        }
                        if (j2 < request.length) {
                            ChannelSftp.this.rq.cancel(this.header, ChannelSftp.this.buf);
                            try {
                                ChannelSftp channelSftp5 = ChannelSftp.this;
                                channelSftp5.sendREAD(this.val$handle, request.offset + j2, (int) (request.length - j2), channelSftp5.rq);
                                this.request_offset = request.offset + request.length;
                            } catch (Exception unused2) {
                                throw new IOException("error");
                            }
                        }
                        if (this.request_max < ChannelSftp.this.rq.size()) {
                            this.request_max++;
                        }
                        SftpProgressMonitor sftpProgressMonitor3 = this.val$monitor;
                        if (sftpProgressMonitor3 == null || sftpProgressMonitor3.count(i14)) {
                            return i14;
                        }
                        close();
                        return -1;
                    } catch (RequestQueue.OutOfOrderException e) {
                        this.request_offset = e.offset;
                        skip(this.header.length);
                        ChannelSftp.this.rq.cancel(this.header, ChannelSftp.this.buf);
                        return 0;
                    } catch (SftpException e2) {
                        throw new IOException("error: " + e2.toString(), e2);
                    }
                }
            };
        } catch (Exception e) {
            if (e instanceof SftpException) {
                throw ((SftpException) e);
            }
            throw new SftpException(4, e.toString(), e);
        }
    }

    public void put(InputStream inputStream, String str) throws SftpException {
        put(inputStream, str, (SftpProgressMonitor) null, 0);
    }

    public void get(String str, OutputStream outputStream) throws SftpException {
        get(str, outputStream, null, 0, 0L);
    }

    public void put(InputStream inputStream, String str, int i) throws SftpException {
        put(inputStream, str, (SftpProgressMonitor) null, i);
    }

    public void get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        get(str, outputStream, sftpProgressMonitor, 0, 0L);
    }

    public void put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        put(inputStream, str, sftpProgressMonitor, 0);
    }

    public void get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor, int i, long j) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.init(1, strIsUnique, "??", _stat(strIsUnique).getSize());
                if (i == 1) {
                    sftpProgressMonitor.count(j);
                }
            }
            _get(strIsUnique, outputStream, sftpProgressMonitor, i, j);
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }

    public void put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor, int i) throws SftpException {
        Exception e;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            Vector<String> vectorGlob_remote = glob_remote(strRemoteAbsolutePath);
            int size = vectorGlob_remote.size();
            if (size != 1) {
                if (size == 0) {
                    if (isPattern(strRemoteAbsolutePath)) {
                        throw new SftpException(4, strRemoteAbsolutePath);
                    }
                    Util.unquote(strRemoteAbsolutePath);
                }
                throw new SftpException(4, vectorGlob_remote.toString());
            }
            String strElementAt = vectorGlob_remote.elementAt(0);
            try {
                if (sftpProgressMonitor != null) {
                    sftpProgressMonitor.init(0, "-", strElementAt, -1L);
                }
                _put(inputStream, strElementAt, sftpProgressMonitor, i);
            } catch (Exception e2) {
                e = e2;
                str = strElementAt;
                if (e instanceof SftpException) {
                    SftpException sftpException = (SftpException) e;
                    if (sftpException.id != 4 || !isRemoteDir(str)) {
                        throw sftpException;
                    }
                    throw new SftpException(4, str + " is a directory");
                }
                throw new SftpException(4, e.toString(), e);
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public void get(String str, String str2) throws SftpException {
        get(str, str2, null, 0);
    }

    public void put(String str, String str2) throws SftpException {
        put(str, str2, (SftpProgressMonitor) null, 0);
    }

    public void get(String str, String str2, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        get(str, str2, sftpProgressMonitor, 0);
    }

    public void put(String str, String str2, int i) throws SftpException {
        put(str, str2, (SftpProgressMonitor) null, i);
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01f5 */
    /* JADX WARN: Code duplicated, block: B:99:0x01f8 */
    public void get(String str, String str2, SftpProgressMonitor sftpProgressMonitor, int i) throws SftpException {
        Exception e;
        boolean z;
        String str3;
        File file;
        String str4;
        StringBuilder sb;
        String str5;
        String str6;
        int i2;
        StringBuilder sb2;
        String str7;
        boolean z2;
        FileOutputStream fileOutputStream;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strLocalAbsolutePath = localAbsolutePath(str2);
            Vector<String> vectorGlob_remote = glob_remote(strRemoteAbsolutePath);
            int size = vectorGlob_remote.size();
            try {
                if (size == 0) {
                    throw new SftpException(2, "No such file");
                }
                boolean zIsDirectory = new File(strLocalAbsolutePath).isDirectory();
                if (zIsDirectory) {
                    String str8 = file_separator;
                    if (!strLocalAbsolutePath.endsWith(str8)) {
                        strLocalAbsolutePath = strLocalAbsolutePath + str8;
                    }
                    sb = new StringBuilder(strLocalAbsolutePath);
                    str4 = strLocalAbsolutePath;
                } else {
                    if (size > 1) {
                        throw new SftpException(4, "Copying multiple files, but destination is missing or a file.");
                    }
                    str4 = strLocalAbsolutePath;
                    sb = null;
                }
                String str9 = null;
                int i3 = 0;
                boolean zExists = false;
                while (i3 < size) {
                    try {
                        String strElementAt = vectorGlob_remote.elementAt(i3);
                        SftpATTRS sftpATTRS_stat = _stat(strElementAt);
                        if (sftpATTRS_stat.isDir()) {
                            throw new SftpException(4, "not supported to get directory " + strElementAt);
                        }
                        if (zIsDirectory) {
                            try {
                                int iLastIndexOf = strElementAt.lastIndexOf(47);
                                if (iLastIndexOf == -1) {
                                    sb.append(strElementAt);
                                } else {
                                    sb.append(strElementAt.substring(iLastIndexOf + 1));
                                }
                                String string = sb.toString();
                                if (string.indexOf("..") != -1) {
                                    String canonicalPath = new File(str4).getCanonicalPath();
                                    String canonicalPath2 = new File(string).getCanonicalPath();
                                    if (canonicalPath2.length() > canonicalPath.length()) {
                                        if (canonicalPath2.substring(0, canonicalPath.length() + 1).equals(canonicalPath + file_separator)) {
                                        }
                                    }
                                    throw new SftpException(4, "writing to an unexpected file " + strElementAt);
                                }
                                sb.delete(str4.length(), string.length());
                                str5 = string;
                            } catch (Exception e2) {
                                e = e2;
                                z = zExists;
                            }
                        } else {
                            str5 = str4;
                        }
                        try {
                            File file2 = new File(str5);
                            if (i == 1) {
                                long size2 = sftpATTRS_stat.getSize();
                                long length = file2.length();
                                if (length > size2) {
                                    throw new SftpException(4, "failed to resume for " + str5);
                                }
                                if (length == size2) {
                                    return;
                                }
                            }
                            if (sftpProgressMonitor != null) {
                                str6 = strElementAt;
                                i2 = i3;
                                sb2 = sb;
                                str7 = str4;
                                sftpProgressMonitor.init(1, strElementAt, str5, sftpATTRS_stat.getSize());
                                if (i == 1) {
                                    sftpProgressMonitor.count(file2.length());
                                }
                            } else {
                                str6 = strElementAt;
                                i2 = i3;
                                sb2 = sb;
                                str7 = str4;
                            }
                            zExists = file2.exists();
                            if (i == 0) {
                                fileOutputStream = new FileOutputStream(str5);
                                z2 = true;
                            } else {
                                z2 = true;
                                fileOutputStream = new FileOutputStream(str5, true);
                            }
                            try {
                                _get(str6, fileOutputStream, sftpProgressMonitor, i, new File(str5).length());
                                fileOutputStream.close();
                                i3 = i2 + 1;
                                str9 = str5;
                                str4 = str7;
                                sb = sb2;
                            } catch (Throwable th) {
                                try {
                                    fileOutputStream.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            str3 = str5;
                            z = zExists;
                            if (!z) {
                                file = new File(str3);
                                if (file.exists()) {
                                    file.delete();
                                }
                            }
                            if (e instanceof SftpException) {
                                throw new SftpException(4, e.toString(), e);
                            }
                            throw ((SftpException) e);
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str3 = str9;
                    }
                }
                return;
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Exception e6) {
            e = e6;
            z = false;
        }
        str3 = null;
        if (!z && str3 != null) {
            file = new File(str3);
            if (file.exists() && file.length() == 0) {
                file.delete();
            }
        }
        if (e instanceof SftpException) {
            throw new SftpException(4, e.toString(), e);
        }
        throw ((SftpException) e);
    }

    public void put(String str, String str2, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        put(str, str2, sftpProgressMonitor, 0);
    }

    public void put(String str, String str2, SftpProgressMonitor sftpProgressMonitor, int i) throws SftpException {
        StringBuilder sb;
        String str3;
        String str4;
        int i2;
        String str5;
        int iLastIndexOf;
        int i3 = 4;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strLocalAbsolutePath = localAbsolutePath(str);
            String strRemoteAbsolutePath = remoteAbsolutePath(str2);
            Vector<String> vectorGlob_remote = glob_remote(strRemoteAbsolutePath);
            int size = vectorGlob_remote.size();
            if (size != 1) {
                if (size == 0) {
                    if (isPattern(strRemoteAbsolutePath)) {
                        throw new SftpException(4, strRemoteAbsolutePath);
                    }
                    Util.unquote(strRemoteAbsolutePath);
                }
                throw new SftpException(4, vectorGlob_remote.toString());
            }
            String strElementAt = vectorGlob_remote.elementAt(0);
            boolean zIsRemoteDir = isRemoteDir(strElementAt);
            Vector<String> vectorGlob_local = glob_local(strLocalAbsolutePath);
            int size2 = vectorGlob_local.size();
            if (zIsRemoteDir) {
                if (!strElementAt.endsWith("/")) {
                    strElementAt = strElementAt.concat("/");
                }
                sb = new StringBuilder(strElementAt);
            } else {
                if (size2 > 1) {
                    throw new SftpException(4, "Copying multiple files, but the destination is missing or a file.");
                }
                sb = null;
            }
            StringBuilder sb2 = sb;
            String str6 = strElementAt;
            int i4 = 0;
            while (i4 < size2) {
                String strElementAt2 = vectorGlob_local.elementAt(i4);
                if (zIsRemoteDir) {
                    int iLastIndexOf2 = strElementAt2.lastIndexOf(file_separatorc);
                    if (fs_is_bs && (iLastIndexOf = strElementAt2.lastIndexOf(47)) != -1 && iLastIndexOf > iLastIndexOf2) {
                        iLastIndexOf2 = iLastIndexOf;
                    }
                    if (iLastIndexOf2 == -1) {
                        sb2.append(strElementAt2);
                    } else {
                        sb2.append(strElementAt2.substring(iLastIndexOf2 + 1));
                    }
                    String string = sb2.toString();
                    sb2.delete(str6.length(), string.length());
                    str3 = string;
                } else {
                    str3 = str6;
                }
                long size3 = 0;
                if (i == 1) {
                    try {
                        size3 = _stat(str3).getSize();
                    } catch (Exception unused) {
                    }
                    long length = new File(strElementAt2).length();
                    if (length < size3) {
                        throw new SftpException(i3, "failed to resume for " + str3);
                    }
                    if (length == size3) {
                        return;
                    }
                }
                long j = size3;
                if (sftpProgressMonitor != null) {
                    str4 = str3;
                    i2 = i4;
                    str5 = strElementAt2;
                    sftpProgressMonitor.init(0, strElementAt2, str3, new File(strElementAt2).length());
                    if (i == 1) {
                        sftpProgressMonitor.count(j);
                    }
                } else {
                    str4 = str3;
                    i2 = i4;
                    str5 = strElementAt2;
                }
                FileInputStream fileInputStream = new FileInputStream(str5);
                try {
                    _put(fileInputStream, str4, sftpProgressMonitor, i);
                    fileInputStream.close();
                    i4 = i2 + 1;
                    i3 = 4;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
        } catch (Exception e) {
            if (!(e instanceof SftpException)) {
                throw new SftpException(4, e.toString(), e);
            }
            throw ((SftpException) e);
        }
    }
}
