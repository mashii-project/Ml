package com.benchmark.tools;

import android.os.Build;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class BXSerializerUtil {
    public static JsonObject getSerializedJson(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        List<Field> fields = getFields(obj.getClass());
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            boolean z = field.getAnnotation(Expose.class) != null;
            boolean isTransient = Modifier.isTransient(field.getModifiers());
            if (!z && !isTransient) {
                arrayList.add(field);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList.sort(new Comparator<Field>() { // from class: com.benchmark.tools.BXSerializerUtil.1
                @Override // java.util.Comparator
                public int compare(Field field2, Field field3) {
                    return BXSerializerUtil.getSerializedName(field2).compareTo(BXSerializerUtil.getSerializedName(field3));
                }
            });
        }
        for (Field field2 : arrayList) {
            try {
                jsonObject.add(getSerializedName(field2), jsonSerializationContext.serialize(field2.get(obj)));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return jsonObject;
    }

    public static List<Field> getFields(Class cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null && cls != Object.class) {
            arrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    public static String getSerializedName(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName != null) {
            return serializedName.value();
        }
        return field.getName();
    }
}
