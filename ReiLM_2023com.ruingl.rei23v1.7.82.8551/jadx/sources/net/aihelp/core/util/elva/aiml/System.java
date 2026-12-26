package net.aihelp.core.util.elva.aiml;

import net.aihelp.core.util.elva.Match;
import net.aihelp.core.util.elva.script.Interpreter;
import org.xml.sax.Attributes;

/* loaded from: classes3.dex */
public class System extends TemplateElement {
    public System(Attributes attributes) {
        super(new Object[0]);
    }

    public System(Object... objArr) {
        super(objArr);
    }

    @Override // net.aihelp.core.util.elva.aiml.TemplateElement
    public String process(Match match) {
        try {
            Interpreter interpreter = (Interpreter) match.getCallback().getContext().property("beanshell.interpreter");
            if (interpreter == null) {
                return "";
            }
            String process = super.process(match);
            interpreter.variable("result", null);
            interpreter.variable("match", match);
            Object evaluate = interpreter.evaluate(process);
            Object variable = interpreter.variable("result");
            if (variable != null) {
                evaluate = variable;
            }
            interpreter.variable("match", null);
            return evaluate != null ? evaluate.toString() : "";
        } catch (Exception e) {
            throw new RuntimeException("Evaluation error on <system> tag", e);
        }
    }
}
