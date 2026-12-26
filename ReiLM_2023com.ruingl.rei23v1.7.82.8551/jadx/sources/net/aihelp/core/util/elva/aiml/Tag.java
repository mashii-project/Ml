package net.aihelp.core.util.elva.aiml;

import net.aihelp.core.util.elva.Match;
import org.xml.sax.Attributes;

/* loaded from: classes3.dex */
public class Tag extends TemplateElement {
    private String id;
    private String name;

    public Tag() {
        super(new Object[0]);
    }

    public Tag(Attributes attributes) {
        super(new Object[0]);
        this.id = attributes.getValue("id");
        this.name = attributes.getValue("name");
    }

    public Tag(String str, String str2, Object... objArr) {
        super(objArr);
        this.name = str;
        this.id = str2;
    }

    private boolean isEquals(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // net.aihelp.core.util.elva.aiml.TemplateElement
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        Tag tag = (Tag) obj;
        return isEquals(this.name, tag.name) && isEquals(this.id, tag.id);
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    @Override // net.aihelp.core.util.elva.aiml.TemplateElement
    public String process(Match match) {
        try {
            return String.format("<tag id='%s' name='%s'></tag>", this.id.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&apos;"), this.name.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&apos;"));
        } catch (NullPointerException unused) {
            return "";
        }
    }
}
