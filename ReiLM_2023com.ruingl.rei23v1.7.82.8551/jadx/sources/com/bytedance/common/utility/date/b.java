package com.bytedance.common.utility.date;

import android.content.Context;
import android.text.format.DateUtils;
import com.bytedance.common.utility.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* compiled from: DateUtils.java */
/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    private static final SimpleDateFormat f1731a = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f1732b = new SimpleDateFormat("MM-dd HH:mm");

    private b() {
    }

    public static String getDateString(Context context, long j) {
        if (!isCurrentYear(j)) {
            return f1731a.format(Long.valueOf(j));
        }
        if (!DateUtils.isToday(j)) {
            return f1732b.format(Long.valueOf(j));
        }
        long currentTimeMillis = System.currentTimeMillis() - j;
        return currentTimeMillis >= a.HOUR ? context.getString(R.string.hours_ago, Long.valueOf(currentTimeMillis / a.HOUR)) : currentTimeMillis >= 60000 ? context.getString(R.string.minutes_ago, Long.valueOf(currentTimeMillis / 60000)) : context.getString(R.string.just_now);
    }

    public static boolean isCurrentYear(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        return i == calendar.get(1);
    }
}
