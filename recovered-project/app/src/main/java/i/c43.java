package i;

import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.Calendar;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c43 implements um {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f3555;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f3556;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Object f3557;

    public c43() {
        this.f3556 = new HashSet();
        this.f3555 = new StringBuilder();
    }

    public c43(UserScriptLogActivity userScriptLogActivity, Calendar calendar, f03 f03Var) {
        this.f3557 = userScriptLogActivity;
        this.f3556 = calendar;
        this.f3555 = f03Var;
    }

    @Override // i.um
    public void onDateSet(vm vmVar, int i2, int i3, int i4) {
        Calendar calendar = (Calendar) this.f3556;
        calendar.set(i2, i3, i4);
        UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) this.f3557;
        f03 f03Var = (f03) this.f3555;
        int i5 = UserScriptLogActivity.f18282;
        int i6 = calendar.get(11);
        int i7 = calendar.get(12);
        d12 d12Var = new d12();
        d12Var.f4000 = true;
        d12Var.f4001 = userScriptLogActivity.getString(R.string.reset);
        d12Var.f3990 = userScriptLogActivity.getString(R.string.action_ok);
        d12Var.f3996 = userScriptLogActivity.getString(R.string.action_cancel);
        d12Var.f3974 = new fd1(calendar, f03Var, false, 20);
        d12Var.f3991 = i6;
        d12Var.f3983 = i7;
        d12Var.f3979 = false;
        if (d43.m4716(userScriptLogActivity)) {
            d12Var.f3981 = R.style.BetterPickersRadialTimePickerDialog_Dark;
        }
        d12Var.setCancelable(true);
        d12Var.show(userScriptLogActivity.getSupportFragmentManager(), "log_time_picker");
    }

    @Override // i.um
    public void onReset(vm vmVar) {
        ((f03) this.f3555).m5225(0L);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m3912(String str) {
        StringBuilder sb = (StringBuilder) this.f3555;
        HashSet hashSet = (HashSet) this.f3556;
        if (hashSet.add(str)) {
            if (sb.length() == 0) {
                sb.append(str);
                return;
            }
            int max = Math.max(11 - hashSet.size(), 1);
            sb.append(',');
            sb.append(str);
            sb.append(";q=0.");
            sb.append(max);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m3913(String str) {
        int indexOf = str.indexOf(45);
        String substring = indexOf < 0 ? str : str.substring(0, indexOf);
        String str2 = (String) this.f3557;
        if (str2 != null && !str2.equals(substring)) {
            m3912((String) this.f3557);
        }
        m3912(str);
        if ("x".equals(substring) || "i".equals(substring)) {
            substring = null;
        }
        this.f3557 = substring;
    }
}
