package com.bytedance.apm6.fd;

import com.bytedance.apm6.perf.base.e;
import com.bytedance.apm6.util.g;
import java.util.List;
import org.json.JSONObject;

/* compiled from: FdEvent.java */
/* loaded from: classes.dex */
public class d extends com.bytedance.apm6.perf.base.model.b {
    private static final String j = "fd";
    private static final String k = "fd_count";
    private static final String l = "fd_detail";
    private int m;
    private List<String> n;
    private boolean o;

    @Override // com.bytedance.apm6.perf.base.model.b
    protected String a() {
        return "fd";
    }

    @Override // com.bytedance.apm6.perf.base.model.b
    protected JSONObject b() {
        return null;
    }

    @Override // com.bytedance.apm6.monitor.c
    public boolean isValid() {
        return true;
    }

    public d(int i, List<String> list, boolean z) {
        this.m = i;
        this.n = list;
        this.o = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm6.perf.base.model.b
    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fd_count", this.m);
            if (!g.isEmpty(this.n)) {
                jSONObject.put(l, g.listToString(this.n, "\n"));
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm6.perf.base.model.b
    public JSONObject c() {
        JSONObject c2 = super.c();
        if (c2 == null) {
            try {
                c2 = new JSONObject();
            } catch (Exception unused) {
            }
        }
        c2.put(com.bytedance.apm.constant.c.KEY_IS_FRONT, this.o);
        return c2;
    }

    @Override // com.bytedance.apm6.perf.base.model.b
    protected JSONObject getFilters() {
        return e.getInstance().getPerfFiltersJson();
    }
}
