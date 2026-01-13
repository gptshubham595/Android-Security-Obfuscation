package v3;

import j3.g0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f implements z3.b, e {

    /* renamed from: b, reason: collision with root package name */
    public static final a f5610b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final Map f5611c;

    /* renamed from: d, reason: collision with root package name */
    private static final HashMap f5612d;

    /* renamed from: e, reason: collision with root package name */
    private static final HashMap f5613e;

    /* renamed from: f, reason: collision with root package name */
    private static final HashMap f5614f;

    /* renamed from: g, reason: collision with root package name */
    private static final Map f5615g;

    /* renamed from: a, reason: collision with root package name */
    private final Class f5616a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(h hVar) {
            this();
        }

        public final String a(Class cls) {
            String str;
            n.e(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass()) {
                return null;
            }
            if (!cls.isLocalClass()) {
                if (!cls.isArray()) {
                    String str3 = (String) f.f5615g.get(cls.getName());
                    return str3 == null ? cls.getSimpleName() : str3;
                }
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) f.f5615g.get(componentType.getName())) != null) {
                    str2 = str + "Array";
                }
                return str2 == null ? "Array" : str2;
            }
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                n.b(simpleName);
                String strB0 = b4.e.b0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
                if (strB0 != null) {
                    return strB0;
                }
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                n.b(simpleName);
                return b4.e.a0(simpleName, '$', null, 2, null);
            }
            n.b(simpleName);
            return b4.e.b0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        public final boolean b(Object obj, Class cls) {
            n.e(cls, "jClass");
            Map map = f.f5611c;
            n.c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(cls);
            if (num != null) {
                return d0.g(obj, num.intValue());
            }
            if (cls.isPrimitive()) {
                cls = t3.a.b(t3.a.c(cls));
            }
            return cls.isInstance(obj);
        }

        private a() {
        }
    }

    static {
        List listN = j3.q.n(u3.a.class, u3.l.class, u3.p.class, u3.q.class, u3.r.class, u3.s.class, u3.t.class, u3.u.class, u3.v.class, u3.w.class, u3.b.class, u3.c.class, u3.d.class, u3.e.class, u3.f.class, u3.g.class, u3.h.class, u3.i.class, u3.j.class, u3.k.class, u3.m.class, u3.n.class, u3.o.class);
        ArrayList arrayList = new ArrayList(j3.q.s(listN, 10));
        int i5 = 0;
        for (Object obj : listN) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                j3.q.r();
            }
            arrayList.add(i3.t.a((Class) obj, Integer.valueOf(i5)));
            i5 = i6;
        }
        f5611c = g0.k(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f5612d = map;
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f5613e = map2;
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        n.d(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            n.b(str);
            sb.append(b4.e.d0(str, '.', null, 2, null));
            sb.append("CompanionObject");
            i3.n nVarA = i3.t.a(sb.toString(), str + ".Companion");
            map3.put(nVarA.c(), nVarA.d());
        }
        for (Map.Entry entry : f5611c.entrySet()) {
            map3.put(((Class) entry.getKey()).getName(), "kotlin.Function" + ((Number) entry.getValue()).intValue());
        }
        f5614f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(g0.d(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), b4.e.d0((String) entry2.getValue(), '.', null, 2, null));
        }
        f5615g = linkedHashMap;
    }

    public f(Class cls) {
        n.e(cls, "jClass");
        this.f5616a = cls;
    }

    @Override // z3.b
    public boolean a(Object obj) {
        return f5610b.b(obj, c());
    }

    @Override // z3.b
    public String b() {
        return f5610b.a(c());
    }

    @Override // v3.e
    public Class c() {
        return this.f5616a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && n.a(t3.a.b(this), t3.a.b((z3.b) obj));
    }

    @Override // z3.b
    public int hashCode() {
        return t3.a.b(this).hashCode();
    }

    public String toString() {
        return c().toString() + " (Kotlin reflection is not available)";
    }
}
