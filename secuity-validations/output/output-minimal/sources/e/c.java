package e;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import v3.d0;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: h, reason: collision with root package name */
    private static final b f1900h = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final Map f1901a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f1902b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Map f1903c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    private final List f1904d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final transient Map f1905e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    private final Map f1906f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f1907g = new Bundle();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class b {
        public /* synthetic */ b(h hVar) {
            this();
        }

        private b() {
        }
    }

    private final void a(int i5, String str) {
        this.f1901a.put(Integer.valueOf(i5), str);
        this.f1902b.put(str, Integer.valueOf(i5));
    }

    private final void c(String str, int i5, Intent intent, a aVar) {
        this.f1906f.remove(str);
        this.f1907g.putParcelable(str, new e.a(i5, intent));
    }

    public final boolean b(int i5, int i6, Intent intent) {
        String str = (String) this.f1901a.get(Integer.valueOf(i5));
        if (str == null) {
            return false;
        }
        e.b.a(this.f1905e.get(str));
        c(str, i6, intent, null);
        return true;
    }

    public final void d(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f1904d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f1907g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            String str = stringArrayList.get(i5);
            if (this.f1902b.containsKey(str)) {
                Integer num = (Integer) this.f1902b.remove(str);
                if (!this.f1907g.containsKey(str)) {
                    d0.b(this.f1901a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i5);
            n.d(num2, "get(...)");
            int iIntValue = num2.intValue();
            String str2 = stringArrayList.get(i5);
            n.d(str2, "get(...)");
            a(iIntValue, str2);
        }
    }

    public final void e(Bundle bundle) {
        n.e(bundle, "outState");
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f1902b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f1902b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f1904d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f1907g));
    }
}
