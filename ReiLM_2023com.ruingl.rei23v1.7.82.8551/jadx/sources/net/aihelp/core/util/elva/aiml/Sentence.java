package net.aihelp.core.util.elva.aiml;

import java.util.regex.Matcher;
import net.aihelp.core.util.elva.Match;
import org.xml.sax.Attributes;

/* loaded from: classes3.dex */
public class Sentence extends TemplateElement {
    public Sentence(Attributes attributes) {
        super(new Object[0]);
    }

    public Sentence(Object... objArr) {
        super(objArr);
    }

    @Override // net.aihelp.core.util.elva.aiml.TemplateElement
    public String process(Match match) {
        String process = super.process(match);
        if (process == null || "".equals(process.trim())) {
            return "";
        }
        Matcher matcher = java.util.regex.Pattern.compile("(^[ \\s]*[a-z]|[\\.\\?!]+[ \\s]*[a-z])").matcher(process);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, matcher.group().toUpperCase());
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }
}
