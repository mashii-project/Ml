package net.aihelp.core.net.json;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.aihelp.core.util.logger.AIHelpLogger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class JsonHelper {
    public static <T> T toJavaObject(String str, Type type) {
        try {
            return (T) toJavaObject(str, (Class) Class.forName(type.toString().split(" ")[1].trim()));
        } catch (Throwable th) {
            th.printStackTrace();
            AIHelpLogger.error("JsonHelper toJavaObject#30", th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T toJavaObject(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (cls == String.class || cls == Integer.class || cls == Double.class || cls == Float.class) {
            return str;
        }
        try {
            T newInstance = cls.newInstance();
            JSONObject jSONObject = new JSONObject(str);
            for (Field field : cls.getDeclaredFields()) {
                field.setAccessible(true);
                Object opt = jSONObject.opt(field.getName());
                if (opt instanceof JSONObject) {
                    field.set(newInstance, toJavaObject(opt.toString(), (Class) field.getType()));
                } else if ((opt instanceof JSONArray) && "List".equals(field.getType().getSimpleName())) {
                    GenericType genericType = (GenericType) field.getAnnotation(GenericType.class);
                    if (genericType != null) {
                        field.set(newInstance, toJavaList(opt.toString(), genericType.value()));
                    }
                } else if ("String".equals(field.getType().getSimpleName())) {
                    field.set(newInstance, (opt == null || opt == JSONObject.NULL) ? "" : String.valueOf(opt));
                } else if (opt != null && opt != JSONObject.NULL) {
                    field.set(newInstance, opt);
                }
            }
            return newInstance;
        } catch (Exception e) {
            e.printStackTrace();
            AIHelpLogger.error("JsonHelper toJavaObject#66", e);
            return null;
        }
    }

    public static <T> List<T> toJavaList(String str, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (cls != null) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(toJavaObject(getJsonObject(jSONArray, i).toString(), (Class) cls));
                }
            } catch (Exception e) {
                e.printStackTrace();
                AIHelpLogger.error("JsonHelper toJavaList#82", e);
            }
        }
        return arrayList;
    }

    public static JSONObject getJsonObject(JSONArray jSONArray, int i) {
        if (jSONArray == null) {
            return new JSONObject();
        }
        JSONObject optJSONObject = jSONArray.optJSONObject(i);
        return optJSONObject == null ? new JSONObject() : optJSONObject;
    }

    public static JSONObject getJsonObject(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        return optJSONObject == null ? new JSONObject() : optJSONObject;
    }

    public static JSONArray getJsonArray(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return new JSONArray();
        }
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        return optJSONArray == null ? new JSONArray() : optJSONArray;
    }

    public static String optString(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return "";
        }
        String optString = jSONObject.optString(str);
        return (TextUtils.isEmpty(optString) || optString.equals(JSONObject.NULL.toString())) ? "" : optString;
    }

    public static JSONArray wrap(Collection<? extends Jsonable> collection) {
        JSONArray jSONArray = new JSONArray();
        if (collection != null) {
            for (Jsonable jsonable : collection) {
                if (jsonable != null) {
                    jSONArray.put(jsonable.toJsonObject());
                }
            }
        }
        return jSONArray;
    }
}
