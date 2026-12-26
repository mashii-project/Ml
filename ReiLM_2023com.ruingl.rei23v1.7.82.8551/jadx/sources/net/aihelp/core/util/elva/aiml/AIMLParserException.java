package net.aihelp.core.util.elva.aiml;

/* loaded from: classes3.dex */
public class AIMLParserException extends Exception {
    private static final long serialVersionUID = 7;

    public AIMLParserException(Exception exc) {
        super(exc);
    }

    public AIMLParserException(String str) {
        super(str);
    }

    public AIMLParserException(String str, Throwable th) {
        super(str, th);
    }
}
