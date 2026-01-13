package a3;

import a3.f;
import android.os.Bundle;
import androidx.lifecycle.k;
import androidx.lifecycle.o;
import i3.t;
import j3.g0;
import j3.q;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b implements androidx.lifecycle.m {

    /* renamed from: n, reason: collision with root package name */
    public static final a f45n = new a(null);

    /* renamed from: m, reason: collision with root package name */
    private final i f46m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: a3.b$b, reason: collision with other inner class name */
    public static final class C0000b implements f.b {

        /* renamed from: a, reason: collision with root package name */
        private final Set f47a;

        public C0000b(f fVar) {
            n.e(fVar, "registry");
            this.f47a = new LinkedHashSet();
            fVar.c("androidx.savedstate.Restarter", this);
        }

        @Override // a3.f.b
        public Bundle a() {
            i3.n[] nVarArr;
            Map mapG = g0.g();
            if (mapG.isEmpty()) {
                nVarArr = new i3.n[0];
            } else {
                ArrayList arrayList = new ArrayList(mapG.size());
                for (Map.Entry entry : mapG.entrySet()) {
                    arrayList.add(t.a((String) entry.getKey(), entry.getValue()));
                }
                nVarArr = (i3.n[]) arrayList.toArray(new i3.n[0]);
            }
            Bundle bundleA = g2.b.a((i3.n[]) Arrays.copyOf(nVarArr, nVarArr.length));
            j.d(j.a(bundleA), "classes_to_restore", q.a0(this.f47a));
            return bundleA;
        }

        public final void b(String str) {
            n.e(str, "className");
            this.f47a.add(str);
        }
    }

    public b(i iVar) {
        n.e(iVar, "owner");
        this.f46m = iVar;
    }

    private final void a(String str) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(f.a.class);
            n.b(clsAsSubclass);
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    n.b(objNewInstance);
                    ((f.a) objNewInstance).a(this.f46m);
                } catch (Exception e5) {
                    throw new RuntimeException("Failed to instantiate " + str, e5);
                }
            } catch (NoSuchMethodException e6) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e6);
            }
        } catch (ClassNotFoundException e7) {
            throw new RuntimeException("Class " + str + " wasn't found", e7);
        }
    }

    @Override // androidx.lifecycle.m
    public void n(o oVar, k.a aVar) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        n.e(oVar, "source");
        n.e(aVar, "event");
        if (aVar != k.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        oVar.f().c(this);
        Bundle bundleA = this.f46m.a().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        List listE = c.e(c.a(bundleA), "classes_to_restore");
        if (listE == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            a((String) it.next());
        }
    }
}
