package net.aihelp.core.util.elva.text;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.aihelp.core.util.elva.util.Escaper;

/* loaded from: classes3.dex */
public class SentenceSplitter {
    private final Pattern pattern;
    private final Map<String, String> protection;
    private final List<String> splitters;

    public SentenceSplitter(Map<String, String> map, List<String> list) {
        this.protection = map;
        this.splitters = list;
        Iterator<String> it = list.iterator();
        String str = "[ \\s]*(";
        while (true) {
            String str2 = str + Escaper.escapeRegex(it.next());
            if (it.hasNext()) {
                str = str2 + "|";
            } else {
                this.pattern = Pattern.compile(str2 + ")[ \\s]*");
                return;
            }
        }
    }

    private String protect(String str) {
        for (String str2 : this.protection.keySet()) {
            str = Pattern.compile(str2, 66).matcher(str).replaceAll(this.protection.get(str2));
        }
        return str;
    }

    private String[] split(String str, String str2) {
        Matcher matcher = this.pattern.matcher(str2);
        LinkedList linkedList = new LinkedList();
        int i = 0;
        while (matcher.find()) {
            int start = matcher.start();
            String str3 = str.substring(i, start) + matcher.group(1);
            if (!this.splitters.contains(str3.trim())) {
                linkedList.add(str3);
            }
            i = matcher.group().length() + start;
        }
        if (linkedList.size() <= 0) {
            return new String[]{str};
        }
        String[] strArr = new String[linkedList.size()];
        linkedList.toArray(strArr);
        return strArr;
    }

    public String[] split(String str) {
        return split(str, protect(str));
    }
}
