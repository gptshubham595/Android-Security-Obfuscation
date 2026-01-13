package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import d3.b;
import d3.c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    private static volatile a f1231d;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f1232e = new Object();

    /* renamed from: c, reason: collision with root package name */
    final Context f1235c;

    /* renamed from: b, reason: collision with root package name */
    final Set f1234b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    final Map f1233a = new HashMap();

    a(Context context) {
        this.f1235c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object objB;
        if (e3.a.d()) {
            try {
                e3.a.a(cls.getSimpleName());
            } catch (Throwable th) {
                e3.a.b();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f1233a.containsKey(cls)) {
            objB = this.f1233a.get(cls);
        } else {
            set.add(cls);
            try {
                d3.a aVar = (d3.a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = aVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!this.f1233a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                objB = aVar.b(this.f1235c);
                set.remove(cls);
                this.f1233a.put(cls, objB);
            } catch (Throwable th2) {
                throw new c(th2);
            }
        }
        e3.a.b();
        return objB;
    }

    public static a e(Context context) {
        if (f1231d == null) {
            synchronized (f1232e) {
                try {
                    if (f1231d == null) {
                        f1231d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f1231d;
    }

    void a() {
        try {
            try {
                e3.a.a("Startup");
                b(this.f1235c.getPackageManager().getProviderInfo(new ComponentName(this.f1235c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e5) {
                throw new c(e5);
            }
        } finally {
            e3.a.b();
        }
    }

    void b(Bundle bundle) throws ClassNotFoundException {
        String string = this.f1235c.getString(b.f1887a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (d3.a.class.isAssignableFrom(cls)) {
                            this.f1234b.add(cls);
                        }
                    }
                }
                Iterator it = this.f1234b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e5) {
                throw new c(e5);
            }
        }
    }

    Object c(Class cls) {
        Object objD;
        synchronized (f1232e) {
            try {
                objD = this.f1233a.get(cls);
                if (objD == null) {
                    objD = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objD;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f1234b.contains(cls);
    }
}
