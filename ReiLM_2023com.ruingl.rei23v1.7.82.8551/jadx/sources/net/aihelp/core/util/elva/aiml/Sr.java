package net.aihelp.core.util.elva.aiml;

import org.xml.sax.Attributes;

/* loaded from: classes3.dex */
public class Sr extends Srai {
    public Sr(Attributes attributes) {
        super(attributes);
        setChildren(new TemplateElement[]{new Star(attributes)});
    }
}
