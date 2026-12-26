package com.qiniu.android.dns;

import android.os.Build;
import com.qiniu.android.dns.http.DomainNotOwn;
import com.qiniu.android.dns.local.Hosts;
import com.qiniu.android.dns.util.LruCache;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class DnsManager {
    private final LruCache<String, Record[]> cache;
    private final Hosts hosts;
    private volatile int index;
    private volatile NetworkInfo info;
    private final IResolver[] resolvers;
    private final IpSorter sorter;

    public DnsManager(NetworkInfo networkInfo, IResolver[] iResolverArr) {
        this(networkInfo, iResolverArr, null);
    }

    public DnsManager(NetworkInfo networkInfo, IResolver[] iResolverArr, IpSorter ipSorter) {
        this.hosts = new Hosts();
        this.info = null;
        this.index = 0;
        this.info = networkInfo == null ? NetworkInfo.normal : networkInfo;
        this.resolvers = (IResolver[]) iResolverArr.clone();
        this.cache = new LruCache<>();
        this.sorter = ipSorter == null ? new DummySorter() : ipSorter;
    }

    private static Record[] trimCname(Record[] recordArr) {
        ArrayList arrayList = new ArrayList(recordArr.length);
        for (Record record : recordArr) {
            if (record != null && record.type == 1) {
                arrayList.add(record);
            }
        }
        return (Record[]) arrayList.toArray(new Record[arrayList.size()]);
    }

    private static void rotate(Record[] recordArr) {
        if (recordArr == null || recordArr.length <= 1) {
            return;
        }
        Record record = recordArr[0];
        System.arraycopy(recordArr, 1, recordArr, 0, recordArr.length - 1);
        recordArr[recordArr.length - 1] = record;
    }

    private static String[] records2Ip(Record[] recordArr) {
        if (recordArr == null || recordArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(recordArr.length);
        for (Record record : recordArr) {
            arrayList.add(record.value);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean validIP(String str) {
        if (str == null || str.length() < 7 || str.length() > 15 || str.contains("-")) {
            return false;
        }
        try {
            int indexOf = str.indexOf(46);
            if (indexOf != -1 && Integer.parseInt(str.substring(0, indexOf)) > 255) {
                return false;
            }
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(46, i);
            if (indexOf2 != -1 && Integer.parseInt(str.substring(i, indexOf2)) > 255) {
                return false;
            }
            int i2 = indexOf2 + 1;
            int indexOf3 = str.indexOf(46, i2);
            if (indexOf3 != -1 && Integer.parseInt(str.substring(i2, indexOf3)) > 255 && Integer.parseInt(str.substring(indexOf3 + 1, str.length() - 1)) > 255) {
                if (str.charAt(str.length() - 1) != '.') {
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean needHttpDns() {
        try {
            String id = TimeZone.getDefault().getID();
            if (!"Asia/Shanghai".equals(id) && !"Asia/Chongqing".equals(id) && !"Asia/Harbin".equals(id)) {
                if (!"Asia/Urumqi".equals(id)) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public String[] query(String str) throws IOException {
        return query(new Domain(str));
    }

    public String[] query(Domain domain) throws IOException {
        if (domain == null) {
            throw new IOException("null domain");
        }
        if (domain.domain == null || domain.domain.trim().length() == 0) {
            throw new IOException("empty domain " + domain.domain);
        }
        if (validIP(domain.domain)) {
            return new String[]{domain.domain};
        }
        String[] queryInternal = queryInternal(domain);
        return (queryInternal == null || queryInternal.length <= 1) ? queryInternal : this.sorter.sort(queryInternal);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c0, code lost:
    
        if (r1.length != 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c3, code lost:
    
        r0 = trimCname(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c8, code lost:
    
        if (r0.length == 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ca, code lost:
    
        r1 = r11.cache;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cd, code lost:
    
        r11.cache.put(r12.domain, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d4, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
    
        return records2Ip(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e4, code lost:
    
        throw new java.net.UnknownHostException("no A records");
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00bd A[EDGE_INSN: B:93:0x00bd->B:35:0x00bd BREAK  A[LOOP:0: B:24:0x005f->B:77:0x00ba], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String[] queryInternal(Domain domain) throws IOException {
        Record[] recordArr;
        int i;
        IResolver[] iResolverArr;
        String[] query;
        String[] query2;
        if (domain.hostsFirst && (query2 = this.hosts.query(domain, this.info)) != null && query2.length != 0) {
            return query2;
        }
        synchronized (this.cache) {
            IOException e = null;
            if (this.info.equals(NetworkInfo.normal) && Network.isNetworkChanged()) {
                this.cache.clear();
                synchronized (this.resolvers) {
                    this.index = 0;
                }
            } else {
                recordArr = this.cache.get(domain.domain);
                if (recordArr != null && recordArr.length != 0) {
                    if (!recordArr[0].isExpired()) {
                        if (recordArr.length > 1) {
                            rotate(recordArr);
                        }
                        return records2Ip(recordArr);
                    }
                }
                int i2 = this.index;
                i = 0;
                while (true) {
                    iResolverArr = this.resolvers;
                    if (i < iResolverArr.length) {
                        break;
                    }
                    int length = (i2 + i) % iResolverArr.length;
                    NetworkInfo networkInfo = this.info;
                    String ip = Network.getIp();
                    try {
                        recordArr = this.resolvers[length].resolve(domain, this.info);
                    } catch (DomainNotOwn unused) {
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                    } catch (Exception e3) {
                        if (Build.VERSION.SDK_INT >= 9) {
                            e = new IOException(e3);
                        }
                        e3.printStackTrace();
                    }
                    String ip2 = Network.getIp();
                    if (this.info != networkInfo || ((recordArr != null && recordArr.length != 0) || !ip.equals(ip2))) {
                        break;
                    }
                    synchronized (this.resolvers) {
                        if (this.index == i2) {
                            this.index++;
                            if (this.index == this.resolvers.length) {
                                this.index = 0;
                            }
                        }
                    }
                    i++;
                }
                if (domain.hostsFirst && (query = this.hosts.query(domain, this.info)) != null && query.length != 0) {
                    return query;
                }
                if (e == null) {
                    throw e;
                }
                throw new UnknownHostException(domain.domain);
            }
            recordArr = null;
            int i22 = this.index;
            i = 0;
            while (true) {
                iResolverArr = this.resolvers;
                if (i < iResolverArr.length) {
                }
                i++;
            }
            if (domain.hostsFirst) {
            }
            if (e == null) {
            }
        }
    }

    public InetAddress[] queryInetAdress(Domain domain) throws IOException {
        String[] query = query(domain);
        InetAddress[] inetAddressArr = new InetAddress[query.length];
        for (int i = 0; i < query.length; i++) {
            inetAddressArr[i] = InetAddress.getByName(query[i]);
        }
        return inetAddressArr;
    }

    public void onNetworkChange(NetworkInfo networkInfo) {
        clearCache();
        if (networkInfo == null) {
            networkInfo = NetworkInfo.normal;
        }
        this.info = networkInfo;
        synchronized (this.resolvers) {
            this.index = 0;
        }
    }

    private void clearCache() {
        synchronized (this.cache) {
            this.cache.clear();
        }
    }

    public DnsManager putHosts(String str, String str2, int i) {
        this.hosts.put(str, new Hosts.Value(str2, i));
        return this;
    }

    public DnsManager putHosts(String str, String str2) {
        this.hosts.put(str, str2);
        return this;
    }

    /* loaded from: classes2.dex */
    private static class DummySorter implements IpSorter {
        private AtomicInteger pos;

        @Override // com.qiniu.android.dns.IpSorter
        public String[] sort(String[] strArr) {
            return strArr;
        }

        private DummySorter() {
            this.pos = new AtomicInteger();
        }
    }
}
