package net.aihelp.core.net.check;

import android.os.AsyncTask;
import com.bytedance.librarian.c;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class Ping implements Task {
    private final String address;
    private final Callback complete;
    private final int count;
    private int interval;
    private final int size;
    private volatile boolean stopped;

    /* loaded from: classes3.dex */
    public interface Callback {
        void complete(Result result);
    }

    private Ping(String str, int i, Callback callback) {
        this(str, i, 56, 200, callback);
    }

    private Ping(String str, int i, int i2, int i3, Callback callback) {
        this.address = str;
        this.count = i;
        this.size = i2;
        this.interval = i3;
        this.complete = callback;
        this.stopped = false;
    }

    public static Task start(String str, Callback callback) {
        return start(str, 5, callback);
    }

    public static Task start(String str, int i, Callback callback) {
        Ping ping = new Ping(str, i, callback);
        AsyncTask.execute(new Runnable() { // from class: net.aihelp.core.net.check.Ping.1
            @Override // java.lang.Runnable
            public void run() {
                Ping.this.run();
            }
        });
        return ping;
    }

    private static String getIp(String str) throws UnknownHostException {
        return InetAddress.getByName(str).getHostAddress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void run() {
        this.complete.complete(pingCmd());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a A[Catch: all -> 0x00c5, Exception -> 0x00c8, TRY_ENTER, TryCatch #9 {Exception -> 0x00c8, all -> 0x00c5, blocks: (B:19:0x0070, B:22:0x008a, B:24:0x009c, B:26:0x00a2, B:28:0x00a9, B:30:0x00af, B:32:0x00b3), top: B:18:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2 A[Catch: all -> 0x00c5, Exception -> 0x00c8, LOOP:0: B:24:0x009c->B:26:0x00a2, LOOP_END, TryCatch #9 {Exception -> 0x00c8, all -> 0x00c5, blocks: (B:19:0x0070, B:22:0x008a, B:24:0x009c, B:26:0x00a2, B:28:0x00a9, B:30:0x00af, B:32:0x00b3), top: B:18:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9 A[EDGE_INSN: B:27:0x00a9->B:28:0x00a9 BREAK  A[LOOP:0: B:24:0x009c->B:26:0x00a2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af A[Catch: all -> 0x00c5, Exception -> 0x00c8, LOOP:1: B:28:0x00a9->B:30:0x00af, LOOP_END, TryCatch #9 {Exception -> 0x00c8, all -> 0x00c5, blocks: (B:19:0x0070, B:22:0x008a, B:24:0x009c, B:26:0x00a2, B:28:0x00a9, B:30:0x00af, B:32:0x00b3), top: B:18:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b3 A[EDGE_INSN: B:31:0x00b3->B:32:0x00b3 BREAK  A[LOOP:1: B:28:0x00a9->B:30:0x00af], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[Catch: Exception -> 0x00db, TRY_LEAVE, TryCatch #3 {Exception -> 0x00db, blocks: (B:33:0x00bc, B:35:0x00c1, B:45:0x00d7, B:47:0x00df), top: B:12:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0021  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Runtime] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Result pingCmd() {
        boolean z;
        ?? format;
        StringBuilder sb;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        String readLine;
        String readLine2;
        InetAddress byName;
        try {
            String ip = getIp(this.address);
            try {
                byName = InetAddress.getByName(ip);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!(byName instanceof Inet6Address)) {
                boolean z2 = byName instanceof Inet4Address;
                z = false;
                if (!z) {
                }
                Locale locale = Locale.getDefault();
                double d = this.interval;
                Double.isNaN(d);
                format = String.format(locale, r4, Double.valueOf(d / 1000.0d), Integer.valueOf(this.size), Integer.valueOf(this.count), ip);
                sb = new StringBuilder();
                ?? r4 = 0;
                r4 = null;
                BufferedReader bufferedReader3 = null;
                r4 = 0;
                format = Runtime.getRuntime().exec(format);
                bufferedReader = new BufferedReader(new InputStreamReader(format.getInputStream()));
                bufferedReader2 = new BufferedReader(new InputStreamReader(format.getErrorStream()));
                if ("".equals(sb.toString())) {
                }
                while (true) {
                    readLine = bufferedReader.readLine();
                    if (readLine != null) {
                    }
                    sb.append(readLine);
                    sb.append("\n");
                }
                while (true) {
                    readLine2 = bufferedReader2.readLine();
                    if (readLine2 != null) {
                    }
                    sb.append(readLine2);
                }
                bufferedReader.close();
                bufferedReader2.close();
                format.waitFor();
                bufferedReader.close();
                if (format != 0) {
                }
                format = sb.toString();
                int i = this.size;
                r4 = this.interval;
                return new Result(format, ip, i, r4);
            }
            z = true;
            String str = !z ? "ping6 -n -i %f -s %d -c %d %s" : "ping -n -i %f -s %d -c %d %s";
            Locale locale2 = Locale.getDefault();
            double d2 = this.interval;
            Double.isNaN(d2);
            format = String.format(locale2, str, Double.valueOf(d2 / 1000.0d), Integer.valueOf(this.size), Integer.valueOf(this.count), ip);
            sb = new StringBuilder();
            ?? r42 = 0;
            bufferedReader3 = null;
            BufferedReader bufferedReader32 = null;
            r42 = 0;
            try {
                try {
                    try {
                        format = Runtime.getRuntime().exec(format);
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(format.getInputStream()));
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    format = 0;
                } catch (Throwable th2) {
                    th = th2;
                    format = 0;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            try {
                bufferedReader2 = new BufferedReader(new InputStreamReader(format.getErrorStream()));
                if ("".equals(sb.toString())) {
                    sb.append("Ping host address is ");
                    sb.append(this.address);
                    sb.append(c.a.DOT);
                    sb.append("\n");
                }
                while (true) {
                    readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        break;
                    }
                    sb.append(readLine);
                    sb.append("\n");
                }
                while (true) {
                    readLine2 = bufferedReader2.readLine();
                    if (readLine2 != null) {
                        break;
                    }
                    sb.append(readLine2);
                }
                bufferedReader.close();
                bufferedReader2.close();
                format.waitFor();
                bufferedReader.close();
                if (format != 0) {
                    format.destroy();
                }
            } catch (Exception e5) {
                e = e5;
                bufferedReader32 = bufferedReader;
                e.printStackTrace();
                if (bufferedReader32 != null) {
                    bufferedReader32.close();
                }
                if (format != 0) {
                    format.destroy();
                }
                format = sb.toString();
                int i2 = this.size;
                r42 = this.interval;
                return new Result(format, ip, i2, r42);
            } catch (Throwable th3) {
                th = th3;
                r42 = bufferedReader;
                if (r42 != 0) {
                    try {
                        r42.close();
                    } catch (Exception e6) {
                        e6.printStackTrace();
                        throw th;
                    }
                }
                if (format != 0) {
                    format.destroy();
                }
                throw th;
            }
            format = sb.toString();
            int i22 = this.size;
            r42 = this.interval;
            return new Result(format, ip, i22, r42);
        } catch (UnknownHostException e7) {
            e7.printStackTrace();
            return new Result("", "", 0, 0);
        }
    }

    @Override // net.aihelp.core.net.check.Task
    public void stop() {
        this.stopped = true;
    }

    /* loaded from: classes3.dex */
    public static class Result {
        public float avg;
        public int count;
        public int dropped;
        public final int interval;
        public final String ip;
        public float max;
        public float min;
        public final String result;
        public int sent;
        public final int size;
        public float stddev;
        private final String lastLinePrefix = "rtt min/avg/max/mdev = ";
        private final String packetWords = " packets transmitted";
        private final String receivedWords = " received";

        Result(String str, String str2, int i, int i2) {
            this.result = str;
            this.ip = str2;
            this.size = i;
            this.interval = i2;
            parseResult();
        }

        static String trimNoneDigital(String str) {
            if (str == null || str.length() == 0) {
                return "";
            }
            char[] charArray = str.toCharArray();
            char[] cArr = new char[charArray.length];
            int i = 0;
            for (char c2 : charArray) {
                if ((c2 >= '0' && c2 <= '9') || c2 == '.') {
                    cArr[i] = c2;
                    i++;
                }
            }
            return new String(cArr, 0, i);
        }

        private void parseRttLine(String str) {
            String[] split = str.substring(23, str.length() - 3).split(c.a.SEPARATOR);
            if (split.length != 4) {
                return;
            }
            this.min = Float.parseFloat(trimNoneDigital(split[0]));
            this.avg = Float.parseFloat(trimNoneDigital(split[1]));
            this.max = Float.parseFloat(trimNoneDigital(split[2]));
            this.stddev = Float.parseFloat(trimNoneDigital(split[3]));
        }

        private void parsePacketLine(String str) {
            String[] split = str.split(",");
            if (split.length != 4) {
                return;
            }
            if (split[0].length() > 20) {
                this.count = Integer.parseInt(split[0].substring(0, split[0].length() - 20));
            }
            if (split[1].length() > 9) {
                this.sent = Integer.parseInt(split[1].substring(0, split[1].length() - 9).trim());
            }
            this.dropped = this.count - this.sent;
        }

        private void parseResult() {
            try {
                for (String str : this.result.split("\n")) {
                    if (str.contains(" packets transmitted")) {
                        parsePacketLine(str);
                    } else if (str.contains("rtt min/avg/max/mdev = ")) {
                        parseRttLine(str);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
