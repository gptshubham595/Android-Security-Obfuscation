package b;

import android.content.Context;
import android.os.Bundle;
import b1.d1;
import com.example.sample.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f255a;

    public /* synthetic */ f(MainActivity mainActivity) {
        this.f255a = mainActivity;
    }

    public final void a(Context context) {
        p3.g.e(context, "it");
        MainActivity mainActivity = this.f255a;
        Bundle bundleH = ((d1) mainActivity.f269g.f335f).h("android:support:activity-result");
        if (bundleH != null) {
            i iVar = mainActivity.f273k;
            LinkedHashMap linkedHashMap = iVar.f261a;
            Bundle bundle = iVar.f266f;
            LinkedHashMap linkedHashMap2 = iVar.f262b;
            ArrayList<Integer> integerArrayList = bundleH.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleH.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleH.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                iVar.f263c.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundleH.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                String str = stringArrayList.get(i4);
                if (linkedHashMap2.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap2.remove(str);
                    if (!bundle.containsKey(str)) {
                        p3.q.a(linkedHashMap).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i4);
                p3.g.d(num2, "get(...)");
                int iIntValue = num2.intValue();
                String str2 = stringArrayList.get(i4);
                p3.g.d(str2, "get(...)");
                String str3 = str2;
                linkedHashMap.put(Integer.valueOf(iIntValue), str3);
                linkedHashMap2.put(str3, Integer.valueOf(iIntValue));
            }
        }
    }
}
