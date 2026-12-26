package net.aihelp.core.util.elva.aiml;

import net.aihelp.core.util.elva.Match;

/* loaded from: classes3.dex */
public class Text extends TemplateElement {
    private final String value;

    public Text(String str) {
        super(new Object[0]);
        this.value = str;
    }

    @Override // net.aihelp.core.util.elva.aiml.TemplateElement
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        String obj2 = obj.toString();
        if (obj2 != null) {
            return obj2.equals(this.value);
        }
        return this.value == null;
    }

    @Override // net.aihelp.core.util.elva.aiml.TemplateElement
    public int hashCode() {
        String str = this.value;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return this.value;
    }

    @Override // net.aihelp.core.util.elva.aiml.TemplateElement
    public String process(Match match) {
        return this.value;
    }
}
