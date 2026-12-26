package org.onepf.oms.appstore.googleUtils;

/* loaded from: classes3.dex */
public class IabResult {
    String mMessage;
    int mResponse;

    public IabResult(int i, String str) {
        this.mResponse = -1;
        this.mMessage = "";
        this.mResponse = i;
        this.mMessage = str;
    }

    public int getResponse() {
        return this.mResponse;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public boolean isSuccess() {
        return this.mResponse == 0;
    }

    public boolean isFailure() {
        return !isSuccess();
    }

    public String toString() {
        return "IabResult: " + this.mResponse + ", " + getMessage();
    }
}
